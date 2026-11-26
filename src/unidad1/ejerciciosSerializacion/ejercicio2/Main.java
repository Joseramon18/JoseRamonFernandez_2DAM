package unidad1.ejerciciosSerializacion.ejercicio2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	private static final String FICHERO = "Libros.dat";
	static Scanner sc =new Scanner(System.in);
	
	public static void main(String[] args) {
		int opcion;
		do {
			System.out.println("===Indique una opción===");
			System.out.println("1.Añadir nuevo libro.");
			System.out.println("2.Mostrar todos los libros.");
			System.out.println("3.Buscar libros por título.");
			System.out.println("4.Prestar un libro.");
			System.out.println("5.Devolver libro.");
			System.out.println("6.Eliminar libro.");
			System.out.println("7.Mostrar libros disponibles.");
			System.out.println("0.Salir.");
			opcion = sc.nextInt();sc.nextLine();
			
			switch (opcion) {
			case 0:
				System.out.println("Adiós.");
				break;
			case 1:
				anadirLibro(sc);
				break;
			case 2:
				mostrarLibros();
				break;
			case 3:
				buscarLibro(sc);
				break;
			case 4:
				prestarLibro(sc);
				break;
			case 5:
				devolverLibro(sc);
				break;
			case 6:
				eliminarLibro(sc);
				break;
			case 7:
				mostrarLibrosDisponibles();
				break;

			default:
				System.out.println("Opción incorrecta");
				break;
			}
			
		} while (opcion!=0);
		
	}

	private static void mostrarLibrosDisponibles() {
		// TODO Auto-generated method stub
		ArrayList<Libro> libros = leerLibros();
		for (Libro l : libros) {
			if (l.isDisponible()==true) {
				System.out.println(l);
			}
		}
		
	}

	private static void eliminarLibro(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduzca el ISBN del libro.");
		String isbn = sc.nextLine();
		
		ArrayList<Libro> libros = leerLibros();
		boolean eliminado = false;
		
		for (int i = 0; i < libros.size(); i++) {
			if (libros.get(i).getISBN().equals(isbn)) {
				libros.remove(i);
				eliminado = true;
				
				System.out.println("Vehiculo eliminado correctamente.");
				break;
			}
		}
		if (eliminado) {
			guardarLibros(libros);
		}else {
			System.out.println("No existen libros con ese ISBN.");
		}
		
	}

	private static void devolverLibro(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduzca el ISBN del libro a devolver:");
		String isbn = sc.nextLine();
		
		ArrayList<Libro> libros = leerLibros();
		boolean encontrado = false;
		
		for (Libro l : libros) {
			if (l.getISBN().equals(isbn)) {
				encontrado = true;
				if (l.isDisponible()==false) {
					l.setDisponible(true);
					System.out.println("Libro devuelto.");
					guardarLibros(libros);
				}
			}
			break;
		}
		if (!encontrado) {
			System.out.println("El libro no existe.");
		}
		
	}

	private static void prestarLibro(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Que libro desea prestar: ");
		String isbn = sc.nextLine();
		
		boolean encontrado=false;
		
		ArrayList<Libro> libros = leerLibros();
		
		for (Libro l : libros) {
			if (l.getISBN().equals(isbn)) {
				encontrado = true;
				if (l.isDisponible()) {
					l.setDisponible(false);
					System.out.println("Libro prestado");
					guardarLibros(libros);
				}else {
					System.out.println("El libro ya esta prestado.");
				}
				break;
			}
			
		}
		if (!encontrado) {
			System.out.println("El libro no existe");
		}
		
	}

	private static void buscarLibro(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduzca el ISBN del libro.");
		String texto = sc.nextLine();
		
		ArrayList<Libro> libros = leerLibros();
		boolean encontrado= false;
		
		for (Libro l : libros) {
			if (l.getISBN().equals(texto)) {
				System.out.println(l);
				encontrado = true;
			}
			if (!encontrado) {
				System.out.println("No se encontró el libro.");
			}
		}
		
		
		
	}

	private static void mostrarLibros() {
		// TODO Auto-generated method stub
		ArrayList<Libro> libros = leerLibros();
		
		if (libros.isEmpty()) {
			System.out.println("No hay libros almacenados.");
		}else {
			System.out.println("\n---LIBROS---");
			for (Libro l : libros) {
				System.out.println(l);
			}
		}
		
	}

	private static void anadirLibro(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduzca ISBN: ");
		String isbn = sc.nextLine();
		
		System.out.println("Introduzca el titulo: ");
		String titulo = sc.nextLine();
		
		System.out.println("Introduzca el autor: ");
		String autor = sc.nextLine();
		
		System.out.println("Introduzca el año de publicación");
		int anio = sc.nextInt(); sc.nextLine();
		
		boolean disponible = true;
		
		Libro libro = new Libro(isbn, titulo, autor, anio, disponible);
		
		ArrayList<Libro> libros = leerLibros();
		
		libros.add(libro);
		
		guardarLibros(libros);
		
		System.out.println("Libro añadido correctamente.");
		
	}

	private static ArrayList<Libro> leerLibros() {
		// TODO Auto-generated method stub
		File fichero = new File(FICHERO);
		if (!fichero.exists()) {
			return new ArrayList<>();
		}
		try {
			FileInputStream fis = new FileInputStream(fichero);
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			ArrayList<Libro> libros = (ArrayList<Libro>) ois.readObject();
			ois.close();
			fis.close();
			return libros;
		} catch (IOException | ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println("Error al leer los vehiculos.");
			e.printStackTrace();
			return new ArrayList<>();
		}
	
	}

	private static void guardarLibros(ArrayList<Libro> libros) {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fos = new FileOutputStream(FICHERO);
			
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			oos.writeObject(libros);
			
			oos.close();
			fos.close();
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error al guardar los vehículos.");
			e.printStackTrace();
		}
	}
}
