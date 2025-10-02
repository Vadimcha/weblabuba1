package org.example.helpers;

import org.example.models.RequestData;

import java.math.BigDecimal;

public class RequestParser {
    public static String parseType(String json) {
        String type = extractString(json, "type");
        return type;
    }

    public static RequestData parse(String json) {
        BigDecimal x = extractNumber(json, "x");
        BigDecimal y = extractNumber(json, "y");
        BigDecimal r = extractNumber(json, "r");
        return new RequestData(x, y, r);
    }

    private static BigDecimal extractNumber(String json, String key) {
        int i = json.indexOf("\"" + key + "\":");
        if (i == -1) throw new IllegalArgumentException("Missing key: " + key);
        i += key.length() + 3;

        // Пропускаем пробелы
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) i++;

        // Проверяем, есть ли кавычки
        boolean quoted = i < json.length() && json.charAt(i) == '"';
        if (quoted) i++;

        int j = i;
        while (j < json.length() &&
                (Character.isDigit(json.charAt(j)) || json.charAt(j) == '-' ||
                        json.charAt(j) == '.' || json.charAt(j) == 'e' || json.charAt(j) == 'E' || json.charAt(j) == '+')) {
            j++;
        }

        String numStr = json.substring(i, j);

        // Пропускаем закрывающую кавычку
        if (quoted && j < json.length() && json.charAt(j) == '"') j++;

        return new BigDecimal(numStr);
    }


    private static String extractString(String json, String key) {
        int i = json.indexOf("\"" + key + "\":");
        if (i == -1) throw new IllegalArgumentException("Missing key: " + key);
        i += key.length() + 3;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++;
        }
        if (json.charAt(i) != '"') {
            throw new IllegalArgumentException("Value for key " + key + " is not a string");
        }
        i++;
        int j = i;
        while (j < json.length() && json.charAt(j) != '"') {
            if (json.charAt(j) == '\\' && j + 1 < json.length()) {
                j += 2;
            } else {
                j++;
            }
        }
        if (j >= json.length()) {
            throw new IllegalArgumentException("Unterminated string for key: " + key);
        }
        String raw = json.substring(i, j);
        return raw.replace("\\\"", "\"").replace("\\\\", "\\");
    }

}
