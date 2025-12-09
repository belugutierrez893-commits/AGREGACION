package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.utils;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.TemporalAccessor;

public class LocalDateTimeParser {

    private static final DateTimeFormatter formatter = new DateTimeFormatterBuilder()
            // ISO format with optional time and fractional seconds
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd['T'HH:mm:ss[.SSS]]"))
            // Space instead of T
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            // Date only
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
            .toFormatter();

    public static LocalDateTime parseToArgentina(String input) {
        TemporalAccessor ta = formatter.parseBest(
                input,
                ZonedDateTime::from,
                OffsetDateTime::from,
                LocalDateTime::from,
                LocalDate::from
        );

        ZoneId argentina = ZoneId.of("America/Argentina/Buenos_Aires");

        if (ta instanceof ZonedDateTime zdt) {
            return zdt.withZoneSameInstant(argentina).toLocalDateTime();

        } else if (ta instanceof OffsetDateTime odt) {
            return odt.atZoneSameInstant(argentina).toLocalDateTime();

        } else if (ta instanceof LocalDateTime ldt) {
            return ldt;

        } else if (ta instanceof LocalDate ld) {
            return ld.atStartOfDay();
        }

        throw new DateTimeException("Error al intentar parsear el texto: " + input);
    }

}
