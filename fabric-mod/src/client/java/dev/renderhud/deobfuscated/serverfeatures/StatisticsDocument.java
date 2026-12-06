package dev.renderhud.deobfuscated.serverfeatures;

import dev.lunarmodules.modules.pvpinfo.PvpStatistics;

import java.time.LocalDate;
import java.util.*;

/** Reject malformed persisted shapes before the accepted incremental decoder can mutate live state. */
final class StatisticsDocument {
    private StatisticsDocument() {}
    static void validate(Map<String, ?> document) {
        Object daily = document.get("daily_stats");
        if (document.isEmpty()) return;
        if (!(daily instanceof List<?> records)) throw new IllegalArgumentException("daily_stats must be an array");
        Set<LocalDate> dates = new HashSet<>();
        for (Object record : records) {
            if (!(record instanceof Map<?, ?> row)) throw new IllegalArgumentException("Daily statistics row must be an object");
            LocalDate date = LocalDate.parse(Objects.toString(row.get("date")));
            if (!dates.add(date)) throw new IllegalArgumentException("Duplicate statistics date " + date);
            for (var metric : PvpStatistics.Metric.values()) if (row.containsKey(metric.key)) {
                if (!(row.get(metric.key) instanceof Map<?, ?> fields)) throw new IllegalArgumentException("Invalid metric " + metric.key);
                List<String> keys = switch (metric.kind) {
                    case ACCURACY -> List.of("successes", "failures");
                    case COUNT -> List.of("count"); case RECORD -> List.of("record"); case AMOUNT -> List.of("value");
                };
                for (String key : keys) if (fields.containsKey(key)
                        && (!(fields.get(key) instanceof Number number) || !Double.isFinite(number.doubleValue())))
                    throw new IllegalArgumentException("Invalid metric number " + metric.key + "." + key);
            }
        }
    }
}
