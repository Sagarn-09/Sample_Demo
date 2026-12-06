package com.psipl.controller;
import java.time.LocalDate;
import java.time.Month;

public class FinancialYear {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        
        System.out.println(today);
        int year = today.getYear();

        int startYear = (today.getMonth().getValue() < Month.APRIL.getValue())
                ? year - 1
                : year;
        int endYear = startYear + 1;

        System.out.println("Financial Year: FY " + startYear + "-" + endYear);
        System.out.printf("Short format: FY %d-%02d%n", startYear, endYear % 100);
    }
}