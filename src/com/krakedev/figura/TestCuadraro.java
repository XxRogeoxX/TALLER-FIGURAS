package com.krakedev.figura;

public class TestCuadraro {

	public static void main(String[] args) {
		Cuadrado c1 = new Cuadrado();

		c1.lado = 2.78;

		double perimetroC1 = c1.calcularPerimetro();
		double areaC1 = c1.calcularArea();

		System.out.println("***********************************");
		System.out.println("CUADRADO 1");
		System.out.printf("Perimetro: %.2f%n", perimetroC1);
		System.out.printf("Area: %.2f%n", areaC1);
		
		Cuadrado c2 = new Cuadrado();

		c2.lado = 4.5;

		double perimetroC2 = c2.calcularPerimetro();
		double areaC2 = c2.calcularArea();

		System.out.println("***********************************");
		System.out.println("CUADRADO 2");
		System.out.printf("Perimetro: %.2f%n", perimetroC2);
		System.out.printf("Area: %.2f%n", areaC2);
		
		Cuadrado c3 = new Cuadrado();

		c3.lado = 6.0;

		double perimetroC3 = c3.calcularPerimetro();
		double areaC3 = c3.calcularArea();

		System.out.println("***********************************");
		System.out.println("CUADRADO 3");
		System.out.printf("Perimetro: %.2f%n", perimetroC3);
		System.out.printf("Area: %.2f%n", areaC3);

	}

}
