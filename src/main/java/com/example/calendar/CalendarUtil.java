package com.example.calendar;

import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;

public class CalendarUtil {
    /**
     * Returns a formatted month calendar string with Sunday-first layout.
     *
     * @param month 1-12
     * @param year four-digit year
     */
    public static String formatMonth(int month, int year) {
        YearMonth ym = YearMonth.of(year, month);
        StringBuilder sb = new StringBuilder();
        String monthName = ym.getMonth().getDisplayName(TextStyle.FULL, Locale.getDefault());
        sb.append(String.format("     %s %d%n", monthName, year));
        sb.append("Su Mo Tu We Th Fr Sa\n");

        int firstDay = ym.atDay(1).getDayOfWeek().getValue() % 7; // Sunday -> 0

        for (int i = 0; i < firstDay; i++) {
            sb.append("   ");
        }

        int days = ym.lengthOfMonth();
        for (int d = 1; d <= days; d++) {
            sb.append(String.format("%2d", d));
            if ((firstDay + d) % 7 == 0) sb.append("\n");
            else sb.append(" ");
        }

        if ((firstDay + days) % 7 != 0) sb.append("\n");
        return sb.toString();
    }

    /**
     * Returns a 6x7 matrix representing the month laid out by weeks (Sunday-first).
     * Cells with value 0 indicate empty days.
     *
     * @param month 1-12
     * @param year four-digit year
     * @return int[6][7] matrix
     */
    public static int[][] monthMatrix(int month, int year) {
        YearMonth ym = YearMonth.of(year, month);
        int[][] matrix = new int[6][7];
        int firstDay = ym.atDay(1).getDayOfWeek().getValue() % 7; // Sunday -> 0
        int days = ym.lengthOfMonth();

        int d = 1;
        // fill first week
        for (int col = firstDay; col < 7 && d <= days; col++) {
            matrix[0][col] = d++;
        }

        int row = 1;
        while (d <= days && row < 6) {
            for (int col = 0; col < 7 && d <= days; col++) {
                matrix[row][col] = d++;
            }
            row++;
        }

        return matrix;
    }
}
