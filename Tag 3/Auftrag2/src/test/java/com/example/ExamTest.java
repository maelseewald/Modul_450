package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExamTest {

    private static final float DELTA = 0.001f;

    @Test
    void maximalePunktzahlGibtNote6() {
        assertEquals(6.0f, Exam.note((byte) 60, (byte) 60), DELTA);
    }

    @Test
    void kleinsteIst1() {
        assertEquals(1.0f, Exam.note((byte) 0, (byte) 60), DELTA);
    }

    @Test
    void maxKannNichtKleinerAlsErreichtSein() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note((byte) 60, (byte) 50));
    }

    @Test
    void halbePunktzahlGibtNote3_5() {
        assertEquals(3.5f, Exam.note((byte) 30, (byte) 60), DELTA);
    }

    @Test
    void maxNullWirftException() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note((byte) 0, (byte) 0));
    }

}
