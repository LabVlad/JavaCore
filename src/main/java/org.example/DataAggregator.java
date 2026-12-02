package org.example;

import java.util.concurrent.CompletableFuture;

public class DataAggregator {


    public ProductInfo aggregateProductInfo(String productName) {
        var dataService = new DataService();

        var price = CompletableFuture
                .supplyAsync(dataService::fetchPrice)
                .exceptionally(throwable -> 0.0);
        var rating = CompletableFuture
                .supplyAsync(dataService::fetchRating)
                .exceptionally(throwable -> 0.0);
        var description = CompletableFuture
                .supplyAsync(dataService::fetchDescription)
                .exceptionally(throwable -> "Нет данных");

        CompletableFuture
                .allOf(price, rating, description)
                .join();


        return new ProductInfo(productName, price.resultNow(), description.resultNow(), rating.resultNow());
    }
}
