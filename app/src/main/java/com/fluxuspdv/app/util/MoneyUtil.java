package com.fluxuspdv.app.util;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Formatação de valores monetários em Real (BRL).
 */
public final class MoneyUtil {

    private static final NumberFormat BRL = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    private MoneyUtil() {}

    /** Formata valor para "R$ 1.234,56" */
    public static String format(double value) {
        return BRL.format(value);
    }

    /** Formata sem símbolo: "1.234,56" */
    public static String formatShort(double value) {
        return String.format(new Locale("pt", "BR"), "%,.2f", value);
    }

    /** Parse de string com vírgula para double */
    public static double parse(String text) {
        if (text == null || text.isEmpty()) return 0.0;
        String cleaned = text.replace("R$", "")
                .replace(".", "")
                .replace(",", ".")
                .trim();
        try {
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
