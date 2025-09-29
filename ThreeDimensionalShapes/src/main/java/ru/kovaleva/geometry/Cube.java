package ru.kovaleva.geometry;

public class Cube implements ThreeDShape {

    private double side;

    public Cube(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException();
        }
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public double getVolume() {
        return Math.pow(side, 3);
    }

    @Override
    public double getSurfaceArea() {
        return 6 * side * side;
    }
}
