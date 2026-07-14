package com.fluxuspdv.app.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 * Formatação e cálculos com datas.
 */
public final class DateUtil {

    private static final Locale BR = new Locale("pt", "BR");
    private static final SimpleDateFormat FMT_DATE = new SimpleDateFormat("dd/MM/yyyy", BR);
    private static final SimpleDateFormat FMT_TIME = new SimpleDateFormat("HH:mm", BR);
    private static final SimpleDateFormat FMT_FULL = new SimpleDateFormat("dd/MM/yyyy HH:mm", BR);

    private DateUtil() {}

    public static long nowMs() {
        return System.currentTimeMillis();
    }

    /** Retorna milissegundos da meia-noite de hoje (00:00:00.000). */
    public static long todayStartMs() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    /** Retorna milissegundos do início de 7 dias atrás. */
    public static long weekStartMs() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -7);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    /** Retorna milissegundos do início de 30 dias atrás. */
    public static long monthStartMs() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -30);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    public static String formatDate(long ms) {
        return FMT_DATE.format(new Date(ms));
    }

    public static String formatTime(long ms) {
        return FMT_TIME.format(new Date(ms));
    }

    public static String formatFull(long ms) {
        return FMT_FULL.format(new Date(ms));
    }
}
