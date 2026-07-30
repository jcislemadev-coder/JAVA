package com.restaurant;

public class PlatoTest {

	public static void main(String[] args) {
		Plato platoA;
		Plato platoB;
		Plato platoC;
		
		System.out.println("=====Plato: A");
		
		platoA = new Plato();
		platoA.nombre = "Hornado";
		platoA.tipo= "Plato Fuerte";
		platoA.precio = 5.80;
		platoA.disponible = true;
		
		platoB = new Plato();
		
		platoB.nombre ="Encebollado";
		platoB.tipo = "Plato Fuerte";
		platoB.precio = 3.50;
		platoB.disponible = false;
		
		platoC = new Plato();
		
		platoC.nombre = "Ceviche";
		platoC.tipo = "Plato Fuerte";
		platoC.precio = 7.50;
		platoC.disponible = true;
		
		
		System.out.println("Nombre del Plato: "+ platoA.nombre);
		System.out.println("Tipo de plato: "+ platoA.tipo);
		System.out.println("Precio del plato: "+ platoA.precio);
		System.out.println("¿Esta el plato disponbile?: "+ platoA.disponible);
		
		System.out.println("================");
		System.out.println("====Plato B====");
		System.out.println("Nombre del Plato: "+ platoB.nombre);
		System.out.println("Tipo de plato: "+ platoB.tipo);
		System.out.println("Precio del plato: "+ platoB.precio);
		System.out.println("¿Esta el plato disponible: "+ platoB.disponible);
		
		System.out.println("======Plato C =====");
		System.out.println("Nombre del Plato: "+ platoC.nombre);
		System.out.println("Tipo de plato: "+ platoC.tipo);
		System.out.println("Precio del plato: "+ platoC.precio);
		System.out.println("¿Esta el plato disponible?: "+ platoC.disponible);
	
		

	}

}
