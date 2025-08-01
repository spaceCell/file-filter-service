package org.kirill.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kirill.model.DataType;

import static org.junit.jupiter.api.Assertions.*;

class DataTypeServiceTest {

    private DataTypeService dataTypeService;

    @BeforeEach
    void setUp() {
        dataTypeService = new DataTypeService();
    }

    @Test
    void defineTypeInteger_Ok() {
        assertEquals(DataType.INTEGER, dataTypeService.defineDataType("2025"));
        assertEquals(DataType.INTEGER, dataTypeService.defineDataType("-100"));
    }

    @Test
    void defineTypeFloat_Ok() {
        assertEquals(DataType.FLOAT, dataTypeService.defineDataType("3.1415"));
        assertEquals(DataType.FLOAT, dataTypeService.defineDataType("1.528535047E-25"));
    }

    @Test
    void defineTypeString_Ok() {
        assertEquals(DataType.STRING, dataTypeService.defineDataType("Пример"));
        assertEquals(DataType.STRING, dataTypeService.defineDataType("Lorem ipsum dolor sit amet"));
    }

    @Test
    void defineTypeEmpty_ReturnsNull() {
        assertNull(dataTypeService.defineDataType(""));
    }
}