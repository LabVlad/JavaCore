package org.example.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.example.FrequencyAnalyzer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BaseTest {


    @Test
    void emptyStringTest() {

        var array = new String[0];
        var list = new ArrayList<String>();

        Assertions.assertTrue(FrequencyAnalyzer.analyze(array).isEmpty());
        Assertions.assertTrue(FrequencyAnalyzer.analyze(list).isEmpty());
    }


    @Test
    void singleOccurrenceIntegerTest() {

        var array = new Integer[]{1, 2, 3, 4};
        var list = List.of(1, 2, 3, 4);
        var result = Map.of(1, 1L, 2, 1L, 3, 1L, 4, 1L);


        Assertions.assertEquals(result, FrequencyAnalyzer.analyze(array));
        Assertions.assertEquals(result, FrequencyAnalyzer.analyze(list));
    }


    @Test
    void baseStringTest() {

        var array = new String[]{"a", "b", "a", "c", "b", "a"};
        var list = List.of("a", "b", "a", "c", "b", "a");
        var result = Map.of("a", 3L, "b", 2L, "c", 1L);

        Assertions.assertEquals(result, FrequencyAnalyzer.analyze(array));
        Assertions.assertEquals(result, FrequencyAnalyzer.analyze(list));
    }


}
