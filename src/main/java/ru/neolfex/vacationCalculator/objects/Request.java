package ru.neolfex.vacationCalculator.objects;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Request {
    private double salary;
    private int vacationDays;

    private LocalDate vacationStart;
    private LocalDate vacationEnd;
}
