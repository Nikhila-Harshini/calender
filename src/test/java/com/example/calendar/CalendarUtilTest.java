package com.example.calendar;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class CalendarUtilTest {

    @Test
    void formatMonth_containsMonthNameAndDays() {
        String s = CalendarUtil.formatMonth(9, 2025);
        assertTrue(s.contains("September") || s.toLowerCase().contains("sep"), "Should contain month name");
        assertTrue(s.contains("Su Mo Tu We Th Fr Sa"), "Should contain header");
        assertTrue(s.length() > 10, "Output should not be empty");
    }
}
