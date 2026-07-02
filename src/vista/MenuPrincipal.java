package vista;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import logica.LCompuestas;
import logica.Registro_InicioSesion;
import logica.Eliminacion;

public class MenuPrincipal extends JPanel {
	private String nomreusuario;
	private JPanel centro;
	private JPanel derecha;


	/**
	 * Create the panel.
	 */
	public MenuPrincipal() {
		setLayout(new BorderLayout(0, 0));
		
		centro = new JPanel();
		add(centro, BorderLayout.CENTER);
		centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JPanel panel = new JPanel();
		add(panel, BorderLayout.NORTH);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton Accion_IS_1 = new JButton("Iniciar sesión");
		Accion_IS_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(centro);		 
		        revalidate();
			    repaint();
				centro = new JPanel();
				add(centro, BorderLayout.CENTER);
				centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
				
				JLabel lblNewLabel = new JLabel("usuario");
				centro.add(lblNewLabel);
				
				JTextField usuario = new JTextField();
				centro.add(usuario);
				usuario.setColumns(10);
				
				JLabel lblNewLabel_1 = new JLabel("contraseña");
				centro.add(lblNewLabel_1);
				
				JTextField contraseña = new JTextField();
				centro.add(contraseña);
				contraseña.setColumns(10);
				
				 revalidate();
			     repaint();
				
				JButton registrarse = new JButton("ingresar");
				registrarse.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String d= usuario.getText()+" "+contraseña.getText();
						System.out.println(d);
						nomreusuario=Registro_InicioSesion.iniciar_sesion(d);
						if (nomreusuario != "") {
							System.out.println(nomreusuario);
							JOptionPane.showMessageDialog(null, "Bienvenido, "+nomreusuario);

							 remove(centro);
							 
						        revalidate();
							    repaint();
							    derecha();
						}else {
							JOptionPane.showMessageDialog(null, "usuario o contraseña incorrectos");
							
						}
						
						/*usuario.setText("");
						contraseña.setText("");
						JOptionPane.showMessageDialog(null, "usuario registrado exitosamente");
				        remove(panel_auxiliar);
				        revalidate();
					    repaint();*/
					}
				});
				centro.add(registrarse);
				
				
			}
		});
		panel.add(Accion_IS_1);
		
		JButton Accion_R_1 = new JButton("Registrarse");
		Accion_R_1.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				remove(centro);		 
		        revalidate();
			    repaint();
				centro = new JPanel();
				add(centro, BorderLayout.CENTER);
				centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
				
				JLabel lblNewLabel = new JLabel("Usuario");
				centro.add(lblNewLabel);
				
				JTextField usuario = new JTextField();
				centro.add(usuario);
				usuario.setColumns(10);
				
				JLabel lblNewLabel_1 = new JLabel("Contraseña");
				centro.add(lblNewLabel_1);
				
				JTextField contraseña = new JTextField();
				centro.add(contraseña);
				contraseña.setColumns(10);
				
				 revalidate();
			       repaint();
				
				JButton registrarse = new JButton("registrar");
				registrarse.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						System.out.println("registrado");
						String d= usuario.getText()+" "+contraseña.getText();
						System.out.println(d);
						Registro_InicioSesion.registros(d);
						usuario.setText("");
						contraseña.setText("");
						JOptionPane.showMessageDialog(null, "usuario registrado exitosamente");
				        remove(centro);
				        revalidate();
					    repaint();
					}
				});
				centro.add(registrarse);
				
			}//
		});
		panel.add(Accion_R_1);
		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.SOUTH);
		panel_1.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JPanel panel_2 = new JPanel();
		add(panel_2, BorderLayout.WEST);
		panel_2.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		derecha = new JPanel();
		add(derecha, BorderLayout.EAST);
		derecha.setLayout(new GridLayout(0, 1, 0, 0));
		
		
		

	}
	public void Menu_canciones() {
		remove(centro); 
		revalidate();
	    repaint();
		centro = new JPanel();
		add(centro, BorderLayout.CENTER);
		centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("Que tipo de cancion desea ingresar?");
		centro.add(lblNewLabel);
		
		JButton Simples = new JButton("Simples");
		
		Simples.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("MEN PRINCIPAL"+nomreusuario);
				Ingreso_Simples vistaSimples = new Ingreso_Simples(nomreusuario);				
				remove(centro);
		        revalidate();
			    repaint();	
			    centro=vistaSimples;
				add(centro, BorderLayout.CENTER);
				revalidate();
			    repaint();
				

			}
		});
		
		centro.add(Simples);
		
		JButton Compuestas = new JButton("Compuestas");
		Compuestas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(centro); // Remueve el primer componente en el contenedor (índice 0)
				revalidate();
			    repaint();
			    Ingreso_ompuestas compuestas=new Ingreso_ompuestas(nomreusuario);
			    centro = compuestas;
			    add(centro, BorderLayout.CENTER);
				revalidate();
			    repaint();
				
			}
		});
		centro.add(Compuestas);
		 revalidate();
	       repaint();
		
		
	}
	public void busqueda() {
		remove(centro); 
		revalidate();
	    repaint();
	    centro = new JPanel();
		add(centro, BorderLayout.CENTER);
		centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("Ingrese la canción a buscar:");
		centro.add(lblNewLabel);
		
		JTextField textField = new JTextField();
		centro.add(textField);
		textField.setColumns(10);
		
		JButton busco = new JButton("Buscar");
		busco.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Datobuscado=textField.getText();
				remove(centro); 
				revalidate();
			    repaint();
			    Busqueda_resultado buscar = new Busqueda_resultado(nomreusuario,Datobuscado);
			    centro=buscar;
			    add(centro, BorderLayout.CENTER);
				revalidate();
			    repaint();
			}
		});
		centro.add(busco);
		revalidate();
	    repaint();
	}
	public void derecha() {
		remove(derecha); 
		revalidate();
	    repaint();
		derecha = new JPanel();
		add(derecha, BorderLayout.EAST);
		derecha.setLayout(new GridLayout(0, 1, 0, 0));
		
		JButton cerrar = new JButton("cerrar sesion");
		cerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(derecha); 
				revalidate();
			    repaint();
				JOptionPane.showMessageDialog(null, "Sesion de "+nomreusuario+" cerrada");

			    nomreusuario="";
			}
		});
		derecha.add(cerrar);
		
		JButton btnNewButton = new JButton("Ingresar canciones");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Menu_canciones();
				
				
			}
		});
		derecha.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Eliminar canciones");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(centro); 
				revalidate();
			    repaint();
			    centro = new JPanel();
				add(centro, BorderLayout.CENTER);
				centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
				
				JLabel lblNewLabel = new JLabel("Ingrese la canción a eliminar:");
				centro.add(lblNewLabel);
				
				JTextField textField = new JTextField();
				centro.add(textField);
				textField.setColumns(10);
				
				JButton busco = new JButton("Eliminar");
				busco.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String Datoeliminar=textField.getText();
						remove(centro); 
						revalidate();
					    repaint();
					    centro = new JPanel();
						add(centro, BorderLayout.CENTER);
						centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
					    Eliminacion eliminar = new Eliminacion();
					    eliminar.eliminar(nomreusuario, Datoeliminar);
					    add(centro, BorderLayout.CENTER);
						revalidate();
					    repaint();
					}
				});
				centro.add(busco);
				revalidate();
			    repaint();
			}
		});
		derecha.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Listar canciones");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(centro); 
				revalidate();
			    repaint();
			    Listar lista = new Listar(nomreusuario);
				centro = new JPanel();
				centro= lista;
				add(centro, BorderLayout.CENTER);
				revalidate();
			    repaint();
			}
		});
		derecha.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Modificar canciones");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				remove(centro); 
				revalidate();
			    repaint();
			    centro = new JPanel();
				add(centro, BorderLayout.CENTER);
				centro.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
				
				JLabel lblNewLabel = new JLabel("Ingrese la canción a modificar:");
				centro.add(lblNewLabel);
				
				JTextField textField = new JTextField();
				centro.add(textField);
				textField.setColumns(10);
				
				JButton busco = new JButton("Buscar");
				busco.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String Datobuscado=textField.getText();
						remove(centro); 
						revalidate();
					    repaint();
					    ResultadoModificar modificar = new ResultadoModificar(nomreusuario,Datobuscado);
					    centro=modificar;
					    add(centro, BorderLayout.CENTER);
						revalidate();
					    repaint();
					}
				});
				centro.add(busco);
				revalidate();
			    repaint();
				
			}
		});
		derecha.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Buscar canción");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				busqueda();
			}
		});
		derecha.add(btnNewButton_4);
		revalidate();
	    repaint();
	}

}
