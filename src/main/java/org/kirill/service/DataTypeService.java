package org.kirill.service;

import org.kirill.model.DataType;

import java.util.regex.Pattern;

import static org.apache.commons.lang3.StringUtils.isBlank;

public class DataTypeService {

    private static final Pattern INTEGER_PATTERN = Pattern.compile("^[+-]?\\d+$");
    private static final Pattern FLOAT_PATTERN =
            Pattern.compile("^[+-]?\\d*\\.\\d+([eE][+-]?\\d+)?$|^[+-]?\\d+[eE][+-]?\\d+$");

    public static DataType defineDataType(String value) {
        DataType result;

        if (isBlank(value)) {
            result = null;
        } else {
            String input = value.trim();

            if (isInteger(input)) {
                result = DataType.INTEGER;
            } else if (isFloat(input)) {
                result = DataType.FLOAT;
            } else {
                result = DataType.STRING;
            }
        }

        return result;
    }

    private static boolean isInteger(String value) {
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

    private static boolean isFloat(String value) {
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
