package com.dctt.utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Turns text from the screen into numbers and dates. */
public final class ParseUtils {

    private static final List<Pattern> DATE_PATTERNS = List.of(
            Pattern.compile("\\d{4}-\\d{2}-\\d{2}"),
            Pattern.compile("\\d{1,2}/\\d{1,2}/\\d{4}"),
            Pattern.compile("[A-Za-z]{3,9}\\.? \\d{1,2},? \\d{4}"),
            Pattern.compile("\\d{1,2} [A-Za-z]{3,9}\\.? \\d{4}"));

    private static final List<DateTimeFormatter> DATE_FORMATS = List.of(
            fmt("yyyy-MM-dd"), fmt("M/d/yyyy"),
            fmt("MMM d, yyyy"), fmt("MMM d yyyy"),
            fmt("MMMM d, yyyy"), fmt("MMMM d yyyy"),
            fmt("d MMM yyyy"), fmt("d MMMM yyyy"));

    private ParseUtils() {
    }

    private static DateTimeFormatter fmt(String pattern) {
        return new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern(pattern)
                .toFormatter(Locale.ENGLISH);
    }

    /** "$1,234.56" gives 1234.56. "-$50.00" and "($50.00)" give -50.00. */
    public static BigDecimal parseMoney(String text) {
        String t = text.trim();
        boolean negative = t.contains("-") || (t.startsWith("(") && t.endsWith(")"));
        String digits = t.replaceAll("[^0-9.]", "");
        if (digits.isEmpty()) {
            throw new IllegalArgumentException("No amount found in text: " + text);
        }
        BigDecimal value = new BigDecimal(digits);
        return negative ? value.negate() : value;
    }

    /** Finds the first date inside a row of text, for example "Dec 4, 2026" or "2026-12-04". */
    public static LocalDate extractDate(String text) {
        for (Pattern pattern : DATE_PATTERNS) {
            Matcher matcher = pattern.matcher(text);
            while (matcher.find()) {
                LocalDate parsed = tryParse(matcher.group().replace(".", ""));
                if (parsed != null) {
                    return parsed;
                }
            }
        }
        throw new IllegalStateException("No date found in row text: " + text);
    }

    private static LocalDate tryParse(String candidate) {
        for (DateTimeFormatter format : DATE_FORMATS) {
            try {
                return LocalDate.parse(candidate, format);
            } catch (DateTimeParseException ignored) {
                // try the next format
            }
        }
        return null;
    }
}