package org.kirill.service;

import lombok.extern.slf4j.Slf4j;
import org.kirill.model.DataType;
import org.kirill.model.FilterResult;

import java.util.List;

import static java.util.Collections.max;
import static java.util.Collections.min;
import static org.apache.commons.collections4.CollectionUtils.isEmpty;

@Slf4j
public class StatisticsService {

    public void printStatistics(FilterResult result, boolean shortStats, boolean fullStats) {
        if (!shortStats && !fullStats) {
            return;
        }

        for (DataType type : DataType.values()) {
            List<String> lines = result.getDataByType(type);
            if (isEmpty(lines)) {
                continue;
            }

            log.info("\n[{}]", type);
            log.info("Количество: {}", lines.size());

            if (fullStats) {
                switch (type) {
                    case INTEGER, FLOAT -> {
                        List<Double> nums = lines.stream()
                                .map(Double::parseDouble)
                                .toList();
                        double sum = nums.stream().mapToDouble(Double::doubleValue).sum();
                        double avg = sum / nums.size();
                        log.info(String.format("Минимальное значение: %.4f, "
                                        + "Максимальное значение: %.4f, Сумма: %.4f, Среднее: %.4f",
                                min(nums), max(nums), sum, avg));
                    }
                    case STRING -> {
                        int minLen = lines.stream().mapToInt(String::length).min().orElse(0);
                        int maxLen = lines.stream().mapToInt(String::length).max().orElse(0);
                        log.info(String.format("Короткая строка: %d символов, Длинная строка: %d символов", minLen, maxLen));
                    }
                    default -> {
                        log.warn("Неизвестный тип данных: {}", type);
                    }
                }
            }
        }
    }
}
