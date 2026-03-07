package org.example.Service;

import java.util.ArrayList;

public class Registration<T> {

    protected ArrayList<T> list = new ArrayList<>();

    public void add(T obj) {
        list.add(obj);
    }

    public void displayAll() {
        for (T obj : list) {
            System.out.println(obj);
        }
    }
}
