package ru.kovaleva.geometry;

public class GeometryUtils {
    public static double squareMetersToSquareCentimeters(double m2) {
        return m2 * 10_000;
    }

    public static boolean compareByArea(Shape shape01, Shape shape02) {
        return shape01.getArea() > shape02.getArea();
    }
}