package ej4;

public class Operaciones {
	
	
	 public static boolean esPalindromo(int num) {
	        if (num < 0) return false;
	        return num == invertirNumero(num);
	    }
	
	
	   
	    private static long invertirNumero(long num) {
	        long invertido = 0;
	        while (num > 0) {
	            invertido = invertido * 10 + num % 10;
	            num /= 10;
	        }
	        return invertido;
	    }
}
