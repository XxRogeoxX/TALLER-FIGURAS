package com.krakedev.figura;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo();

		System.out.println("***********************************");
		System.out.println("RECTANGULO 1 - Valores por defecto");
		System.out.printf("Base (antes): %.2f%n", r1.getBase());
		System.out.printf("Altura (antes): %.2f%n", r1.getAltura());

		r1.setBase(4.5);
		r1.setAltura(2.5);

		double perimetroR1 = r1.calcularPerimetro();
		double areaR1 = r1.calcularArea();

		System.out.println("RECTANGULO 1 - Después de usar los setters");
		System.out.printf("Base (después): %.2f%n", r1.getBase());
		System.out.printf("Altura (después): %.2f%n", r1.getAltura());
		System.out.printf("Perimetro: %.2f%n", perimetroR1);
		System.out.printf("Area: %.2f%n", areaR1);


		Rectangulo r2 = new Rectangulo();

		System.out.println("***********************************");
		System.out.println("RECTANGULO 2 - Valores por defecto");
		System.out.printf("Base (antes): %.2f%n", r2.getBase());
		System.out.printf("Altura (antes): %.2f%n", r2.getAltura());

		r2.setBase(6.0);
		r2.setAltura(3.0);

		double perimetroR2 = r2.calcularPerimetro();
		double areaR2 = r2.calcularArea();

		System.out.println("RECTANGULO 2 - Después de usar los setters");
		System.out.printf("Base (después): %.2f%n", r2.getBase());
		System.out.printf("Altura (después): %.2f%n", r2.getAltura());
		System.out.printf("Perimetro: %.2f%n", perimetroR2);
		System.out.printf("Area: %.2f%n", areaR2);


		Rectangulo r3 = new Rectangulo();

		System.out.println("***********************************");
		System.out.println("RECTANGULO 3 - Valores por defecto");
		System.out.printf("Base (antes): %.2f%n", r3.getBase());
		System.out.printf("Altura (antes): %.2f%n", r3.getAltura());

		r3.setBase(8.5);
		r3.setAltura(4.2);

		double perimetroR3 = r3.calcularPerimetro();
		double areaR3 = r3.calcularArea();

		System.out.println("RECTANGULO 3 - Después de usar los setters");
		System.out.printf("Base (después): %.2f%n", r3.getBase());
		System.out.printf("Altura (después): %.2f%n", r3.getAltura());
		System.out.printf("Perimetro: %.2f%n", perimetroR3);
		System.out.printf("Area: %.2f%n", areaR3);

	}

}