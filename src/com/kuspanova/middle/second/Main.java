package com.kuspanova.middle.second;

import java.io.*;
import java.util.StringTokenizer;


public class Main {
    public static String numberToWord(int num) {
        String[] units = {"", "один", "два", "три", "четыре", "пять",
                "шесть", "семь", "восемь", "девять"};
        String[] teens = {"десять", "одиннадцать", "двенадцать", "тринадцать",
                "четырнадцать", "пятнадцать", "шестнадцать",
                "семнадцать", "восемнадцать", "девятнадцать"};
        String[] tens = {"", "", "двадцать", "тридцать", "сорок", "пятьдесят",
                "шестьдесят", "семьдесят", "восемьдесят", "девяносто"};

        if (num == 100) return "сто";
        if (num >= 10 && num < 20) return teens[num - 10];
        if (num < 10) return units[num];

        int ten = num / 10;
        int unit = num % 10;

        if (unit == 0) {
            return tens[ten];
        } else {
            return tens[ten] + " " + units[unit];
        }
    }

    public static void main(String[] args) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("/Users/daniakuspanova/" +
                "IdeaProjects/modul_12/src/com/kuspanova/middle/second/input.txt"))) {
            PrintWriter printWriter = new PrintWriter("/Users/daniakuspanova/" +
                    "IdeaProjects/modul_12/src/com/kuspanova/middle/second/output.txt");
            bufferedReader.lines().forEach(elem -> {
                StringTokenizer stringTokenizer = new StringTokenizer(elem);
                while(stringTokenizer.hasMoreElements()){
                    printWriter.print(numberToWord(Integer.parseInt(stringTokenizer.nextToken())) + "\n");
                }
            });
            printWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
