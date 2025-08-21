package org.example;

import org.example.interfaces.IObserver;

public class MyObserver implements IObserver {
    @Override
    public void update(String state) {
        System.out.println(state);
    }
}
