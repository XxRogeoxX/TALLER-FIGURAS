package com.krakedev.figura;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo();

		r1.base = 4.5f;
		r1.altura = 2.5f;

		double perimetroR1 = r1.calcularPerimetro();
		

		System.out.println("***********************************");
		System.out.println("RECTANGULO 1");
		System.out.printf("Perimetro: %.2f%n", perimetroR1);
		
		
		Rectangulo r2 = new Rectangulo();

		r2.base = 6.0f;
		r2.altura = 3.0f;

		double perimetroR2 = r2.calcularPerimetro();
		
		System.out.println("***********************************");
		System.out.println("RECTANGULO 2");
		System.out.printf("Perimetro: %.2f%n", perimetroR2);
		
		
		Rectangulo r3 = new Rectangulo();

		r3.base = 8.5f;
		r3.altura = 4.2f;

		double perimetroR3 = r3.calcularPerimetro();
		
		System.out.println("***********************************");
		System.out.println("RECTANGULO 3");
		System.out.printf("Perimetro: %.2f%n", perimetroR3);
		
	}

}
