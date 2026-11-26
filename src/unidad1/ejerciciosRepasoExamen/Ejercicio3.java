package unidad1.ejerciciosRepasoExamen;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio3 {

	static Scanner sc = new Scanner (System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Introduce el nombre del fichero.");
		String nombreFichero = sc.nextLine();
		
		try ( FileWriter fw = new FileWriter(nombreFichero,true)) {
			
			System.out.println("Cuantas personas quieres añadir.");
			int cantidad = Integer.parseInt(sc.nextLine());
			
			for (int i = 0; i < cantidad; i++) {
				System.out.println("Introduce el nombre: ");
				String nombre = sc.nextLine();
				
				System.out.println("Introduce los apellidos: ");
				String apellidos = sc.nextLine();
				
				System.out.println("Introduce el teléfono: ");
				String telefono = sc.nextLine();
				
				fw.write(nombre+";"+apellidos+";"+telefono);
				fw.write(System.lineSeparator());
			}
			System.out.println("Personas guardadas correctamente.");
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error al guardar las personas.");
		}
	}
}
