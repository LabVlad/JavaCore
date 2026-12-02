package org.example;

import java.util.Random;

public class DataService {

    private final Random random = new Random();

    private void fetchData() {
        try {
            var a = (random.nextInt(3) + 1);
            Thread.sleep(a * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        int exceptionFlag = random.nextInt(5);
        if (exceptionFlag == 1) {
            throw new RuntimeException("Ошибка получения данных");
        }
    }


    public double fetchPrice() {
        fetchData();
        return Math.floor(random.nextDouble() * 5000 * 100) / 100;
    }


    public double fetchRating() {
        fetchData();
        return Math.floor(random.nextDouble() * 4 * 10) / 10 + 1;
    }

    public String fetchDescription() {
        fetchData();
        var d = random.nextInt(3);
        return switch (d) {
            case 0 -> "Сломан";
            case 1 -> "БУ";
            case 2 -> "Новый";
            default -> "Потом дополню...";
        };
    }

}
