package logica;
import java.io.File;
import java.io.IOException;
import bean.BCompuestas;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LCompuestas extends BCompuestas {
	
	public LCompuestas( String nombre,String compo, String bpm, String tono, String descripcion,String solo, String instrumento) {	
		super.setBpm(bpm);
		super.setComposicion(compo);
		super.setDescripcion(descripcion);
		super.setInstrumento(instrumento);
		super.setNombre(nombre);
		super.setSolo(solo);
		super.setTono(tono);
	}
	public void escribir(String usuario) {	
		File file = new File(usuario+"compuestas.txt");
		try {
			// Create the file if it doesn't exist
			if (!file.exists()) {
				file.createNewFile();
				System.out.println("File created: " + usuario+"compuestas.txt");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		BCompuestas canciones[];
		BCompuestas cancion = new BCompuestas();
		cancion.setBpm(getBpm());
		cancion.setComposicion(getComposicion());
		cancion.setDescripcion(getDescripcion());
		cancion.setInstrumento(getInstrumento());
		cancion.setNombre(getNombre());
		cancion.setSolo(getSolo());
		cancion.setTono(getTono());
		// verifico si el archivo serializado estaá vacio
		if (file.length() == 0) {
			System.out.println("The file is empty.");
			/* como está vacio, creo mi propio vector, validar si el uso del vector si es correcto
			aqui
			*/				
			canciones= new BCompuestas[1];
			canciones[0]=cancion;
			
		} else {
			BCompuestas actuales[] = leer(usuario);
			canciones= new BCompuestas[actuales.length+1];
			canciones[canciones.length-1]=cancion;
			for (int i = 0; i < actuales.length; i++) {
				canciones[i]=actuales[i];
			}

		}	
		//vacio el archivo txt
				try {
		            FileWriter fileWriter = new FileWriter(usuario+"compuestas.txt", false);
		            fileWriter.close();
		            System.out.println("File"+usuario+"compuestas.txt"+" has been cleared.");
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
				//escribo el arraylist en el archivo txt serializado
				try {
					FileOutputStream ruta_salida = new FileOutputStream(usuario+"compuestas.txt");
					ObjectOutputStream archivo_salida = new ObjectOutputStream(ruta_salida);
					archivo_salida.writeObject(canciones);
					archivo_salida.close();
				} catch (Exception e) {
					System.out.println("este");
					System.out.println("Problemas con el acceso al archivo de datos - " + e);
				}
	}
	
	
	public static BCompuestas[] leer(String usuario) {
			BCompuestas canciones[] = null;
			try {
				FileInputStream ruta_entrada = new FileInputStream(usuario+"compuestas.txt");
				ObjectInputStream leer_datos = new ObjectInputStream(ruta_entrada);
				canciones = (BCompuestas[]) leer_datos.readObject();
				leer_datos.close();
			} catch (Exception e) {
				System.out.println(e);
				System.out.println("Problemas con el acceso al archivo de datos.");
			}
			return canciones;	
	}

	public static BCompuestas buscar(String usuario, String buscado) {
		BCompuestas canciones[] = leer(usuario);
		if (canciones != null) {
			ArrayList<BCompuestas> arrayList = new ArrayList<>(Arrays.asList(canciones));
			String regex = buscado;

			Pattern pattern = Pattern.compile(regex);

			// Create a matcher with the input string
			for (int i = 0; i < arrayList.size(); i++) {
				Matcher matcher = pattern.matcher(arrayList.get(i).getNombre());
				if (matcher.matches()) {
					return arrayList.get(i);

				}
			}
		} 
			return null;
		
	}
	public static void eliminar(String nombre, String usuario) {
		BCompuestas canciones[] = leer(usuario);
 	    String regex = nombre;
		Pattern pattern = Pattern.compile(regex);
		boolean flag =true;
       for (int i = 0; i < canciones.length; i++) {
			Matcher matcher = pattern.matcher(canciones[i].getNombre());
			if (matcher.matches()) {					
				 System.out.println("encontrada");
				
				canciones[i]=null;
			}
       }
		BCompuestas canciones2[] = new BCompuestas[canciones.length-1];
		 for (int i = 0; i < canciones2.length; i++) {
			 if(canciones[i]==null) {
				 flag=false;
			 }				 
			 if(flag) {
				 canciones2[i]=canciones[i];
			 }else {
				 canciones2[i]=canciones[i+1];				 
			 }				
	       }
		 for (int i = 0; i < canciones2.length; i++) {
			 System.out.println("NUEVO VECTOR "+canciones[i].getNombre());

		}

        //escribo el nuevo vector en el archivo serializado
      //vacio el archivo txt
		try {
            FileWriter fileWriter = new FileWriter(usuario+"compuestas.txt", false);
            fileWriter.close();
            System.out.println("File "+usuario+"compuestas.txt"+" has been cleared.ELIMINACIOOOON");
        } catch (IOException e) {
            e.printStackTrace();
        }
		//escribo el vector en el archivo txt serializado
		try {
			FileOutputStream ruta_salida = new FileOutputStream(usuario+"compuestas.txt");
			ObjectOutputStream archivo_salida = new ObjectOutputStream(ruta_salida);
			archivo_salida.writeObject(canciones2);
			archivo_salida.close();
		} catch (Exception e) {
			System.out.println("este");
			System.out.println("Problemas con el acceso al archivo de datos - " + e);
		}
		
	}
	public static void modificar(BCompuestas cancion,String usuario) {
		BCompuestas[] canciones=leer(usuario);
		String regex = cancion.getNombre();
		Pattern pattern = Pattern.compile(regex);
		for (int i = 0; i < canciones.length; i++) {
			Matcher matcher = pattern.matcher(canciones[i].getNombre());
			if(matcher.matches()) {
				System.out.println("ENCONTRADA EN EL METODO DE MODIFICAR");
				canciones[i].setBpm(cancion.getBpm());
				canciones[i].setComposicion(cancion.getComposicion());
				canciones[i].setDescripcion(cancion.getDescripcion());
				canciones[i].setTono(cancion.getTono());
				canciones[i].setInstrumento(cancion.getInstrumento());
				canciones[i].setSolo(cancion.getSolo());
			}
		}
		//escribo el nuevo vector en el archivo serializado
	      //vacio el archivo txt
			try {
	            FileWriter fileWriter = new FileWriter(usuario+"compuestas.txt", false);
	            fileWriter.close();
	            System.out.println("File "+usuario+"compuestas.txt"+" has been cleared.ELIMINACIOOOON");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
			//escribo el vector en el archivo txt serializado
			try {
				FileOutputStream ruta_salida = new FileOutputStream(usuario+"compuestas.txt");
				ObjectOutputStream archivo_salida = new ObjectOutputStream(ruta_salida);
				archivo_salida.writeObject(canciones);
				archivo_salida.close();
			} catch (Exception e) {
				System.out.println("este");
				System.out.println("Problemas con el acceso al archivo de datos - " + e);
			}

	}

}
