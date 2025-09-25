package org.example.models;

public record RequestData(double x, double y, double r) {
    public Point toPoint() {
        return new Point(x, y, r);
    }
}
