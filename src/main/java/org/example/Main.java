package org.example;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        Subject mySubject = new Subject(new ArrayList<>());
        MyObserver myObserver = new MyObserver();
        mySubject.addObserver(myObserver);
        mySubject.setState("myState");
        mySubject.setState("state2");
        MyObserver myObserver2 = new MyObserver();
        mySubject.addObserver(myObserver2);
        mySubject.setState("state3");

    }
}