package com.kuspanova.hard;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class Hero {
    String name;
    PrintWriter printWriter;

    public Hero(String name, PrintWriter printWriter) throws FileNotFoundException {
        this.name = name;
        this.printWriter = printWriter;
    }

    void actionHero(String action){
        LocalDateTime localDateTime = LocalDateTime.now();
        printWriter.println(localDateTime + " - " + action);
    }

    void go(String to) {
        actionHero(name + " ходил(а) в " + to);
    }
    void eat(String meal) {
        actionHero(name + " ел(а) " + meal);
    }
    void talk(String smbd) {
        actionHero(name + " разговаривал(а) с " + smbd);
    }
}
