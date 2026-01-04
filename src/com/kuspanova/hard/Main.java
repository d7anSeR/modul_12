package com.kuspanova.hard;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        PrintWriter printWriter =  new PrintWriter("/Users/daniakuspanova/" +
                "IdeaProjects/modul_12/src/com/kuspanova/hard/log.txt");
        Hero hero = new Hero("Васечкин", printWriter);
        hero.go("кино");
        hero.eat("мясо");
        hero.talk("Крис");
        hero.talk("Джоном");
        printWriter.close();
    }
}
