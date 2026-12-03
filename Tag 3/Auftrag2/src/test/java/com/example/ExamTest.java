package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExamTest {

    private static final float DELTA = 0.001f;

    @Test
    void maximalePunktzahlGibtNote6() {
        assertEquals(6.0f, Exam.note(60, 60), DELTA);
    }

    @Test
    void kleinsteIst1() {
        assertEquals(1.0f, Exam.note(0, 60), DELTA);
    }

    @Test
    void maxKannNichtKleinerAlsErreichtSein() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(60, 50));
    }

    @Test
    void halbePunktzahlGibtNote3_5() {
        assertEquals(3.5f, Exam.note(30, 60), DELTA);
    }

    @Test
    void maxNullWirftException() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(0, 0));
    }

}
