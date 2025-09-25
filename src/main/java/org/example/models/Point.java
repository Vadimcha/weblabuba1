package org.example.models;

public class Point {
    public final double x;
    public final double y;
    public final double r;

    public Point() {
        this.x = 0f;
        this.y = 0f;
        this.r = 0f;
    };

    public Point(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    };
}
