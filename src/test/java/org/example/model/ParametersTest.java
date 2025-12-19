package org.example.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParametersTest {

    @Test
    void validParametersShouldReturnTrue() {
        Parameters p = new Parameters(
                20, 95, false, 37.0, 120, 75, 'A'
        );
        assertTrue(p.isValid());
    }

    @Test
    void invalidParametersShouldReturnFalse() {
        Parameters p = new Parameters(
                -1, 200, false, 10.0, 400, 5, 'X'
        );
        assertFalse(p.isValid());
    }
}