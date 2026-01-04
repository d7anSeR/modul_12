package com.kuspanova.middle.first;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("/Users/daniakuspanova/IdeaProjects/modul_12/src/com/kuspanova/middle/first/input.txt"))) {
            List<String> words = new ArrayList<>();

            bufferedReader.lines().forEach(str -> {
                StringTokenizer stringTokenizer = new StringTokenizer(str);
                while (stringTokenizer.hasMoreTokens()) {
                    words.add(stringTokenizer.nextToken());
                }
            });

            Map<String, Long> wordFrequency = words.stream()
                    .collect(Collectors.groupingBy(
                            word -> word,
                            Collectors.counting()
                    ));

            System.out.println("\nЧастота слов:");
            wordFrequency.forEach((word, count) ->
                    System.out.println(word + ": " + count));

        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
