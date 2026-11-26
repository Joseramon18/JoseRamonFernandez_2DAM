package unidad1.ejerciciosRepasoExamen;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio1 {

	static Scanner sc = new Scanner (System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Introduce el nombre del fichero: ");
		String nombreFichero = sc.nextLine();
		
		int contador = 0;
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(nombreFichero));
			String linea = br.readLine();
			
			while(linea != null) {
				System.out.println(linea);
				contador++;
				linea = br.readLine();
			}
			
			System.out.println("Número total de líneas: "+contador);
		} catch (IOException e) {
			System.out.println("Error al leer el fichero, comprueba que existe y la ruta es la correcta.");
		}
	}
}
