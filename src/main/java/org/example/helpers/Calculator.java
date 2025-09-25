package org.example.helpers;

import org.example.models.Point;

public class Calculator {

    public static Boolean calculate(Point point) {
        // определение координатной четверти
        if(point.x >= 0 && point.y >= 0) return isInRectangle(point);
        if(point.x <= 0 && point.y <= 0) return isInCircle(point);
        if(point.x >= 0 && point.y <= 0) return isInTriangle(point);
        return false;
    }

    private static Boolean isInTriangle(Point point) {
        return point.y >= point.x - point.r;
    }

    private static Boolean isInCircle(Point point) {
        return point.x*point.x + point.y*point.y <= point.r*point.r;
    }

    private static Boolean isInRectangle(Point point) {
        return point.x <= point.r / 2 && point.y <= point.r;
    }
}
