package iluminacion.example;

import javax.swing.*;
import java.awt.*;

/**
 * Ejemplo visual simple para demostración de uso de los diferentes tipos de
 * iluminación y su impacto en una imagen
 * 
 * @author I.S.C. Christian Daniel Andrade
 */
@SuppressWarnings("serial")
public class Iluminacion extends JPanel {

	// Iluminaciones
	private int ambiental;
	private int difusa;
	private int especular;
	private int iluminacionTotal;

	public Iluminacion(int ambiental, int difusa, int especular) {
		super();
		this.ambiental = ambiental;
		this.difusa = difusa;
		this.especular = especular;
		this.iluminacionTotal = ambiental + difusa + especular;
		Timer timer = new Timer(30, e -> {
			repaint();
		});

		timer.start();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D graphics2d = (Graphics2D) g;
		// BACKGROUND COLOR
		graphics2d.setColor(Color.DARK_GRAY);
		// Llenamos el ancho de la pantalla total para crear un fondo
		graphics2d.fillRect(0, 0, getWidth(), getHeight());
		// Definimos las Coordenadas de dibujo
		int x = 150;
		int y = 80;
		int d = 220;

		/*
		 * ILUMINACIÓN AMBIENTE
		 */
		Color colorBordes = new Color(ambiental, ambiental, limitar(80 + ambiental));
		/*
		 * ILUMINACIÓN DIFUSA
		 */
		Color colorCentro = new Color(limitar(30 + difusa), limitar(80 + difusa), limitar(200 + difusa));

		/*
		 * CREAMOS UN GRADIENTE QUE NOS AYUDE A SIMULAR UN RELLENO DEGRADADO USANDO LA
		 * ILUMINACIÓN DIFUSA Y AMBIENTAL PARA CREAR UN EFECTO DE LUZ QUE SE DISPERSE
		 * DESDE EL CENTRO HACIA LOS BORDES DEL OBJETO
		 */
		RadialGradientPaint gradiente = new RadialGradientPaint(new Point(x + d / 2, y + d / 2), d / 2,
				new float[] { 0f, 1f }, new Color[] { colorCentro, colorBordes });

		graphics2d.setPaint(gradiente);

		graphics2d.fillOval(x, y, d, d);

		/*
		 * ILUMINACIÓN ESPECULAR.
		 */
		graphics2d.setColor(new Color(255, 255, 255, especular));
		graphics2d.fillOval(x + 60, y + 50, 60, 60);

		graphics2d.setColor(Color.WHITE);
		graphics2d.setFont(new Font("Arial", Font.BOLD, 18));

		graphics2d.drawString("Modelo de Iluminación", 120, 340);

		graphics2d.drawString("Ambiental: " + ambiental, 50, 380);
		graphics2d.drawString("Difusa: " + difusa, 50, 410);
		graphics2d.drawString("Especular: " + especular, 50, 440);

		graphics2d.drawString("Iluminación TOTAL: " + iluminacionTotal, 50, 480);

	}

	/**
	 * Limita el valor de un color entre 0 y 255 para evitar colores inválidos.
	 * 
	 * @param c Valor del color a limitar
	 * @return Valor del color limitado entre 0 y 255
	 */
	private int limitar(int c) {
		return Math.max(0, Math.min(255, c));
	}

	/**
	 * Crea un panel con un label y un slider para controlar los valores de
	 * iluminación.
	 * 
	 * @param texto  Texto del label que describe el tipo de iluminación
	 * @param slider Slider asociado al tipo de iluminación para ajustar su valor
	 * @return Panel que contiene el label y el slider organizados en un
	 *         BorderLayout
	 */
	private static JPanel crearPanel(String texto, JSlider slider) {

		JPanel panel = new JPanel(new BorderLayout());

		JLabel label = new JLabel(texto);

		panel.add(label, BorderLayout.WEST);
		panel.add(slider, BorderLayout.CENTER);

		return panel;
	}

	/**
	 * Calcula la iluminación total sumando los valores de los sliders de ambiental,
	 * difusa y especular. Esta función se llama cada vez que se ajusta un slider
	 * para actualizar el valor total de iluminación que se muestra en la pantalla.
	 * 
	 * @param ia Valor del slider de iluminación ambiental
	 * @param id Valor del slider de iluminación difusa
	 * @param ie Valor del slider de iluminación especular
	 * @return Suma total de los valores de iluminación ambiental, difusa y
	 *         especular para mostrar en la pantalla como "Iluminación TOTAL"
	 */
	private static int iTotal(JSlider ia, JSlider id, JSlider ie) {
		return ia.getValue() + id.getValue() + ie.getValue();
	}

	public static void main(String[] args) {

		JFrame ventana = new JFrame("Demo de Iluminación");

		Iluminacion panel = new Iluminacion(40, 80, 60);

		/*
		 * Sliders para controlar los valores de iluminación ambiental, difusa y
		 * especular. Cada slider tiene un rango de 0 a 255, y un valor inicial que se
		 * establece al crear el panel de iluminación. Se agregan listeners a cada
		 * slider para actualizar los valores de iluminación en el panel y recalcular la
		 * iluminación total cada vez que se ajusta un slider, lo que permite ver cómo
		 * los cambios en cada tipo de iluminación afectan la apariencia del objeto en
		 * tiempo real.
		 */

		JSlider sliderAmbiente = new JSlider(0, 255, 40);
		JSlider sliderDifusa = new JSlider(0, 255, 80);
		JSlider sliderEspecular = new JSlider(0, 255, 60);

		sliderAmbiente.addChangeListener(e -> {
			panel.ambiental = sliderAmbiente.getValue();
			panel.iluminacionTotal = iTotal(sliderAmbiente, sliderDifusa, sliderEspecular);
			panel.repaint();
		});

		sliderDifusa.addChangeListener(e -> {
			panel.difusa = sliderDifusa.getValue();
			panel.iluminacionTotal = iTotal(sliderAmbiente, sliderDifusa, sliderEspecular);
			panel.repaint();
		});

		sliderEspecular.addChangeListener(e -> {
			panel.especular = sliderEspecular.getValue();
			panel.iluminacionTotal = iTotal(sliderAmbiente, sliderDifusa, sliderEspecular);
			panel.repaint();
		});

		JPanel controles = new JPanel();
		controles.setLayout(new GridLayout(3, 1));

		controles.add(crearPanel("Ambiente", sliderAmbiente));
		controles.add(crearPanel("Difusa", sliderDifusa));
		controles.add(crearPanel("Especular", sliderEspecular));

		ventana.setLayout(new BorderLayout());

		ventana.add(panel, BorderLayout.CENTER);
		ventana.add(controles, BorderLayout.SOUTH);

		ventana.setSize(500, 600);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setVisible(true);

	}

}
