package ej4;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
        File fichero = new File("palindromos.txt");
        
        System.out.println("COMPROBAR PALÍNDROMOS");
        System.out.println("Archivo: " + fichero.getName());
        System.out.println("Ruta: " + fichero.getAbsolutePath());
        
        int opcion;
        
        do {
        	
            System.out.println("0. Salir");
            System.out.println("1. Comprobar número");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            
            switch (opcion) {
            
            
            
	            case 0:
	            	
	                System.out.println("Saliendo");
	                
	               break;
            
                case 1:
                	
                    System.out.print("Número: ");
                    int numero = sc.nextInt();
                    
                    if (Operaciones.esPalindromo(numero)) {
                    	
                        System.out.println(numero + " Es palíndromo");
                        
                        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) {
                        	
                            bw.write(String.valueOf(numero));
                            bw.newLine();
                            
                            System.out.println("Guardado");
                            
                        } catch (IOException e) {
                        	
                            System.out.println("Error escritura: " + e.getMessage());
                        }
                        
                     
                    } else {
                    	
                        System.out.println(numero + " No es palíndromo.");
                    }
                    
                    break;
                    
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        
        sc.close();
		
	}

}


