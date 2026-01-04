package com.kuspanova.middle.fourth;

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
                "IdeaProjects/modul_12/src/com/kuspanova/middle/fourth/input.txt"))) {
            PrintWriter printWriter = new PrintWriter("/Users/daniakuspanova/" +
                    "IdeaProjects/modul_12/src/com/kuspanova/middle/fourth/output.txt");
            bufferedReader.lines().forEach(elem -> {
                StringTokenizer stringTokenizer = new StringTokenizer(elem);
                List<String> listWords = new ArrayList<>();
                while (stringTokenizer.hasMoreElements()){
                    String elemString = stringTokenizer.nextToken();
                    boolean notNumber = !elemString.matches("-?\\d+(\\.\\d+)?");
                    if(notNumber){
                        listWords.add(elemString);
                    }
                }
                String result = String.join(" ", listWords);
                printWriter.println(result);
            });
            printWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
