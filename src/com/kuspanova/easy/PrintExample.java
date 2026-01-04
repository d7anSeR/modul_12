package com.kuspanova.easy;

import java.io.*;
import java.time.LocalDateTime;

public class PrintExample {

    public static void main(String[] args) throws FileNotFoundException {
        PrintWriter printWriter = new PrintWriter("/Users/daniakuspanova/IdeaProjects/modul_12/src/com/kuspanova/easy/result.txt");
        printWriter.print(LocalDateTime.now());
        printWriter.close();
    }
}