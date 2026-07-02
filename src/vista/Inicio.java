package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
/*MEJORAS:
 * 1. los metodos de crear el panel central de iniciar sesion y registrarse se pueden
 * establecer como public voids aparte del constructor (MenuPrincipal), ya que son
 * muy iguales y el codigo se ve muy lleno
 * 
 * 3. me falta composicion, polimorfismo, interfaces, clases bastractas, manejar 
 * bien los aleatorios, manejar solo dos objetos
 * 
 * 4. tengo: serialize, manejo de visual, arraylists, secuenciales, buena poo, 
 * aleatorios, un buen menú, inicio sesión
 * 
 * 5. declarar la variable usuario en LSimple y LcOMPUESTAS como una variable
 * privada de eesas clases, o declararla como atributo de las clases bean
 * 
 * 6.vaciar el archivo txt serializado y reescrbirlo puede ser un metodo aparte
 * 
 * 7. no funciona bien el eliminar compuestas
 * 
 * 
 * 
 * PARA EXPONER:
 * 1. EL USO DE ARRAYLISTS LO PODEMOS VER EN EL METODO BUSCAR DE LA CLASE LCOMPUESTAS
 * 
 * TAL VEZ:
 *  * 6. utilizar writeutf
 *  7. meterle polimorfismo a lcompuestas 

 * * 3. usar un arraylist para la reconfiguracion del tamaño del vector en la serializada
 * 4. ORTOGRAFIA
 * 7. cerrar sesion
 * 8. una vez iniciada sesion desplegar el menu
 * 9. si no hay usuarios, no desplegar el menu de la dereha
 * */
public class Inicio extends JFrame {
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Inicio frame = new Inicio();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Inicio() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 819, 601);
		MenuPrincipal menu = new MenuPrincipal();
		setContentPane(menu);
	}

}
