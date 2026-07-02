package vista;

import javax.swing.JPanel;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import logica.LCompuestas;
import logica.LSimples;
import bean.BCompuestas;
import javax.swing.JTextArea;
public class Busqueda_resultado extends JPanel {

	/**
	 * Create the panel.
	 */
	public Busqueda_resultado(String usuario, String datobuscado) {
		setLayout(null);
		String simple=LSimples.buscar(usuario, datobuscado);
		String regex = "";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(simple);		
		BCompuestas cancion = LCompuestas.buscar(usuario, datobuscado);
		if (matcher.matches() && cancion==null  ) {
			JOptionPane.showMessageDialog(null, "No se encontró la cancion");

		}else {
			if(!matcher.matches()) {
				JTextArea textArea = new JTextArea();
				textArea.setBounds(155, 116, 336, 261);
				add(textArea);
				textArea.setText(simple);
				JLabel nombre = new JLabel("Nombre: "+datobuscado);
				nombre.setBounds(273, 74, 182, 13);
				add(nombre);				
			}else {
				setLayout(null);
				
				JLabel lblNewLabel_1 = new JLabel("nombre: "+cancion.getNombre());
				lblNewLabel_1.setBounds(273, 10, 182, 13);
				add(lblNewLabel_1);
							
				JLabel lblNewLabel_2 = new JLabel("composición:");
				lblNewLabel_2.setBounds(115, 43, 113, 13);
				add(lblNewLabel_2);
				
				JTextArea compo = new JTextArea();
				compo.setWrapStyleWord(true);
				compo.setLineWrap(true);
				compo.setBounds(14, 66, 245, 173);
				compo.setText(cancion.getComposicion());
				add(compo);
				
				JTextArea solo = new JTextArea();
				solo.setWrapStyleWord(true);
				solo.setLineWrap(true);
				solo.setBounds(273, 85, 340, 131);
				solo.setText(cancion.getSolo());
				add(solo);
				
				JLabel lblSolo = new JLabel("Solo:");
				lblSolo.setBounds(427, 66, 104, 13);
				add(lblSolo);
				
				JLabel lblNewLabel_1_1 = new JLabel("bpm: "+cancion.getBpm());
				lblNewLabel_1_1.setBounds(223, 261, 122, 13);
				add(lblNewLabel_1_1);
				
				JLabel lblNewLabel_1_2 = new JLabel("tono canción: "+cancion.getTono());
				lblNewLabel_1_2.setBounds(219, 284, 174, 13);
				add(lblNewLabel_1_2);
				
				JLabel lblNewLabel_1_3 = new JLabel("Instrumento: "+cancion.getInstrumento());
				lblNewLabel_1_3.setBounds(218, 307, 175, 13);
				add(lblNewLabel_1_3);
				
				JTextArea descripcion = new JTextArea();
				descripcion.setWrapStyleWord(true);
				descripcion.setLineWrap(true);
				descripcion.setBounds(217, 363, 142, 68);
				descripcion.setText(cancion.getDescripcion());
				add(descripcion);
				
				JLabel lblNewLabel_3 = new JLabel("descripcion");
				lblNewLabel_3.setBounds(257, 340, 88, 13);
				add(lblNewLabel_3);

			}
		}

	}

}
