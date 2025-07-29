package org.kirill.service;

import org.kirill.model.DataType;

import java.util.regex.Pattern;

import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.kirill.model.DataType.*;

public class DataTypeService {

    private static final Pattern INTEGER_PATTERN = Pattern.compile("^[+-]?\\d+$");
    private static final Pattern FLOAT_PATTERN =
            Pattern.compile("^[+-]?\\d*\\.\\d+([eE][+-]?\\d+)?$|^[+-]?\\d+[eE][+-]?\\d+$");

    public DataType defineType(String value) {
        if (isBlank(value)) {
            return null;
        }

        String input = value.trim();

        if (isInteger(input)) {
            return INTEGER;
        }

        if (isFloat(input)) {
            return FLOAT;
        }

        return STRING;
    }

    private boolean isInteger(String value) {
        if (!INTEGER_PATTERN.matcher(value).matches()) {
            return false;
        }

        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException e) {
            return true;
        }
    }

    private boolean isFloat(String value) {
        if (!FLOAT_PATTERN.matcher(value).matches()) {
            return false;
        }

        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
