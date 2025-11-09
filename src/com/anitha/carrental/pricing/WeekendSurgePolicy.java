// com/anitha/carrental/pricing/WeekendSurgePolicy.java
package com.anitha.carrental.pricing;

import com.anitha.carrental.core.Vehicle;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class WeekendSurgePolicy implements PricePolicy {
    private final PricePolicy base;

    public WeekendSurgePolicy(PricePolicy base) {
        this.base = base;
    }

    @Override
    public double compute(Vehicle v, int days) {
        double price = base.compute(v, days);
        LocalDate now = LocalDate.now();
        boolean overlapsWeekend = false;
        for (int i = 0; i < days; i++) {
            DayOfWeek d = now.plusDays(i).getDayOfWeek();
            if (d == DayOfWeek.SATURDAY || d == DayOfWeek.SUNDAY) { overlapsWeekend = true; break; }
        }
        return overlapsWeekend ? price * 1.1 : price; // +10% if any weekend day hits
    }
}
