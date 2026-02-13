package ejercicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Scanner scanner= new Scanner(System.in);
		int opcion, edad, minEdad=18;
		String nombre, email, caracterEspecial="@";
		
		Usuario u1= new Usuario("Simon", "sim@aaa", 18);

		List<Usuario>usuarios=new ArrayList<Usuario>();
		GestionUsuario g= new GestionUsuario(usuarios);
		
		usuarios.add(u1);

		try {
			
			do {
				
				System.out.println("0. Para salir");
				System.out.println("1. Para agregar un usuario");
				System.out.println("2. Para ver la lista de usuarios");
				
				opcion = scanner.nextInt();
		          scanner.nextLine();
				
				switch (opcion) {
				case 0:
					
					System.out.println("Saliendo");
					
					break;
				case 1:
					
					System.out.println("Introduzca su nombre");
					nombre=scanner.nextLine();
					
					System.out.println("Introduzca su email");
					email=scanner.nextLine();
					g.validarEmail(email, caracterEspecial);
					
					System.out.println("Introduzca su edad");
					edad=scanner.nextInt();
					g.calcularEdad(edad, minEdad);

					
					Usuario u2=new Usuario(nombre, email, edad);
					usuarios.add(u2);
					
					break;
				case 2:
	
					g.mostrarUsuarios();

					
					break;
				


				default:
					
					System.out.println("Elija una opción válida");
					break;
				}
				
			} while (opcion!=0);
			
			
		} catch (CalculoInvalidoException e) {
			
			System.out.println("Error de cálculo");
			
		}catch (TextoInvalidoException e) {
			
			System.out.println("Error en las cadenas de texto");
			
		}catch (ArithmeticException e) {
			
			System.out.println("Error de cálculo");
			
			
		}catch (RuntimeException e) {
			
		}
		
		
		   scanner.close();
		
		
		
	}

}
