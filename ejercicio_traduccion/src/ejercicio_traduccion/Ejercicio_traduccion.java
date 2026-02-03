package ejercicio_traduccion;

import java.awt.EventQueue;
import java.util.HashMap;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Ejercicio_traduccion {

	private HashMap<String, String> diccionario= new HashMap<>();
	private JFrame frame;
	private JTextField textPalabra;
	private JTextField textTraducir;
	private JTextField textBuscarPalabra;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio_traduccion window = new Ejercicio_traduccion();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio_traduccion() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 560, 417);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblPalabra = new JLabel("Palabra:");
		lblPalabra.setBounds(22, 22, 60, 17);
		frame.getContentPane().add(lblPalabra);
		
		textPalabra = new JTextField();
		textPalabra.setBounds(103, 20, 114, 21);
		frame.getContentPane().add(textPalabra);
		textPalabra.setColumns(10);
		
		JLabel lblTraduccin = new JLabel("Traducción:");
		lblTraduccin.setBounds(22, 55, 99, 17);
		frame.getContentPane().add(lblTraduccin);
		
		textTraducir = new JTextField();
		textTraducir.setBounds(103, 53, 114, 21);
		frame.getContentPane().add(textTraducir);
		textTraducir.setColumns(10);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(59, 86, 105, 27);
		frame.getContentPane().add(btnGuardar);
		btnGuardar.addActionListener(e -> {
			diccionario.put(textPalabra.getText(), textTraducir.getText());
		});
		
		textBuscarPalabra = new JTextField();
		textBuscarPalabra.setBounds(103, 211, 114, 21);
		frame.getContentPane().add(textBuscarPalabra);
		textBuscarPalabra.setColumns(10);
		
		JLabel lblPalabra_1 = new JLabel("Palabra:");
		lblPalabra_1.setBounds(22, 213, 60, 17);
		frame.getContentPane().add(lblPalabra_1);
		
		
		
		JLabel lblLaPalabraEs = new JLabel("La palabra es: ");
		lblLaPalabraEs.setBounds(22, 299, 99, 17);
		frame.getContentPane().add(lblLaPalabraEs);
		
		JLabel lblResultado = new JLabel("");
		lblResultado.setBounds(116, 299, 60, 17);
		frame.getContentPane().add(lblResultado);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(59, 249, 105, 27);
		frame.getContentPane().add(btnBuscar);
		btnBuscar.addActionListener(e -> {
			String palabra = textBuscarPalabra.getText();
		lblResultado.setText(diccionario.get(palabra));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(391, 22, 126, 183);
		frame.getContentPane().add(scrollPane);
		
		JTextArea textAreaLista = new JTextArea();
		scrollPane.setViewportView(textAreaLista);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.setBounds(401, 211, 105, 27);
		frame.getContentPane().add(btnActualizar);
		});
	}
}
