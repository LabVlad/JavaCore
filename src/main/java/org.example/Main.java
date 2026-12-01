package org.example;


import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {



        var denSheet = new WorkSheet("Денис", List.of(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY, DayOfWeek.SUNDAY));
        var benSheet = new WorkSheet("Бен", List.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY));
        var lisSheet = new WorkSheet("Лиза", List.of(DayOfWeek.THURSDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY));
        var sheets = List.of(denSheet, benSheet, lisSheet);

        // TODO: Необходимо вывести на экран дни в которые работало более 1 человека
        // sheets.stream()
        // .forEach(System.out::println);


        sheets.stream()
                .map(WorkSheet::getWorkDays)
                .flatMap(Collection::stream)
                .collect(Collectors.groupingBy(dayOfWeek -> dayOfWeek, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(dayOfWeekLongEntry -> dayOfWeekLongEntry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

        System.out.println();

        sheets.stream().map(workSheet -> {
           return workSheet.getWorkDays()
                   .stream()
                   .map(dayOfWeek -> Map.entry(workSheet.getName(), dayOfWeek))
                   .collect(Collectors.toList());
        }).flatMap(Collection::stream)
                .distinct()
                .collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(dayOfWeekLongEntry -> dayOfWeekLongEntry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
//THURSDAY WEDNESDAY
    }
}