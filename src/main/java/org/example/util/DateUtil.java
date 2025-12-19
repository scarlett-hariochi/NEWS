package org.example.util;

import java.time.LocalDateTime;

public class DateUtil {

    private DateUtil() {
        // impede instanciação
    }

    public static LocalDateTime now() {
        return LocalDateTime.now();
    }
}