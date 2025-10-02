package org.example.helpers;

import org.example.models.Result;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ResponseBuilder {

    public static String toJson(String status, String error, List<Result> results) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        sb.append("\"status\":\"").append(status).append("\",");

        sb.append("\"curTime\":\"")
                .append(ZonedDateTime.now(ZoneId.of("Europe/Moscow"))
                        .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .append("\",");

        sb.append("\"error\":\"").append(error)
                .append(results.get(0).x.toPlainString())
                .append(results.get(0).y.toPlainString()).append("\",");

        sb.append("\"history\":[");
        for (int i = 0; i < results.size(); ++i) {
            Result r = results.get(i);
            sb.append("{")
                    .append("\"run_time\":\"").append(escape(r.run_time)).append("\",")
                    .append("\"hit_status\":").append(r.hit_status).append(",")
                    .append("\"x\":\"").append(r.x.toPlainString()).append("\",")
                    .append("\"y\":\"").append(r.y.toPlainString()).append("\",")
                    .append("\"r\":\"").append(r.r.toPlainString()).append("\",")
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
