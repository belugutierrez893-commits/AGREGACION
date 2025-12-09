package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.utils;

import lombok.experimental.UtilityClass;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAccessor;
import java.util.List;

@UtilityClass
public class LocalDateTimeParser {

    private static final List<DateTimeFormatter> FORMATTERS = List.of(
            DateTimeFormatter.ISO_ZONED_DATE_TIME,
            DateTimeFormatter.ISO_OFFSET_DATE_TIME,
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss[.SSS][XXX]"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss[.SSS][XXX]"),
            DateTimeFormatter.ISO_LOCAL_DATE_TIME,
            DateTimeFormatter.ISO_LOCAL_DATE,
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
    );

    private static LocalDate parseExcelSerial(int serial) {
        LocalDate epoch = LocalDate.of(1899, 12, 30); // Excel epoch fix
        return epoch.plusDays(serial);
    }

    public static LocalDateTime parseToArgentina(String input) {

        try {
            int serial = Integer.parseInt(input);
            LocalDate ld = parseExcelSerial(serial);
            return ld.atStartOfDay();
        } catch (NumberFormatException ignored) {
            // No es un número, continuar con el parseo normal
        }

        ZoneId argentina = ZoneId.of("America/Argentina/Buenos_Aires");

        for (DateTimeFormatter formatter : FORMATTERS) {
            try {
                TemporalAccessor ta = formatter.parseBest(
                        input,
                        ZonedDateTime::from,
                        OffsetDateTime::from,
                        LocalDateTime::from,
                        LocalDate::from
                );


                if (ta instanceof ZonedDateTime zdt) {
                    return zdt.withZoneSameInstant(argentina).toLocalDateTime();

                } else if (ta instanceof OffsetDateTime odt) {
                    return odt.atZoneSameInstant(argentina).toLocalDateTime();

                } else if (ta instanceof LocalDateTime ldt) {
                    return ldt;

                } else if (ta instanceof LocalDate ld) {
                    return ld.atStartOfDay();
                }
            } catch (DateTimeParseException ignored) {
                // Intentar con el siguiente formato
            }
        }

        throw new DateTimeException("Error al intentar parsear el texto: " + input);
    }

}
