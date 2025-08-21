package org.example;

import org.example.interfaces.IObserver;

import java.util.ArrayList;

public class Subject {
    private String state;
    private final ArrayList<IObserver> observers;

    public Subject(ArrayList<IObserver> observers) {
        this.observers = observers;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
        notifyAllObserves();
    }

    public void addObserver(IObserver observer){
        observers.add(observer);
    }
    public void removeObserver(IObserver observer){
        observers.remove(observer);
    }
    public void notifyAllObserves(){
        for(IObserver observer : observers){
            observer.update(state);
        }
    }
}
