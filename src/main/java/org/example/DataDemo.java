package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DataDemo {
    public static List<Integer> getAll(Data data) {
        if (data == null) throw new IllegalArgumentException("Data не может быть null");
        List<Integer> result = new ArrayList<>();
        Iterator<Integer> it = data.iterator();
        while (it.hasNext()) {
            result.add(it.next());
        }
        return result;
    }
}