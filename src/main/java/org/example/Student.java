package org.example;

// ==================== Student.java ====================
public class Student extends Human {
    private String faculty;

    public Student(String lastName, String firstName, String patronymic, int age, String faculty) {
        super(lastName, firstName, patronymic, age);
        if (faculty == null) throw new IllegalArgumentException("Факультет не может быть null");
        this.faculty = faculty;
    }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    @Override
    public String toString() {
        return super.toString() + ", факультет: " + faculty;
    }
}