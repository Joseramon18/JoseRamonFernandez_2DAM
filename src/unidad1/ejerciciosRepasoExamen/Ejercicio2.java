package unidad1.ejerciciosRepasoExamen;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio2 {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Introduce el nombre del fichero: ");
		String nombre = sc.nextLine();
		
		System.out.println("Introduce el texto que quieres añadir al fichero.");
		String texto = sc.nextLine();
		
		try {
			FileWriter fw = new FileWriter(nombre,true);
			
			fw.write(texto);
			
			fw.write(System.lineSeparator());
			fw.close();
			System.out.println("Texto añadido correctamente.");
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error a escribir el fichero."+e.getMessage());
		}
	}
}
