package com.lab.keeper.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class NoGenerator {

    private static final AtomicInteger counter = new AtomicInteger(0);

    public static String generateInNo() {
        return "IN" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                + String.format("%04d", counter.incrementAndGet() % 10000);
    }

    public static String generateOutNo() {
        return "OUT" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                + String.format("%04d", counter.incrementAndGet() % 10000);
    }
}
