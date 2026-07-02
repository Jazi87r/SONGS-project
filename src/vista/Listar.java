package vista;

import javax.swing.JPanel;

import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import logica.LSimples;
import logica.LCompuestas;
import bean.BCompuestas;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
public class Listar extends JPanel {
	private JTable table;
	private DefaultTableModel model;

	/**
	 * Create the panel.
	 */
	public Listar(String usuario) {
		setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("Canciones de "+usuario+":");
		add(lblNewLabel);
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane);
		
		table = new JTable();
		
		model = new DefaultTableModel();
		table.setModel(model);
		
		model.addColumn("Nombre");
		model.addColumn("Tipo");
		llenartabla(usuario);
		scrollPane.setViewportView(table);
	}
	public void llenartabla(String usuario) {
		//simples
		ArrayList<String> simples =LSimples.listar(usuario+"simples.txt");
		//compuestas
		BCompuestas []compuestas =LCompuestas.leer(usuario);
        ArrayList<String> compuestasNombres = new ArrayList<>();
        System.out.println("NOMBRES DE LAS COMPUESTAS:");
        
        for (int i = 0; i < compuestas.length ; i++) {
        	compuestasNombres.add(compuestas[i].getNombre());
        	System.out.println(compuestasNombres.get(i));
		}
        for(String dato : simples ) {
        	Object[]fila=new Object[2];
        	fila[0]=dato;
        	fila[1]="Simple";
        	model.addRow(fila);
        }
        for(String dato : compuestasNombres ) {
        	Object[]fila=new Object[2];
        	fila[0]=dato;
        	fila[1]="Compuesta";
        	model.addRow(fila);
        }
		
	}
}
