package org.example;

public class Main {
    public static void main(String[] args) {

        DataAggregator aggregator = new DataAggregator();
        var result = aggregator.aggregateProductInfo("Ноутбук");
        System.out.println(result);

        var result2 = aggregator.aggregateProductInfo("Ноутбук_2");
        System.out.println(result2);

        var result3 = aggregator.aggregateProductInfo("Ноутбук_3");
        System.out.println(result3);
    }
}