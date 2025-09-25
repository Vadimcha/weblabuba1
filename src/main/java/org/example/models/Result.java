package org.example.models;

public class Result {
    public String run_time;
    public boolean hit_status;
    public double x;
    public double y;
    public double r;
    public String res;
    public String status;
    public String error;

    public Result(String run_time, boolean hit_status, double x, double y, double r, String res, String status, String error) {
        this.run_time = run_time;
        this.hit_status = hit_status;
        this.x = x;
        this.y = y;
        this.r = r;
        this.res = res;
        this.status = status;
        this.error = error;
    }
}
