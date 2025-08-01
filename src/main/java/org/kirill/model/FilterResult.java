package org.kirill.model;

import lombok.Getter;

import java.util.List;
import java.util.Map;

public class FilterResult {

    @Getter
    private final Map<DataType, List<String>> dataByType;

    public FilterResult(Map<DataType, List<String>> dataByType) {
        this.dataByType = dataByType;
    }

    public List<String> getDataByType(DataType type) {
        return dataByType.get(type);
    }
}
