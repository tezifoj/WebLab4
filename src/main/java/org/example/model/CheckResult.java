package org.example.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Locale;

public class CheckResult implements Serializable {
    private final BigDecimal x;
    private final BigDecimal y;
    private final BigDecimal r;
    private final boolean hit;
    private final String time;
    private final long execNanos;

    public CheckResult(BigDecimal x, BigDecimal y, BigDecimal r, boolean hit, String time, long execNanos) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.time = time;
        this.execNanos = execNanos;
    }

    public String getX() { return x.toPlainString(); }
    public String getY() { return y.toPlainString(); }
    public String getR() { return r.toPlainString(); }
    public boolean isHit() { return hit; }
    public String getTime() { return time; }

    public String getExecMicros() {
        return String.format(Locale.ROOT, "%.1f", execNanos / 1000.0);
    }
}
