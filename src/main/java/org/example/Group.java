package org.example;

import java.util.*;

public class Group {
    private int id;
    private int[] data;

    public Group(int id, int... data) {
        this.id = id;
        this.data = data.clone(); // защитная копия
    }

    public int getId() { return id; }
    public int[] getData() { return data.clone(); }
    public int length() { return data.length; }
    public void setId(int id) { this.id = id; }
    public void setData(int[] data) { this.data = data.clone(); }
}