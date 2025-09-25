package org.example.helpers;

import org.example.models.Result;

import java.util.List;

public class ResponseBuilder {

    public static String toJson(String status, String error, List<Result> results) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        sb.append("\"status\":\"").append(status).append("\",");

        sb.append("\"error\":\"").append(error).append("\",");

        sb.append("\"history\":[");
        for (int i = 0; i < results.size(); ++i) {
            Result r = results.get(i);
            sb.append("{")
                    .append("\"hit_status\":").append(r.hit_status).append(",")
                    .append("\"x\":").append(r.x).append(",")
                    .append("\"y\":").append(r.y).append(",")
                    .append("\"r\":").append(r.r).append(",")
                    .append("\"res\":\"").append(escape(r.res)).append("\"")
                    .append("}");
            if (i != results.size() - 1) sb.append(",");
        }
        sb.append("]");

        sb.append("}");
        return sb.toString();
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\"", "\\\"");
    }
}
