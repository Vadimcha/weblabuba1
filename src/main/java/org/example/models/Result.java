package org.example.models;

public class Result {
    public boolean hit_status;
    public double x;
    public double y;
    public double r;
    public String res;
    public String status;
    public String error;

    public Result(String status, String error) {
        this.hit_status = false;
        this.x = 0;
        this.y = 0;
        this.r = 0;
        this.res = "Ошибка валидации";
        this.status = status;
        this.error = error;
    }

    public Result(boolean hit_status, double x, double y, double r, String res, String status, String error) {
        this.hit_status = hit_status;
        this.x = x;
        this.y = y;
        this.r = r;
        this.res = res;
        this.status = status;
        this.error = error;
    }
}
