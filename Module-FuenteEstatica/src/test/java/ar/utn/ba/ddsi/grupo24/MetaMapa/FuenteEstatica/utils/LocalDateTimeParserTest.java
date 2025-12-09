package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class LocalDateTimeParserTest {

    @Test
    void testISOAndSpaceDateTimes() {
        String[] inputs = {
                "2025-05-06",
                "2025-05-06 15:30:45",
                "2025-05-06T15:30:45",
                "2025-05-06T15:30:45.123",
                "2025-05-06 15:30:45+02:00",
                "2025-05-06 15:30:45-05:00",
                "2024-02-29",
                "2025-12-31 00:00:00",
                "2025-12-31T00:00:00.001"
        };

        LocalDateTime[] expected = {
                LocalDateTime.of(2025, 5, 6, 0, 0),
                LocalDateTime.of(2025, 5, 6, 15, 30, 45),
                LocalDateTime.of(2025, 5, 6, 15, 30, 45),
                LocalDateTime.of(2025, 5, 6, 15, 30, 45, 123_000_000),
                LocalDateTime.of(2025, 5, 6, 10, 30, 45), // +2 → Argentina UTC-3
                LocalDateTime.of(2025, 5, 6, 17, 30, 45), // -5 → Argentina UTC-3
                LocalDateTime.of(2024, 2, 29, 0, 0),
                LocalDateTime.of(2025, 12, 31, 0, 0, 0),
                LocalDateTime.of(2025, 12, 31, 0, 0, 0, 1_000_000)
        };

        for (int i = 0; i < inputs.length; i++) {
            LocalDateTime ldt = LocalDateTimeParser.parseToArgentina(inputs[i]);
            assertEquals(expected[i], ldt, "Failed parsing: " + inputs[i]);
        }
    }

    @Test
    void testEuropeanDates() {
        String[] inputs = {
                "17/11/2016",
                "21/11/2018",
                "15/10/2022",
                "14/09/2015",
                "17/10/2008"
        };

        LocalDateTime[] expected = {
                LocalDateTime.of(2016, 11, 17, 0, 0),
                LocalDateTime.of(2018, 11, 21, 0, 0),
                LocalDateTime.of(2022, 10, 15, 0, 0),
                LocalDateTime.of(2015, 9, 14, 0, 0),
                LocalDateTime.of(2008, 10, 17, 0, 0)
        };

        for (int i = 0; i < inputs.length; i++) {
            LocalDateTime ldt = LocalDateTimeParser.parseToArgentina(inputs[i]);
            assertEquals(expected[i], ldt, "Failed parsing: " + inputs[i]);
        }
    }

    @Test
    void testExcelSerialNumbers() {
        String[] inputs = {
                "41589",
                "43804",
                "44776",
                "37840",
                "43682",
                "41465"
        };

        LocalDateTime[] expected = {
                LocalDateTime.of(2013, 11, 11, 0, 0),
                LocalDateTime.of(2019, 12, 5, 0, 0),
                LocalDateTime.of(2022, 8, 3, 0, 0),
                LocalDateTime.of(2003, 8, 7, 0, 0),
                LocalDateTime.of(2019, 8, 5, 0, 0),
                LocalDateTime.of(2013, 7, 10, 0, 0)
        };

        for (int i = 0; i < inputs.length; i++) {
            LocalDateTime ldt = LocalDateTimeParser.parseToArgentina(inputs[i]);
            assertEquals(expected[i], ldt, "Failed parsing: " + inputs[i]);
        }
    }

    @Test
    void testInvalidInput() {
        assertThrows(Exception.class, () -> LocalDateTimeParser.parseToArgentina("not-a-date"));
        assertThrows(Exception.class, () -> LocalDateTimeParser.parseToArgentina("9999999999"));
    }
}