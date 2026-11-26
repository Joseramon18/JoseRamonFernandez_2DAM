package unidad1.ejerciciosRepasoExamen;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio4 {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Introduce el nombre del fichero original: ");
		String nombre = sc.nextLine();
		
		System.out.println("Introduce el nombre del nuevo fichero:");
		String nombre2 = sc.nextLine();
		
		try(BufferedReader br = new BufferedReader(new FileReader(nombre)); BufferedWriter bw = new BufferedWriter(new FileWriter(nombre2))) {
			
			String linea = br.readLine();
			
			while (linea!=null) {
				String resultado = "";
				
				for (int i = 0; i < linea.length(); i++) {
					
					char caracter = linea.charAt(i);
					if (Character.isUpperCase(caracter)) {
						resultado+= Character.toLowerCase(caracter);
					}else if (Character.isLowerCase(caracter)) {
						resultado+=Character.toUpperCase(caracter);
					}else {
						resultado+=caracter;
					}
				}
				bw.write(resultado);
				bw.newLine();
				
				linea= br.readLine();
			}
			System.out.println("Fichero transformado correctamente.");
			String destino = sc.nextLine();
			System.out.println("El fichero nuevo está en: "
			        + new java.io.File(destino).getAbsolutePath());
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Erro al trabajar con los ficheros. "+e.getMessage());
		}
	}
	
}
