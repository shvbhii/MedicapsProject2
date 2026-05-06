package com.testing.utils;

import org.json.JSONObject;
import java.io.InputStream;
import java.util.Scanner;

public class JsonUtils {

    public static JSONObject readJson(String fileName) {

        InputStream is = JsonUtils.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (is == null) {
            throw new RuntimeException("File not found: " + fileName);
        }

        Scanner scanner = new Scanner(is).useDelimiter("\\A");
        String content = scanner.hasNext() ? scanner.next() : "";

        return new JSONObject(content);
    }
}