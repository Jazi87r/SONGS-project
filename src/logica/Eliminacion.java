package logica;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

import bean.BCompuestas;

public class Eliminacion {
	public void eliminar(String usuario, String datobuscado) {
		String simple=LSimples.buscar(usuario, datobuscado);
		String regex = "";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(simple);		
		BCompuestas cancion = LCompuestas.buscar(usuario, datobuscado);
		if (matcher.matches() && cancion==null  ) {
			JOptionPane.showMessageDialog(null, "No se encontró la cancion a eliminar");

		}else {
			if(!matcher.matches()) {
				LSimples.eliminar(usuario+"simples.txt", datobuscado+".txt");
			}else {
				LCompuestas.eliminar(cancion.getNombre(),usuario);

			}
		}
		
	}

}
