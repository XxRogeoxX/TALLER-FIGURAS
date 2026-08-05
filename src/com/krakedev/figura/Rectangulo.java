package com.krakedev.figura;

public class Rectangulo {

	private double base;
	private double altura;

	public Rectangulo() {

	}

	public Rectangulo(double base, double altura) {
	    this.base = base;
	    this.altura = altura;
	}

	// Getters
	public double getBase() {
		return base;
	}

	public double getAltura() {
		return altura;
	}

	// Setters
	public void setBase(double base) {
		this.base = base;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public double calcularPerimetro() {
	    double perimetro = 2 * base + 2 * altura;
	    return perimetro;
	}

	public double calcularArea() {
	    double area = base * altura;
	    return area;
	}

}