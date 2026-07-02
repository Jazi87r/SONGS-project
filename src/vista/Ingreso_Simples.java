package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import logica.LSimples;

public class Ingreso_Simples extends JPanel {
	private JTextField textField;
	private JTextArea textArea;
	
	/**
	 * Create the panel.
	 */
	public Ingreso_Simples(String usuario) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Letra y acordes: ");
		lblNewLabel.setBounds(262, 113, 146, 13);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(252, 84, 96, 19);
		textField.setColumns(10);
		add(textField);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre de la cancion: ");
		lblNewLabel_1.setBounds(252, 61, 156, 13);
		add(lblNewLabel_1);
		
		textArea = new JTextArea();
		textArea.setBounds(102, 136, 384, 205);
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		add(textArea);
		
		JButton guardado = new JButton("Guardar");
		guardado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				LSimples escribir =new LSimples(textField.getText(), textArea.getText());
				System.out.println("se creara la base de datos del usuario: "+usuario);
				System.out.println();
				escribir.escribir(usuario);
				JOptionPane.showMessageDialog(null, "cancion registrada");
				textField.setText("");
				textArea.setText("");

			}
		});
		guardado.setBounds(252, 369, 116, 21);
		add(guardado);
		
		

	}
}
