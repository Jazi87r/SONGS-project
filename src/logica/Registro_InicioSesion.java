package logica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Registro_InicioSesion {
	public static void registros(String d) {
		try {
			File file = new File("registros.txt");

			// Create the file if it doesn't exist
			if (!file.exists()) {
				file.createNewFile();
				System.out.println("File created: " + "registros.txt");
			}

			// Open the file in append mode
			FileWriter fileWriter = new FileWriter(file, true);
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

			// Append the user input to the file
			bufferedWriter.write(d);
			bufferedWriter.newLine();

			// Close the writers
			bufferedWriter.close();
			fileWriter.close();

			System.out.println("String appended to file: " + "registros.txt");
		} catch (IOException e) {
			System.out.println("An error occurred while appending the string to the file.");
			e.printStackTrace();
		}
	}
	public static String iniciar_sesion(String d) {
		String usuario="";
		try {
			FileReader fileReader = new FileReader("registros.txt");
			BufferedReader bufferedReader = new BufferedReader(fileReader);
			String line;
			boolean found = false;

			while ((line = bufferedReader.readLine()) != null) {
				if (line.contains(d)) {
					found = true;
					String[] parts = d.split(" ");
					System.out.println("bienvenido, "+parts[0]);
					usuario=parts[0];
				}
			}

			if (!found) {
				System.out.println("contraseña o usuario incorrectos ");	
			}
			// Close the readers
			bufferedReader.close();
			fileReader.close();
		} catch (IOException e) {
		}
		return usuario;
	}

}