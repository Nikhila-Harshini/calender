package com.example.calendar;

import java.time.LocalDate;

public class CalendarApp {
    public static void main(String[] args) {
        int month, year;
        if (args.length == 0) {
            LocalDate now = LocalDate.now();
            month = now.getMonthValue();
            year = now.getYear();
        } else if (args.length >= 2) {
            try {
                month = Integer.parseInt(args[0]);
                year = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("Usage: java -jar calendar.jar [month] [year]");
                return;
            }
        } else {
            System.err.println("Usage: java -jar calendar.jar [month] [year]");
            return;
        }

        System.out.println(CalendarUtil.formatMonth(month, year));
    }
}
