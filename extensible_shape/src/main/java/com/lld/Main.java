package com.lld;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape circle = ShapeFactory.getShape("CIRCLE", 5);
        Shape rectangle = ShapeFactory.getShape("RECTANGLE", 10, 5);
        Shape square = ShapeFactory.getShape("SQUARE", 4);

        System.out.println("Circle Area: " +
                circle.getArea());

        System.out.println("Rectangle Area: " +
                rectangle.getArea());

        System.out.println("Square Area: " +
                square.getArea());
    }
}