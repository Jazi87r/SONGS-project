package vista;

import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import logica.LCompuestas;

public class Ingreso_ompuestas extends JPanel {
	private JTextField nombre;
	private JTextField bpm;
	private JTextField tono;
	private JTextField instrumento;
	private JTextArea compo;
	private JTextArea solo;
	private JTextArea descripcion;
	private JLabel lblNewLabel_1_2;
	private JLabel lblNewLabel_1_3;
	private JLabel lblNewLabel_1_4;

	/**
	 * Create the panel.
	 */
	public Ingreso_ompuestas(String usuario) {
		setLayout(null);
		
		
		compo = new JTextArea();
		compo.setWrapStyleWord(true);
		compo.setLineWrap(true);
		compo.setBounds(10, 78, 245, 173);
		add(compo);
		
		JLabel lblNewLabel_1 = new JLabel("nombre");
		lblNewLabel_1.setBounds(309, 10, 45, 13);
		add(lblNewLabel_1);
		
		nombre = new JTextField();
		nombre.setColumns(10);
		nombre.setBounds(286, 26, 96, 19);
		add(nombre);
		
		JLabel lblNewLabel = new JLabel("composición");
		lblNewLabel.setBounds(109, 55, 103, 13);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1_1 = new JLabel("bpm");
		lblNewLabel_1_1.setBounds(166, 264, 36, 13);
		add(lblNewLabel_1_1);
		
		bpm = new JTextField();
		bpm.setColumns(10);
		bpm.setBounds(260, 261, 142, 19);
		add(bpm);
		
		JButton guardado = new JButton("Guardar");
		guardado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LCompuestas escribir = new LCompuestas(nombre.getText(),compo.getText(),
						bpm.getText(),tono.getText(),descripcion.getText(),
						solo.getText(),instrumento.getText());
				escribir.escribir(usuario);
				JOptionPane.showMessageDialog(null, "cancion registrada");
				nombre.setText("");
				compo.setText("");
				bpm.setText("");
				tono.setText("");
				descripcion.setText("");
				solo.setText("");
				instrumento.setText("");
				

			}
		});
		guardado.setBounds(263, 421, 69, 21);
		add(guardado);
		
		tono = new JTextField();
		tono.setColumns(10);
		tono.setBounds(260, 287, 142, 19);
		add(tono);
		
		instrumento = new JTextField();
		instrumento.setColumns(10);
		instrumento.setBounds(260, 314, 142, 19);
		add(instrumento);
		
		lblNewLabel_1_2 = new JLabel("tono canción");
		lblNewLabel_1_2.setBounds(166, 290, 89, 13);
		add(lblNewLabel_1_2);
		
		lblNewLabel_1_3 = new JLabel("Instrumento");
		lblNewLabel_1_3.setBounds(166, 317, 69, 13);
		add(lblNewLabel_1_3);
		
		lblNewLabel_1_4 = new JLabel("Descripcion");
		lblNewLabel_1_4.setBounds(166, 340, 69, 13);
		add(lblNewLabel_1_4);
		
		solo = new JTextArea();
		solo.setWrapStyleWord(true);
		solo.setLineWrap(true);
		solo.setBounds(280, 99, 340, 131);
		solo.setText("    e|-----------------------------------------------------------------------|\r\n"
				+ "    B|-----------------------------------------------------------------------|\r\n"
				+ "    G|-----------------------------------------------------------------------|\r\n"
				+ "    D|-----------------------------------------------------------------------|\r\n"
				+ "    A|-----------------------------------------------------------------------|\r\n"
				+ "    E|-----------------------------------------------------------------------|");
		add(solo);
		
		JLabel lblSolo = new JLabel("Solo");
		lblSolo.setBounds(436, 78, 28, 13);
		add(lblSolo);
		
		 descripcion = new JTextArea();
		descripcion.setWrapStyleWord(true);
		descripcion.setLineWrap(true);
		descripcion.setBounds(260, 343, 142, 68);
		add(descripcion);

	}
}
