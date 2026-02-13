package ej1;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class Principal {

	public static void main(String[] args) {

		
		  File file = new File("texto.txt");
		  
		  
		  try {
	            PrintWriter pw = new PrintWriter(file);
	            
	            pw.println("Esta es la primera línea del fichero.");
	            pw.println("Esta es la segunda línea del fichero.");
	            pw.println("Esta es la tercera línea del fichero.");
	            pw.println("Esta es la cuarta línea del fichero.");
	            
	            pw.close();
	            
	            System.out.println("Fichero creado en: " + file.getAbsolutePath());
	            
	        } catch (IOException e) {
	            System.out.println("Error: " + e.getMessage());
	        }
		
	}

}
