package org.example.api;

import com.fastcgi.FCGIInterface;
import org.example.helpers.Calculator;
import org.example.helpers.RequestParser;
import org.example.helpers.ResponseBuilder;
import org.example.helpers.Validator;
import org.example.models.History;
import org.example.models.RequestData;
import org.example.models.Result;

import java.io.*;
import java.util.Objects;

public class ApiServer {
    static History history = new History();
    public static void main(String[] args) {
        System.out.println("Hello Server v1.2.0");
        FCGIInterface fcgi = new FCGIInterface();

        while (fcgi.FCGIaccept() >= 0) {
            try {
                String body = readBody();
                String requestType = RequestParser.parseType(body);

                if(!requestType.equals("calculate")) {
                    tableRequestHandler(requestType);
                    continue;
                }

                RequestData data = RequestParser.parse(body);

                Validator.validate(data);

                boolean hit = Calculator.calculate(data.toPoint());
                String runTime = Calculator.getRunTime();
                String message = hit ? "Вы попали" : "Вы не попали";
                String status = "ok";

                history.add(new Result(runTime, hit, data.x(), data.y(), data.r(), message, status, ""));

                String okResponse = ResponseBuilder.toJson("ok", "", history.getAll());
                sendResponse(okResponse);
            } catch (Exception e) {
                String errorResponse = ResponseBuilder.toJson("error", e.getMessage(), history.getAll());
                sendResponse(errorResponse);
            }
        }
    }

    private static String readBody() throws IOException {
        int len = Integer.parseInt(System.getProperty("CONTENT_LENGTH", "0"));
        if (len <= 0)
            throw new IllegalArgumentException("Invalid CONTENT_LENGTH");
        char[] buf = new char[len];
        new BufferedReader(new InputStreamReader(System.in)).read(buf, 0, len);
        return new String(buf);
    }

    private static void sendResponse(String response) {
        System.out.println("Content-Type: application/json\n");
        System.out.print(response);
    }

    private static void tableRequestHandler(String type) {
        if(Objects.equals(type, "get_table")) {
            String res = ResponseBuilder.toJson("get_table", "", history.getAll());
            sendResponse(res);
        }
        else if(Objects.equals(type, "reset_table")) {
            history.clear();
            String res = ResponseBuilder.toJson("reset_table", "", history.getAll());
            sendResponse(res);
        }
    }
}
