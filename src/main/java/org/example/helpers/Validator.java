package org.example.helpers;

import org.example.models.RequestData;

public class Validator {
    private static final double X_MIN = -5.0, X_MAX = 5.0;
    private static final double Y_MIN = -5.0, Y_MAX = 5.0;
    private static final double R_MIN = 1.0, R_MAX = 4.0;

    public static void validate(RequestData data) {
        if (Double.isNaN(data.x()) || data.x() < X_MIN || data.x() > X_MAX) {
            throw new IllegalArgumentException("x должен быть числом в диапазоне ["+X_MIN+", "+X_MAX+"]");
        }
        if (Double.isNaN(data.y()) || data.y() < Y_MIN || data.y() > Y_MAX) {
            throw new IllegalArgumentException("y должен быть числом в диапазоне ["+Y_MIN+", "+Y_MAX+"]");
        }
        if (Double.isNaN(data.r()) || data.r() < R_MIN || data.r() > R_MAX) {
            throw new IllegalArgumentException("r должен быть числом в диапазоне ["+R_MIN+", "+R_MAX+"]");
        }
    }
}
