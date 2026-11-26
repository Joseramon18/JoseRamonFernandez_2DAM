package unidad1.ejerciciosSerializacion.ejercicio1;

import java.io.Serializable;

public class Vehiculo implements Serializable {

	private String matricula;
	private String marca;
	private String modelo;
	private double precio;
	
	public Vehiculo(String matricula, String marca, String modelo, double precio) {
		this.matricula = matricula;
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", precio=" + precio
				+ "]";
	}
	
	
	
}
