package logica;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import java.io.BufferedReader;
import java.io.FileReader;
import bean.BSimples;
public class LSimples extends BSimples{
	public LSimples( String nombre, String composicion ) {
		super.setComposicion(composicion);
		super.setNombre(nombre);
	}
	public void escribir(String usuario) {
		creacion_base_de_datos(usuario);
		// crea el archivo aleatorio donde va la cancion y la escribe
		try {
			File randomfile = new File(getNombre() + ".txt");
			if (!randomfile.exists()) {
				randomfile.createNewFile();
				System.out.println("File created: "+getNombre() + ".txt" );
			}
		} catch (IOException e) {
		}
		try {
			// Create a RandomAccessFile in "rw" mode
			RandomAccessFile file = new RandomAccessFile(getNombre() + ".txt", "rw");
			// Move the file pointer to the end of the file
			file.seek(file.length());
			// Write the user input to the file
			file.writeBytes(super.getComposicion());
			// Close the file
			file.close();
			System.out.println("String appended to the file successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void creacion_base_de_datos(String usuario) {
		String filename = usuario + "simples.txt";
		try {
			File file = new File(filename);
			// Create the file if it doesn't exist
			if (file.exists()) {
				file.createNewFile();
				System.out.println("File created: " + filename);
			}
			// Open the file in append mode
			FileWriter fileWriter = new FileWriter(file, true);
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
			// Append the user input to the file
			bufferedWriter.write(getNombre() + ".txt");
			bufferedWriter.newLine();
			// Close the writers
			bufferedWriter.close();
			fileWriter.close();
			System.out.println("String appended to data base file: " + getNombre() + ".txt");
		} catch (IOException e) {
			System.out.println("An error occurred while appending the path to the file.");
			e.printStackTrace();
		}
		
	}
	public static String buscar(String usuario, String datoBuscado ) {
		String Datos="";
	    try (BufferedReader reader = new BufferedReader(new FileReader(usuario+"simples.txt"))) {
            String linea;
            boolean encontrado = false;
            while ((linea = reader.readLine()) != null) {
                if (linea.equals(datoBuscado+ ".txt")) {
                    System.out.println("¡Dato encontrado en el archivoaaaaaa!");
                    encontrado = true;
                    Datos=leer(datoBuscado+ ".txt");
                    break;
                }
            }

            if (!encontrado) {
                System.out.println("Dato no encontrado en el archivo.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("MAS PILLADOOOOOOOO");
        }
	    return Datos;
		
	}
	public static String leer(String nombreArchivo) {
		 StringBuilder contenidoLeido = new StringBuilder();

	        try (RandomAccessFile archivo = new RandomAccessFile(nombreArchivo, "r")) {
	            // Mover el puntero al inicio del archivo
	            archivo.seek(0);

	            // Leer el contenido desde el archivo
	            byte[] buffer = new byte[(int) archivo.length()];
	            archivo.readFully(buffer);

	            contenidoLeido.append(new String(buffer));
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return contenidoLeido.toString();
		
	}
	public static void eliminar(String nombreArchivo, String contenidoLineaEliminar) {
        File borrar = new File(contenidoLineaEliminar);
        borrar.delete();
		 try {
	            File inputFile = new File(nombreArchivo);
	            File tempFile = new File("temp.txt");

	            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
	            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

	            String currentLine;

	            while ((currentLine = reader.readLine()) != null) {
	                // Verificar si la línea contiene el contenido a eliminar
	                if (!currentLine.contains(contenidoLineaEliminar)) {
	                    writer.write(currentLine);
	                    writer.newLine();
	                }
	            }

	            writer.close();
	            reader.close();

	            // Copiar el contenido del archivo temporal al archivo original
	            Files.copy(tempFile.toPath(), inputFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

	            // Eliminar el archivo temporal
	            tempFile.delete();
				JOptionPane.showMessageDialog(null, "Cancion eliminada");

	            System.out.println("Línea eliminada exitosamente.");

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
		
	}
	
	public static void modificar(String archivoModificar,String data) {
		//vacio
		try {
            FileWriter fileWriter = new FileWriter(archivoModificar, false);
            fileWriter.close();
            System.out.println("File "+archivoModificar+" compuestas.txt"+" has been cleared.");
        } catch (IOException e) {
            e.printStackTrace();
        }
		//reescribo
		try {
			// Create a RandomAccessFile in "rw" mode
			RandomAccessFile file = new RandomAccessFile(archivoModificar, "rw");
			// Move the file pointer to the end of the file
			file.seek(file.length());
			// Write the user input to the file
			file.writeBytes(data);
			// Close the file
			file.close();
			System.out.println("String appended to the file successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static ArrayList<String> listar(String nombreArchivo) {
		ArrayList<String> listaDatos = new ArrayList<>();
		String[] nombres;
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            // Leer cada línea y almacenar en el ArrayList
            while ((linea = reader.readLine()) != null) {
                nombres = linea.split("\\.");
                System.out.println("ERRRORRR"+nombres[0]);
                listaDatos.add(nombres[0]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaDatos;
	}
}

























