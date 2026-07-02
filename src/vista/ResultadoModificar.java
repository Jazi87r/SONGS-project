package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import bean.BCompuestas;
import logica.LCompuestas;
import logica.LSimples;

public class ResultadoModificar extends JPanel {

	/**
	 * Create the panel.
	 */
	public ResultadoModificar(String usuario, String datobuscado) {
		setLayout(null);
		String simple=LSimples.buscar(usuario, datobuscado);
		String regex = "";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(simple);		
		BCompuestas cancion = LCompuestas.buscar(usuario, datobuscado);
		if (matcher.matches() && cancion==null  ) {
			JOptionPane.showMessageDialog(null, "No se encontró la cancion a modificar");

		}else {
			if(!matcher.matches()) {
				setLayout(null);
				JLabel lblNewLabel = new JLabel("Letra y acordes: ");
				lblNewLabel.setBounds(272, 109, 146, 13);
				add(lblNewLabel);
				JTextArea textArea = new JTextArea();
				textArea.setBounds(108, 132, 384, 205);
				add(textArea);
				textArea.setText(simple);
				JLabel nombre = new JLabel("Nombre: "+datobuscado);
				nombre.setBounds(262, 86, 156, 13);
				add(nombre);
				JButton btnNewButton = new JButton("Guardar");
				btnNewButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
					LSimples.modificar(datobuscado+".txt",textArea.getText());
					textArea.setText("");
					JOptionPane.showMessageDialog(null, "cancion modificada");
					
					}
				});
				btnNewButton.setBounds(262, 375, 85, 21);
				add(btnNewButton);
			}else {
				modificar_compuestas(cancion,usuario);
			}
		}

	}
	public void modificar_compuestas(BCompuestas actual, String usuario) {
		setLayout(null);

		JLabel nombre;
		JTextField bpm;
		JTextField tono;
		JTextField instrumento;
		JTextArea compo;
		JTextArea solo;
		JTextArea descripcion ;
		JLabel lblNewLabel_1_2;
		JLabel lblNewLabel_1_3;
		JLabel lblNewLabel_1_4;
		compo = new JTextArea();
		compo.setWrapStyleWord(true);
		compo.setLineWrap(true);
		compo.setBounds(10, 78, 245, 173);
		compo.setText(actual.getComposicion());
		add(compo);
		
		JLabel lblNewLabel_1 = new JLabel("nombre");
		lblNewLabel_1.setBounds(309, 10, 45, 13);
		add(lblNewLabel_1);
		
		nombre = new JLabel(actual.getNombre());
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
		bpm.setText(actual.getBpm());
		add(bpm);
		
		tono = new JTextField();
		tono.setColumns(10);
		tono.setBounds(260, 287, 142, 19);
		tono.setText(actual.getTono());
		add(tono);
		
		instrumento = new JTextField();
		instrumento.setColumns(10);
		instrumento.setBounds(260, 314, 142, 19);
		instrumento.setText(actual.getInstrumento());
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
		solo.setText(actual.getSolo());
		add(solo);
		
		JLabel lblSolo = new JLabel("Solo");
		lblSolo.setBounds(436, 78, 28, 13);
		add(lblSolo);
		
		 descripcion = new JTextArea();
		descripcion.setWrapStyleWord(true);
		descripcion.setLineWrap(true);
		descripcion.setBounds(260, 343, 142, 68);
		descripcion.setText(actual.getDescripcion());
		add(descripcion);
		
		JButton guardado = new JButton("Guardar");
		guardado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BCompuestas cancion = new BCompuestas();
				cancion.setBpm(bpm.getText());
				cancion.setComposicion(compo.getText());
				cancion.setDescripcion(descripcion.getText());
				cancion.setSolo(solo.getText());
				cancion.setTono(tono.getText());
				cancion.setInstrumento(instrumento.getText());
				System.out.println(cancion.getNombre()+"AAAAAAAAAAAAAAA");
				cancion.setNombre(actual.getNombre());
				LCompuestas.modificar(cancion, usuario);
				JOptionPane.showMessageDialog(null, "cancion modificada");
				nombre.setText("");
				compo.setText("");
				bpm.setText("");
				tono.setText("");
				descripcion.setText("");
				solo.setText("");
				instrumento.setText("");
				

			}
		});
		guardado.setBounds(263, 421, 113, 21);
		add(guardado);
		
		

		
	}
	

}
