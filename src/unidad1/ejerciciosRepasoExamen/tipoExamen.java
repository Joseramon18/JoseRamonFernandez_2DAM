package unidad1.ejerciciosRepasoExamen;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class tipoExamen {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int opción;

		try {
			do {
				System.out.println("====Introduzca una opción====");
				System.out.println("1. Mostrar todos los alumnos.");
				System.out.println("2. Añadir alumno.");
				System.out.println("3. Modificar alumno.");
				System.out.println("4. Borrar alumno.");
				System.out.println("5. Salir");
				opción = sc.nextInt();
				sc.nextLine();
				switch (opción) {
				case 1:
					mostrarAlumnos();
					break;
				case 2:
					añadirAlumno();
					break;
				case 3:
					modificarAlumno();
					break;
				case 4:
					borrarAlumno();
					break;
				case 5:
					break;

				default:
					System.out.println("Introduzca una dirección válida.");
					break;
				}

			} while (opción != 5);
			{
				System.out.println("Adiós");
			}

		} catch (IOException e) {
			System.out.println("Error al trabajar con el fichero.");
			e.printStackTrace();
		}
		sc.close();
	}

	private static void borrarAlumno() {
		// TODO Auto-generated method stub
		
	}

	private static void modificarAlumno() {
		// TODO Auto-generated method stub
		
	}

	private static void añadirAlumno() {
		// TODO Auto-generated method stub
		
	}

	private static void mostrarAlumnos() throws IOException {
		
		String nombre;
		System.out.println("Introduzca el nombre del fichero: ");
		nombre = sc.nextLine();
		
		File fichero = new File(nombre);
		
		if (!fichero.exists()) {
			System.out.println("El fichero todavía no existe");
			return;
		}
		
		try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
			String linea;
			int contador =0;
			
			while ((linea = br.readLine()) !=null) {
				System.out.println(linea);
				contador++;
			}
			System.out.println(contador+"\n");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
