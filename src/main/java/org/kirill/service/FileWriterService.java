package org.kirill.service;

import lombok.extern.slf4j.Slf4j;
import org.kirill.model.DataType;
import org.kirill.model.FilterResult;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import static org.apache.commons.collections4.CollectionUtils.isEmpty;
import static org.apache.commons.lang3.StringUtils.defaultString;
import static org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace;
import static org.kirill.model.DataType.values;

@Slf4j
public class FileWriterService {

    private static final String INTEGER_FILE_NAME = "integers.txt";
    private static final String FLOAT_FILE_NAME = "floats.txt";
    private static final String STRING_FILE_NAME = "strings.txt";

    public void writeResult(FilterResult result, File outputDir, String prefix, boolean append) {
        for (DataType type : values()) {
            List<String> lines = result.getDataByType(type);
            if (isEmpty(lines)) {
                continue;
            }

            String fileName = defaultString(prefix) + getFileNameForType(type);

            File outFile = new File(outputDir, fileName);
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outFile, append))) {
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            } catch (IOException e) {
                log.error("Ошибка записи в {}: {}", outFile.getName(), getStackTrace(e));
            }
        }
    }

    private String getFileNameForType(DataType type) {
        return switch (type) {
            case INTEGER -> INTEGER_FILE_NAME;
            case FLOAT -> FLOAT_FILE_NAME;
            case STRING -> STRING_FILE_NAME;
        };
    }

}
