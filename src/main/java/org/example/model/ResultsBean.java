package org.example.model;

import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class ResultsBean {
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    private static final ZoneId ZONE = ZoneId.of("Europe/Moscow");

    private final List<CheckResult> results = new ArrayList<>();
    private String lastClear;

    public synchronized void add(CheckResult result) {
        results.add(0, result);
    }

    public synchronized List<CheckResult> getResults() {
        return new ArrayList<>(results);
    }

    public synchronized void clear() {
        results.clear();
        lastClear = now();
    }

    public synchronized int getTotal() {
        return results.size();
    }

    public synchronized int getHits() {
        int hits = 0;
        for (CheckResult r : results) {
            if (r.isHit()) hits++;
        }
        return hits;
    }

    public synchronized int getMisses() {
        return getTotal() - getHits();
    }

    public synchronized String getLastClear() {
        return lastClear;
    }

    public static String now() {
        return ZonedDateTime.now(ZONE).format(TIME_FORMAT);
    }
}