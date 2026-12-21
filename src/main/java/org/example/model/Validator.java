package org.example.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Validator {
    private static final BigDecimal MIN_X = new BigDecimal("-5");
    private static final BigDecimal MAX_X = new BigDecimal("3");
    private static final BigDecimal MIN_Y = new BigDecimal("-5");
    private static final BigDecimal MAX_Y = new BigDecimal("3");
    private static final List<BigDecimal> ALLOWED_R = List.of(
            new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3"),
            new BigDecimal("4"), new BigDecimal("5"));

    private static final Pattern DECIMAL = Pattern.compile("-?\\d{1,10}(\\.\\d{1,30})?");

    public record Validated(BigDecimal x, BigDecimal y, BigDecimal r) { }

    public static class ValidationException extends Exception {
        public ValidationException(String message) {
            super(message);
        }
    }

    public static Validated validate(String xRaw, String yRaw, String[] rRaw) throws ValidationException {
        List<String> errors = new ArrayList<>();

        // X
        BigDecimal x = parse(xRaw);
        if (xRaw == null || xRaw.isBlank()) {
            errors.add("X: значение не передано");
        } else if (x == null) {
            errors.add("X: введите число");
        } else if (x.compareTo(MIN_X) <= 0 || x.compareTo(MAX_X) >= 0) {
            errors.add("X: число должно быть строго между -5 до 3");
            x = null;
        }

        // Y
        BigDecimal y = parse(yRaw);
        if (yRaw == null || yRaw.isBlank()) {
            errors.add("Y: значение не передано");
        } else if (y == null) {
            errors.add("Y: введите число");
        } else if (y.compareTo(MIN_Y) < 0 || y.compareTo(MAX_Y) > 0) {
            errors.add("Y: число должно быть от -5 и 3");
            y = null;
        }

        // R: ровно одно значение из списка
        BigDecimal r = null;
        if (rRaw == null || rRaw.length == 0 || rRaw[0].isBlank()) {
            errors.add("R: значение не передано");
        } else if (rRaw.length > 1) {
            errors.add("R: выберите только одно значение");
        } else {
            BigDecimal value = parse(rRaw[0]);
            if (value == null || ALLOWED_R.stream().noneMatch(a -> a.compareTo(value) == 0)) {
                errors.add("R: допустимые значения только 1, 2, 3, 4, 5");
            } else {
                r = value;
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(String.join("\n", errors));
        }
        return new Validated(x, y, r);
    }

    private static BigDecimal parse(String raw) {
        if (raw == null) return null;
        String normal = raw.trim().replace(",", ".");
        if (!DECIMAL.matcher(normal).matches()) return null;
        return new BigDecimal(normal).stripTrailingZeros(); // убрать лишние нули
    }
}