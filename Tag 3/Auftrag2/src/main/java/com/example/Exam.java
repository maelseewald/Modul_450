package com.example;

public class Exam {

    public static float note(float erzielte_punktzahl, float mogliche_punktzahl) {
        if (mogliche_punktzahl < erzielte_punktzahl || mogliche_punktzahl == 0) {
            throw new IllegalArgumentException();
        }

        return (erzielte_punktzahl * 5) / mogliche_punktzahl + 1;
    }
}
