package com.chirag.GenaricAssignment;

import java.util.ArrayList;
import java.util.Iterator;

class ArrayListExample {

	private static <T> int total_perimeter(ArrayList<T> rects) {

		Iterator<T> itr = rects.iterator();
		int total = 0;
		int ans = 0;
		while (itr.hasNext()) {
			ans = (int) ((Rectangle) itr.next()).perimeter();

			total = total + ans;
		}

		return total;
	}

	private static <T> double total_area(ArrayList<? extends TwoDShape> obj) {

		@SuppressWarnings("unchecked")
		Iterator<T> itr = (Iterator<T>) obj.iterator();
		double total = 0;
		double ans = 0;
		while (itr.hasNext()) {
			ans = (double) ((TwoDShape) itr.next()).area();

			total = total + ans;
		}

		return total;
	}

	@SuppressWarnings("unchecked")
	private static <T> void add_empties(ArrayList<T> obj) {

		obj.add((T) new Circle(0.0));
		obj.add((T) new Cone(0.0, 0.0));
		obj.add((T) new Rectangle(0.0, 0.0));
		obj.add((T) new Sphere(0.0));

	}

	private static <T> void describe_all(ArrayList<T> shapes) {

		int count = 0;

		Iterator<T> itr = shapes.iterator();
		while (itr.hasNext()) {
			((GeometricShape) itr.next()).describe();
			count++;
		}

		System.out.println("Total number of Shapes : " + count);
	}

	private static <T> ArrayList<T> supersized_list(ArrayList<T> rects) {

		ArrayList<T> objArray = new ArrayList<T>();

		Iterator<T> itr = rects.iterator();

		while (itr.hasNext()) {

			objArray.add((T) ((GeometricShape) itr.next()).supersizes());
		}

		return objArray;
	}

	public static void main(String[] args) {

		ArrayList<GeometricShape> shapes = new ArrayList<GeometricShape>();
		System.out.println();
		System.out.print("Example with a list of shapes with a circle, ");
		System.out.println("a cone, and some empty shapes");

		shapes.add(new Circle(1.0));
		shapes.add(new Cone(2.0, 3.0));

		add_empties(shapes);
		describe_all(shapes);

		System.out.println();
		System.out.println("Example with a list of rectangles");
		ArrayList<Rectangle> rects = new ArrayList<Rectangle>();
		rects.add(new Rectangle(2.0, 3.0));
		rects.add(new Rectangle(5.0, 5.0));
		describe_all(rects);

		System.out.print("total area of rectangles: ");
		System.out.println(total_area(rects));
		System.out.print("total perimeter of rectangles: ");
		System.out.println(total_perimeter(rects));

		System.out.println();
		System.out.print("Example with a list of 2d shapes with a circle ");
		System.out.println("and a rectangle");

		ArrayList<TwoDShape> flat_shapes = new ArrayList<TwoDShape>();
		flat_shapes.add(new Rectangle(10.0, 10.0));
		flat_shapes.add(new Circle(2.0));
		describe_all(flat_shapes);
		System.out.print("total area of flat shapes: ");
		System.out.println(total_area(flat_shapes));

		ArrayList<Sphere> spheres = new ArrayList<Sphere>();
		spheres.add(new Sphere(10.0));
		spheres.add(new Sphere(50.0));
		spheres.add(new Sphere(0.0));
		System.out.println();
		System.out.println("Example list of spheres");
		describe_all(spheres);

		System.out.println();
		System.out.println("supersizing a list of rectangles");
		ArrayList<Rectangle> double_rects = supersized_list(rects);
		describe_all(double_rects);
		System.out.println();
		System.out.println("supersizing a list of spheres");
		ArrayList<Sphere> double_spheres = supersized_list(spheres);
		describe_all(double_spheres);
	}
}
