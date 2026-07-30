package com.restaurant;

public class RestaurantTest {

	public static void main(String[] args) {
		
	
		Restaurante rest1;
		Restaurante rest2;
		
		System.out.println("===== Instancia del primer restaurante");
		
		rest1 = new Restaurante();
		
		rest1.nombre ="Cevicheria Costeña";
		rest1.direccion="Guayaquil, Sur";
		rest1.calificacion = 5.4;
		
		System.out.println("Restaurante: "+  rest1.nombre);
		System.out.println("Ubicado en: "+ rest1.direccion);
		System.out.println("Tiene una calificacion de: "+ rest1.calificacion);
		
		System.out.println("===== Instancia del segundo restaurante====");
		
		rest2 = new Restaurante();
		
		rest2.nombre = "Hornados de Sangolqui";
		rest2.direccion = "Sangolqui, junto al triangulo";
		rest2.calificacion = 4.8;
		
		System.out.println("Restaurante: "+ rest2.nombre);
		System.out.println("Ubicado en: "+ rest2.direccion);
		System.out.println("Tiene una calificación de: "+ rest2.calificacion);
		

	}

}
