package org.example.model;

import java.math.BigDecimal;

public class AreaChecker {
    private static final BigDecimal TWO = BigDecimal.valueOf(2);
    private static final BigDecimal FOUR = BigDecimal.valueOf(4);

    private AreaChecker() {}

    public static boolean isHit(BigDecimal x, BigDecimal y, BigDecimal r) {
        int xs = x.signum();
        int ys = y.signum();

        // I четверть: треугольник x + y <= R
        if (xs >= 0 && ys >= 0) {
            return x.add(y).compareTo(r) <= 0;
        }
        // IV четверть: прямоугольник 0 <= x <= R/2, -R <= y <= 0
        if (xs >= 0 && ys <= 0) {
            return x.multiply(TWO).compareTo(r) <= 0 && y.compareTo(r.negate()) >= 0;
        }
        // III четверть: четверть круга радиуса R/2
        if (xs <= 0 && ys <= 0) {
            return x.multiply(x).add(y.multiply(y)).multiply(FOUR).compareTo(r.multiply(r)) <= 0;
        }
        // II четверть -- области нет
        return false;
    }
}
