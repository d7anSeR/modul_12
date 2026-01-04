package com.kuspanova.middle.third;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("/Users/daniakuspanova/" +
                "IdeaProjects/modul_12/src/com/kuspanova/middle/third/input.txt"))) {
            PrintWriter printWriter = new PrintWriter("/Users/daniakuspanova/" +
                    "IdeaProjects/modul_12/src/com/kuspanova/middle/third/output.txt");
            bufferedReader.lines().forEach(elem -> {
                elem = elem.replaceAll("[\\p{P}\\p{S}]", "");
                StringTokenizer stringTokenizer = new StringTokenizer(elem);
                List<String> listWords = new ArrayList<>();
                while (stringTokenizer.hasMoreElements()){
                    listWords.add(stringTokenizer.nextToken());
                }
                String result = String.join(" ", listWords.reversed());
                printWriter.println(result);
            });
            printWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
