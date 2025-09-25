package org.example.helpers;

import org.example.models.Point;

public class Calculator {
    static long runTime;
    public static Boolean calculate(Point point) {
        long startTime = System.nanoTime(); // старт таймера
        boolean res = false;
        // определение координатной четверти
        if(point.x >= 0 && point.y >= 0) res = isInRectangle(point);
        if(point.x <= 0 && point.y <= 0) res = isInCircle(point);
        if(point.x >= 0 && point.y <= 0) res = isInTriangle(point);

        long endTime = System.nanoTime(); // конец таймера
        runTime = endTime - startTime;
        return res;
    }

    public static String getRunTime() {
        return Long.toString(runTime);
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
