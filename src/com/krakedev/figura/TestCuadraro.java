package com.krakedev.figura;

public class TestCuadraro {

	public static void main(String[] args) {
		Cuadrado c1 = new Cuadrado(2.78);

		System.out.println("***********************************");
		System.out.println("CUADRADO 1 - Valores iniciales (constructor)");
		System.out.printf("Lado: %.2f%n", c1.getLado());
		System.out.printf("Perimetro: %.2f%n", c1.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c1.calcularArea());

		c1.setLado(3.5);

		System.out.println("CUADRADO 1 - Después de usar el setter");
		System.out.printf("Lado: %.2f%n", c1.getLado());
		System.out.printf("Perimetro: %.2f%n", c1.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c1.calcularArea());


		Cuadrado c2 = new Cuadrado(4.5);

		System.out.println("***********************************");
		System.out.println("CUADRADO 2 - Valores iniciales (constructor)");
		System.out.printf("Lado: %.2f%n", c2.getLado());
		System.out.printf("Perimetro: %.2f%n", c2.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c2.calcularArea());

		c2.setLado(5.0);

		System.out.println("CUADRADO 2 - Después de usar el setter");
		System.out.printf("Lado: %.2f%n", c2.getLado());
		System.out.printf("Perimetro: %.2f%n", c2.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c2.calcularArea());


		Cuadrado c3 = new Cuadrado(6.0);

		System.out.println("***********************************");
		System.out.println("CUADRADO 3 - Valores iniciales (constructor)");
		System.out.printf("Lado: %.2f%n", c3.getLado());
		System.out.printf("Perimetro: %.2f%n", c3.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c3.calcularArea());

		c3.setLado(7.2);

		System.out.println("CUADRADO 3 - Después de usar el setter");
		System.out.printf("Lado: %.2f%n", c3.getLado());
		System.out.printf("Perimetro: %.2f%n", c3.calcularPerimetro());
		System.out.printf("Area: %.2f%n", c3.calcularArea());

	}

}