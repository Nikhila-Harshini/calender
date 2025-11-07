package com.example.calendar;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalendarController {

    @GetMapping({"/", "/month"})
    public String monthView(@RequestParam(required = false) Integer month,
                            @RequestParam(required = false) Integer year,
                            Model model) {
        if (month == null || year == null) {
            LocalDate now = LocalDate.now();
            month = now.getMonthValue();
            year = now.getYear();
        }

        int[][] matrix = CalendarUtil.monthMatrix(month, year);
        String monthName = java.time.YearMonth.of(year, month)
                .getMonth().getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.getDefault());

        model.addAttribute("matrix", matrix);
        model.addAttribute("monthName", monthName);
        model.addAttribute("month", month);
        model.addAttribute("year", year);
        return "calendar";
    }
}
