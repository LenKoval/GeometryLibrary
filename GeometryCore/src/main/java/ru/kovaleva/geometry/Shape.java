package ru.kovaleva.geometry;

public interface Shape {

    double getArea();

    double getPerimeter();

    default String getDescription() {
        return "Площадь: " + getArea() + ", периметр: " + getPerimeter();
    }
}
