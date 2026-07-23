package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void testZipIntegerListsOfEqualLength() {
        List<Integer> firstList = List.of(1, 3, 5, 7);
        List<Integer> secondList = List.of(2, 4, 6, 8);

        List<Integer> result = App.zip(firstList, secondList);

        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8), result);
    }

    @Test
    void testZipStringListsWhenFirstListIsLonger() {
        List<String> firstList = List.of("A", "E", "I", "O", "U");
        List<String> secondList = List.of("W", "X", "Y");

        List<String> result = App.zip(firstList, secondList);

        assertEquals(
                List.of("A", "W", "E", "X", "I", "Y", "O", "U"),
                result
        );
    }

    @Test
    void testZipDoubleListsWhenSecondListIsLonger() {
        List<Double> firstList = List.of(1.5, 2.6);
        List<Double> secondList = List.of(0.5, 7.8, 12.6, 13.4);

        List<Double> result = App.zip(firstList, secondList);

        assertEquals(
                List.of(1.5, 0.5, 2.6, 7.8, 12.6, 13.4),
                result
        );
    }

    @Test
    void testZipWhenFirstListIsEmpty() {
        List<String> firstList = List.of();
        List<String> secondList = List.of("Red", "Blue");

        List<String> result = App.zip(firstList, secondList);

        assertEquals(List.of("Red", "Blue"), result);
    }

    @Test
    void testZipWhenBothListsAreEmpty() {
        List<Integer> firstList = List.of();
        List<Integer> secondList = List.of();

        List<Integer> result = App.zip(firstList, secondList);

        assertEquals(List.of(), result);
    }
}