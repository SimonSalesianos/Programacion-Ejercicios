package ej3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		
		
		Scanner scanner = new Scanner(System.in);
        File fichero = new File("resultados_americas_cup.txt");
        
        System.out.println("Archivo: " + fichero.getName() + 
                          (fichero.exists() ? " existe" : " no existe"));
        System.out.println("Ruta absoluta: " + fichero.getAbsolutePath());
        
        try (
        		
        	FileWriter fw = new FileWriter(fichero, true);  
            BufferedWriter bw = new BufferedWriter(fw)) {
            
            bw.write("Nombre,Posicion,Tiempo,Carrera");
            
            bw.newLine();
            
            System.out.print("Número de barcos: ");
            int numBarcos = scanner.nextInt();
            scanner.nextLine();
            
            for (int i = 1; i <= numBarcos; i++) {
            	
                System.out.println("\nBarco " + i + ":");
                
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Posición: ");
                String posicion = scanner.nextLine();
                System.out.print("Tiempo: ");
                String tiempo = scanner.nextLine();
                System.out.print("Carrera: ");
                String carrera = scanner.nextLine();
                
                bw.write(nombre + "," + posicion + "," + tiempo + "," + carrera);
                bw.newLine();
            }
            
            System.out.println("Guardado.");
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        scanner.close();
	}

}

