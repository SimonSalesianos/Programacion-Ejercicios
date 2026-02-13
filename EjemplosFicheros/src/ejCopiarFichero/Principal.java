package ejCopiarFichero;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Principal {

	public static void main(String[] args) {

		
		
		try {
			
			FileReader flE=new FileReader("Origen.txt");
			BufferedReader fE=new BufferedReader(flE);
			
			FileWriter flS=new FileWriter("Destino.txt");
			BufferedWriter fS=new BufferedWriter(flS);
			String texto="";
			while(texto!=null) {
				
				texto=fE.readLine();
				if(texto!=null) {
					fS.write(texto);
					fS.newLine();
				}
				
			}
			System.out.println("Copiando Origen en destino");
			fS.close();
			
		} catch (IOException e) {
			System.out.println("Error");
		}
		
		
		
	}

}
