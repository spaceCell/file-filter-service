package org.kirill.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kirill.model.DataType;
import org.kirill.model.FilterResult;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class FileReaderService {

    private DataTypeService dataTypeService = new DataTypeService();

    public FilterResult filterFileByContentType(List<File> files) throws IOException {

        List<String> lineFromAllFiles = readLineFromMultipleFile(files);
        Map<DataType, List<String>> lineByType = new EnumMap<>(DataType.class);

        for (String line : lineFromAllFiles) {
            DataType type = dataTypeService.defineDataType(line);
            if (type != null) {
                lineByType.computeIfAbsent(type, k -> new ArrayList<>()).add(line);
            }
        }

        return new FilterResult(lineByType);
    }

    private List<String> readLineFromMultipleFile(List<File> files) throws IOException {
        List<BufferedReader> readers = new ArrayList<>();
        List<String> splitLine = new ArrayList<>();

        try {
            for (File file : files) {
                readers.add(new BufferedReader(new FileReader(file)));
            }

            boolean anyFileHasMoreLine = true;
            while (anyFileHasMoreLine) {
                anyFileHasMoreLine = false;

                for (BufferedReader reader : readers) {
                    String line = reader.readLine();
                    if (line != null) {
                        splitLine.add(line);
                        anyFileHasMoreLine = true;
                    }
                }
            }
        } finally {
            for (BufferedReader reader : readers) {
                closeReaderSafely(reader);
            }
        }

        return splitLine;
    }

    private void closeReaderSafely(BufferedReader reader) {
        try {
            reader.close();
        } catch (IOException e) {
            log.warn("Ошибка при закрытии файла: {}", e.getMessage());
        }
    }

}
