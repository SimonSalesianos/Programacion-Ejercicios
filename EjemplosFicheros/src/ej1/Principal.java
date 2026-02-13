package ej1;

import java.io.File;

public class Principal {

	public static void main(String[] args) {

		
		
		File file1= new File("fichero.txt");
		
		System.out.println("Archivo: " + file1.getName() +" es un archivo");
		
		//ruta relativa
		 System.out.println("Vía de acceso: " + file1.getPath());
		 //ruta absoluta
		 System.out.println("Vía de acceso absoluta:\n\t" + file1.getAbsolutePath());

		 System.out.println(file1.exists()?"El archivo existe":"Archivo inexistente");
		
		 System.out.println(file1.canRead()? "Se puede leer el archivo" :
			 "No se puede leer el archivo");
		
	}

}
