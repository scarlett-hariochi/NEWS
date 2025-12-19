package org.example.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class DateUtilTest {

    @Test
    void nowShouldReturnCurrentDateTime() {
        LocalDateTime before = LocalDateTime.now();

        LocalDateTime now = DateUtil.now();

        LocalDateTime after = LocalDateTime.now();

        assertNotNull(now);
        assertFalse(now.isBefore(before));
        assertFalse(now.isAfter(after));
    }
}