package com.isa.api.runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import com.isa.api.config.MockManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Ejecuta toda la suit en paralelo
 */
public class ParallelRunner {

    @BeforeAll
    public static void setup() {
        MockManager.startMocks();
    }

    @AfterAll
    public static void  tearDown() {
        MockManager.stopMock();
    }

    @Test
    void runAllTest() {
        Results results = Runner.path("classpath:com/isa/api/features")
                .tags("~@ignore") // ejecuta tod0 excepto lo que tenga @ignore
                .parallel(8);

        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }
}
