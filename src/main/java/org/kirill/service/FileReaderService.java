package org.kirill.service;

import lombok.extern.slf4j.Slf4j;
import org.kirill.model.DataType;
import org.kirill.model.FilterResult;

import java.io.*;
import java.util.*;

import static org.apache.commons.lang3.StringUtils.isNotBlank;

@Slf4j
public class FileReaderService {

    private final DataTypeService dataTypeService = new DataTypeService();

    public FilterResult readAndFilterFiles(List<File> files) {
        Map<DataType, List<String>> resultMap = new EnumMap<>(DataType.class);

        for (DataType type : DataType.values()) {
            resultMap.put(type, new ArrayList<>());
        }

        for (File file : files) {
            log.info("Обработка: {}", file.getName());

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (isNotBlank(line)) {
                        DataType type = dataTypeService.defineType(line);
                        if (type != null) {
                            resultMap.get(type).add(line);
                        }
                    }
                }
            } catch (IOException e) {
                log.error("Ошибка чтения файла {}: {}", file.getName(), e.getMessage(), e);
            }
        }

        return new FilterResult(resultMap);
    }
}
