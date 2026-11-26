package unidad1.ejerciciosRepasoExamen;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.Scanner;

public class GestorIncidencias {

	static Scanner sc = new Scanner(System.in);
	
	static Path carpeta = Path.of("empresa");
	static Path fichero = carpeta.resolve("incidencias.txt");
	static Path backup = carpeta.resolve("backup");
	
	public static void main(String[] args) {
		int opcion =0;
		
		do {
			System.out.println("==== GESTOR DE INCIDENCIAS ====");
			System.out.println("1. Mostrar ruta absoluta total.");
			System.out.println("2. Consultar información de un fichero.");
			System.out.println("3. Crear carpetas y fichero");
            System.out.println("4. Mostrar incidencias y contarlas");
            System.out.println("5. Añadir una incidencia");
            System.out.println("6. Mostrar contenido de una carpeta");
            System.out.println("7. Modificar una incidencia");
            System.out.println("8. Eliminar una incidencia");
            System.out.println("9. Crear copia de seguridad");
            System.out.println("10. Salir");
            System.out.print("Elige una opción: ");
            
            try {
				opcion = Integer.parseInt(sc.nextLine());
				
				switch (opcion) {
				case 1:
					mostrarRuta();
					break;
				case 2:
					consultarInformacion();
					break;
				case 3:
					crearEstructura();
					break;
				case 4:
					mostrarIncidencias();
					break;
					/*
				case 5:
					anadirIncidencia();
					break;
				case 6:
					listarIncidencias();
					break;
				case 7:
					modificarIncidencia();
					break;
				case 8:
					eliminarIncidencia();
					break;
				case 9:
					copiarSeguridad();
					break;
				case 10:
					System.out.println("Programa finalizado.");
					break;
**/
				default:
					System.out.println("Opción incorrecta.");
					
				}
			} catch (NumberFormatException e) {
				System.err.println("Debes introducir un número.");
			}
		} while (opcion!=10);
		
		sc.close();
	}

	private static void mostrarIncidencias() {
		// TODO Auto-generated method stub
		if (!Files.isRegularFile(fichero)) {
			System.out.println("No existe el fichero. Usa primero la opción 3.");
			return;
		}
		
		int contador = 0;
		
		try(BufferedReader br = new BufferedReader(new FileReader(fichero.toFile(),StandardCharsets.UTF_8))) {
			String linea;
			
			while ((linea = br.readLine()) != null) {
				System.out.println(linea);
				contador++;
			}
			System.out.println("Total de incidencias: "+contador);
			
		} catch (IOException e) {
			// TODO: handle exception
			System.err.println("Error de lectura.");
		}
		
	}

	private static void crearEstructura() {
		// TODO Auto-generated method stub
		try {
			Files.createDirectories(carpeta);
			Files.createDirectories(backup);
			
			if (!Files.exists(fichero)) {
				Files.createFile(fichero);
				System.out.println("Fichero creado.");
			}else {
				System.out.println("El fichero ya existia.");
			}
		} catch (IOException e) {
			// TODO: handle exception
			System.err.println("Error al crear la estructura: "+e.getMessage());
		}
		
	}

	private static void consultarInformacion() {

		System.out.println("Introduce una ruta: ");
		Path ruta = Path.of(sc.nextLine());
		
		if (!Files.exists(ruta)) {
			System.out.println("La ruta no existe.");
			return;
		}
		
		try {
			System.out.println("Nombre: "+ruta.getFileName());
			System.out.println("Ruta absoluta: "+ruta.toAbsolutePath());
			
			System.out.println("Es fichero: "+Files.isRegularFile(ruta));
			System.out.println("Es directorio: "+Files.isDirectory(ruta));
			System.out.println("Se puede leer: "+Files.isReadable(ruta));
			System.out.println("Se puede escribir: "+Files.isWritable(ruta));
			
			if (Files.isRegularFile(ruta)) {
				System.out.println("Tamaño: "+Files.size(ruta)+"bytes");
			}
			FileTime fecha = Files.getLastModifiedTime(ruta);
			System.out.println("Última modificación: "+fecha);
		} catch (IOException e) {
			System.err.println("Error al consultar: "+e.getMessage());
		}
	}

	private static void mostrarRuta() {
		// TODO Auto-generated method stub
		Path actual = Path.of("user.dir");
		
		System.out.println("Directorio actual: "+actual.toAbsolutePath());
	}
}
