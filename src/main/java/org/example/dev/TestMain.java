//package org.example.dev;
//
//import org.example.helpers.Calculator;
//import org.example.helpers.RequestParser;
//import org.example.helpers.ResponseBuilder;
//import org.example.helpers.Validator;
//import org.example.models.History;
//import org.example.models.RequestData;
//import org.example.models.Result;
//
//public class TestMain {
//    static History history = new History();
//    public static void main(String[] args) {
//        try {
//            String body = "{\"x\":\"0.00000000000001\",\"y\":\"0.00000000001\",\"r\":\"1\"}";
//
//            RequestData data = RequestParser.parse(body);
//            System.out.println(data);
//            Validator.validate(data);
//
//            boolean hit = Calculator.calculate(data.toPoint());
//            String runTime = Calculator.getRunTime();
//            String message = hit ? "Вы попали" : "Вы не попали";
//            System.out.println(message);
//
//            String status = "ok";
//
//            Result result = new Result(runTime, hit, data.x(), data.y(), data.r(), message, status, "");
//            System.out.println(ResponseBuilder.toJson("ok", "", java.util.List.of(result)));
////            history.add(result);
////
////            System.out.println(ResponseBuilder.toJson(history.getAll()));
//
//        } catch (Exception e) {
////            Result result = new Result("error", e.getMessage());
////            System.out.println(ResponseBuilder.toJson(java.util.List.of(result)));
//        }
//    }
//}
