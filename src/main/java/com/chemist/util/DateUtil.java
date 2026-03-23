package com.chemist.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Utility class for date operations.
 * Provides common date formatting and calculation methods.
 */
public class DateUtil {

    // Date formatters
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy");
    public static final DateTimeFormatter DISPLAY_DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    private DateUtil() {
        // Private constructor to prevent instantiation
    }

    /**
     * Format LocalDate to string (dd/MM/yyyy)
     * @param date the date to format
     * @return formatted date string
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DATE_FORMATTER);
    }

    /**
     * Format LocalDateTime to string (dd/MM/yyyy HH:mm:ss)
     * @param dateTime the datetime to format
     * @return formatted datetime string
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DATETIME_FORMATTER);
    }

    /**
     * Format LocalDate for display (dd MMM yyyy)
     * @param date the date to format
     * @return formatted date string
     */
    public static String formatDateForDisplay(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DISPLAY_DATE_FORMATTER);
    }

    /**
     * Format LocalDateTime for display (dd MMM yyyy, hh:mm a)
     * @param dateTime the datetime to format
     * @return formatted datetime string
     */
    public static String formatDateTimeForDisplay(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DISPLAY_DATETIME_FORMATTER);
    }

    /**
     * Parse date string to LocalDate (dd/MM/yyyy)
     * @param dateString the date string to parse
     * @return LocalDate object
     */
    public static LocalDate parseDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateString, DATE_FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Calculate days between two dates
     * @param startDate the start date
     * @param endDate the end date
     * @return number of days between dates
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * Calculate days until expiry from today
     * @param expiryDate the expiry date
     * @return number of days until expiry (negative if expired)
     */
    public static long daysUntilExpiry(LocalDate expiryDate) {
        if (expiryDate == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    /**
     * Check if date is today
     * @param date the date to check
     * @return true if today, false otherwise
     */
    public static boolean isToday(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.equals(LocalDate.now());
    }

    /**
     * Check if date is in the past
     * @param date the date to check
     * @return true if in past, false otherwise
     */
    public static boolean isPast(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isBefore(LocalDate.now());
    }

    /**
     * Check if date is in the future
     * @param date the date to check
     * @return true if in future, false otherwise
     */
    public static boolean isFuture(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isAfter(LocalDate.now());
    }

    /**
     * Get current date
     * @return current LocalDate
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Get current datetime
     * @return current LocalDateTime
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Add days to a date
     * @param date the base date
     * @param days number of days to add
     * @return new date with days added
     */
    public static LocalDate addDays(LocalDate date, long days) {
        if (date == null) {
            return null;
        }
        return date.plusDays(days);
    }

    /**
     * Subtract days from a date
     * @param date the base date
     * @param days number of days to subtract
     * @return new date with days subtracted
     */
    public static LocalDate subtractDays(LocalDate date, long days) {
        if (date == null) {
            return null;
        }
        return date.minusDays(days);
    }

    /**
     * Get expiry status message
     * @param expiryDate the expiry date
     * @return status message
     */
    public static String getExpiryStatusMessage(LocalDate expiryDate) {
        if (expiryDate == null) {
            return "Unknown";
        }

        long daysUntil = daysUntilExpiry(expiryDate);

        if (daysUntil < 0) {
            return "Expired " + Math.abs(daysUntil) + " days ago";
        } else if (daysUntil == 0) {
            return "Expires today";
        } else if (daysUntil == 1) {
            return "Expires tomorrow";
        } else if (daysUntil <= 30) {
            return "Expires in " + daysUntil + " days";
        } else if (daysUntil <= 90) {
            long weeks = daysUntil / 7;
            return "Expires in " + weeks + " week" + (weeks > 1 ? "s" : "");
        } else {
            long months = daysUntil / 30;
            return "Expires in " + months + " month" + (months > 1 ? "s" : "");
        }
    }

    /**
     * Get date range description
     * @param startDate the start date
     * @param endDate the end date
     * @return range description
     */
    public static String getDateRangeDescription(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return "";
        }
        return formatDateForDisplay(startDate) + " to " + formatDateForDisplay(endDate);
    }
}