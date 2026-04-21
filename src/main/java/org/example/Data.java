package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Data {
    private String name;
    private Group[] groups;

    public Data(String name, Group... groups) {
        if (name == null || groups == null) throw new IllegalArgumentException("Имя и группы не могут быть null");
        this.name = name;
        this.groups = groups.clone();
    }

    public String getName() { return name; }
    public Group[] getGroups() { return groups.clone(); }
    public int length() { return groups.length; }

    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int groupIndex = 0;
            private int dataIndex = 0;

            @Override
            public boolean hasNext() {
                while (groupIndex < groups.length) {
                    if (groups[groupIndex] != null && dataIndex < groups[groupIndex].length()) {
                        return true;
                    }
                    groupIndex++;
                    dataIndex = 0;
                }
                return false;
            }

            @Override
            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException("Нет больше элементов");
                return groups[groupIndex].getData()[dataIndex++];
            }
        };
    }
}