package com.isa.api.runners;

import com.intuit.karate.core.MockServer;
import com.intuit.karate.junit5.Karate;
import com.isa.api.config.MockManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RegressionRunner {
    private static MockServer paymetMock;
    private static MockServer inventoryMock;

    private static final Logger log = LoggerFactory.getLogger(RegressionRunner.class);

    @BeforeAll
    public static void setup() {
        MockManager.startMocks();
    }

    @AfterAll
    public static void stopAllMocks() {
       MockManager.stopMock();
    }

    @Karate.Test
    Karate runRegression() {
        log.info("Running Karate test in environments: {}", System.getProperty("karate.env"));
        return Karate.run("classpath:com/isa/api/features")
                .tags("@regression", "~@ignore");
    }
}
