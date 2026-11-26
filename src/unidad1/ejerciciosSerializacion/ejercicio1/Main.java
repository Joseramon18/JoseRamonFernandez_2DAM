package unidad1.ejerciciosSerializacion.ejercicio1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	private static final String FICHERO = "vehiculos.dat";
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		int opcion;
		
		do {
			System.out.println("====GESTIÓN DE VEHÍCULOS====");
			System.out.println("1.Dar de alta un vehículo.");
			System.out.println("2.Mostrar todos los vehículos.");
			System.out.println("3.Buscar vehículos por marca o modelo.");
			System.out.println("4.Modificar el precio de un vehículo.");
			System.out.println("5.Eliminar un vehículo.");
			System.out.println("6.Mostrar el vehículo de mayor precio.");
			System.out.println("0.Salir.");
			System.out.println("Elige una opción:");
			opcion = sc.nextInt();
			sc.nextLine();
			
			switch (opcion) {
			case 1:
				altaVehiculo(sc);
				break;
			case 2:
				mostrarVehiculo();
				break;
			case 3:
				buscarVehiculos(sc);
				break;
			case 4:
				modificarPrecio(sc);
				break;
			case 5:
				eliminarVehiculo(sc);
				break;
			case 6:
				mostrarMasCaro();
				break;
				
			default:
				System.out.println("Opción incorrecta.");
				break;
			}
		} while (opcion!=0);
		
			sc.close();
	}

	

	private static void mostrarMasCaro() {
		// TODO Auto-generated method stub
		ArrayList<Vehiculo> vehiculos = leerVehiculos();
		
		if (vehiculos.isEmpty()) {
			System.out.println("No hay vehículos almacenados");
			return;
		}
		
		Vehiculo masCaro = vehiculos.get(0);
		
		for (Vehiculo v : vehiculos) {
			if (v.getPrecio()>masCaro.getPrecio()) {
				masCaro = v;
			}
		}
		System.out.println("\n---VEHÍCULO MÁS CARO---");
		System.out.println(masCaro);
	}



	private static ArrayList<Vehiculo> leerVehiculos() {
		// TODO Auto-generated method stub
		File fichero = new File(FICHERO);
		if (!fichero.exists()) {
			return new ArrayList<>();
		}
		try {
			FileInputStream fis = new FileInputStream(FICHERO);
			
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			ArrayList<Vehiculo> vehiculos = (ArrayList<Vehiculo>) ois.readObject();
			ois.close();
			fis.close();
			return vehiculos;
		} catch (IOException | ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println("Error al leer los vehículos.");
			e.printStackTrace();
			return new ArrayList<>();
		}
		
	}



	private static void eliminarVehiculo(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduce la matrícula del vehículo a eliminar: ");
		String matricula = sc.nextLine();
		
		ArrayList<Vehiculo> vehiculos = leerVehiculos();
		
		boolean eliminado = false;
		
		for (int i = 0; i < vehiculos.size(); i++) {
			if (vehiculos.get(i).getMatricula().equalsIgnoreCase(matricula)) {
				vehiculos.remove(i);
				eliminado = true;
				
				System.out.println("Vehículo eliminado correctamente.");
				break;
			}
		}
		
		if (eliminado) {
			guadarVehiculos(vehiculos);
		}else {
			System.out.println("No existe ningú vehículo con esa matrícula");
		}
		
	}



	private static void guadarVehiculos(ArrayList<Vehiculo> vehiculos) {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fos = new FileOutputStream(FICHERO);
			
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			oos.writeObject(vehiculos);
			
			oos.close();
			fos.close();
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error al guardar los vehículos.");
			e.printStackTrace();
		}
	}



	private static void modificarPrecio(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduce una matricula: ");
		String matricula = sc.nextLine();
		
		ArrayList<Vehiculo> vehiculos = leerVehiculos();
		
		boolean encontrado = false;
		
		for (Vehiculo v : vehiculos) {
			if (v.getMatricula().equalsIgnoreCase(matricula)) {
				
				System.out.println("Nuevo precio: ");
				double nuevoPrecio = sc.nextDouble();sc.nextLine();
				
				v.setPrecio(nuevoPrecio);
				encontrado = true;
				
				System.out.println("Precio modificado correctamente.");
				break;
			}
		}
		if (!encontrado) {
			System.out.println("No existe ningún vehículo con esa matrícula");
		}else {
			guadarVehiculos(vehiculos);
		}
		
	}



	private static void buscarVehiculos(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Introduce la marca o modelo a buscar: ");
		String texto = sc.nextLine().toLowerCase();
		
		ArrayList<Vehiculo> vehiculos = leerVehiculos();
		
		boolean encontrado = false;
		
		for (Vehiculo v : vehiculos) {
			if (v.getMarca().toLowerCase().contains(texto)||v.getModelo().toLowerCase().contains(texto)) {
				System.out.println(v);
				encontrado = true;
			}
		}
		
		if (!encontrado) {
			System.out.println("No se encontraron vehículos.");
		}
		
	}



	private static void mostrarVehiculo() {
		// TODO Auto-generated method stub
		ArrayList<Vehiculo> vehiculos= leerVehiculos();
		
		if (vehiculos.isEmpty()) {
			System.out.println("No hay vehiculos almacenados");
			return;
		}
		
		System.out.println("\n---VEHÍCULOS---");
		for (Vehiculo v : vehiculos) {
			System.out.println(v);
		}
		
	}

	private static void altaVehiculo(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Matricula: ");
		String matricula = sc.nextLine();
		
		System.out.println("Marca: ");
		String marca = sc.nextLine();
		
		System.out.println("Modelo: ");
		String modelo = sc.nextLine();
		
		System.out.println("Precio: ");
		double precio = sc.nextDouble(); sc.nextLine();
		
		Vehiculo nuevo = new Vehiculo(matricula, marca, modelo, precio);
		
		ArrayList<Vehiculo> vehiculos = leerVehiculos();
		
		vehiculos.add(nuevo);
		
		guadarVehiculos(vehiculos);;
		
		System.out.println("Vehiculo añadido correctamente.");
	}
	
}
