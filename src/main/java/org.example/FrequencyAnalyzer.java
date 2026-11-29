package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyAnalyzer {

    public static <K> Map<K, Long> analyze(K[] array) {
        return analyze(Arrays.stream(array).toList());
    }

    public static <K> Map<K, Long> analyze(List<K> array) {
       return array.stream().collect(Collectors.groupingBy(k -> k, Collectors.counting()));
    }

}
