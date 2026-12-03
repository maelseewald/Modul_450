package com.example;

public class Exam {

    public static float note(byte erzielte_punktzahl, byte mogliche_punktzahl) {
        if (mogliche_punktzahl < erzielte_punktzahl || mogliche_punktzahl == 0) {
            throw new IllegalArgumentException();
        }

        return (float) (erzielte_punktzahl * 5) / mogliche_punktzahl + 1;
    }
}
