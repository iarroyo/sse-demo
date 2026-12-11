package com.demo.sse.web;

/** Invalid request input. Mapped to 400 with an {@code {"error": ...}} body. */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }

    /** Returns the trimmed value, or throws "{field} is required" when it is null or blank. */
    public static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new BadRequestException(field + " is required");
        }
        return value.trim();
    }
}
