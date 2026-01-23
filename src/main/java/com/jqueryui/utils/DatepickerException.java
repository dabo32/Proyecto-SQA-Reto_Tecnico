package com.jqueryui.utils;

public class DatepickerException extends AssertionError {

    public static final String DATE_INPUT_NOT_FOUND = "Error: El input de fecha no cargó correctamente.";
    public static final String DATE_FORMAT_MISMATCH = "Anomalía: El formato de fecha en el input no es el esperado.";

    public DatepickerException(String message, Throwable cause) {
        super(message, cause);
    }
}