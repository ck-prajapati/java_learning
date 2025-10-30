package com.chirag.GenaricAssignment;

class ArrayExample {
	public static void main(String[] args) {
		GeometricShape geoshapes[] = new GeometricShape[2];

		geoshapes[0] = new Circle(1.0);
		geoshapes[1] = new Cone(2.0, 3.0);

		geoshapes[0].describe();
		geoshapes[1].describe();

	}
}