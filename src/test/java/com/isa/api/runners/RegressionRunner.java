package com.isa.api.runners;

import com.intuit.karate.core.MockServer;
import com.intuit.karate.junit5.Karate;
import org.junit.jupiter.api.AfterAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RegressionRunner {
    private static MockServer paymetMock;
    private static MockServer inventoryMock;

    private static final Logger log = LoggerFactory.getLogger(RegressionRunner.class);

    static {
        //@BeforeAll
        paymetMock = MockServer.feature("classpath:com/isa/api/mocks/fake-payment.feature").http(8081).build();
        inventoryMock = MockServer.feature("classpath.com/isa/api/mocks/fake-inventory.feature").http(8082).build();
        log.info("Mock servers running at 8081 & 8082");
    }

    @AfterAll
    public static void stopAllMocks() {
        if(paymetMock != null) paymetMock.stop();
        if(inventoryMock != null) inventoryMock.stop();
        log.info("All Mock servers stopped");
    }

    @Karate.Test
    Karate runRegression() {
        log.info("Running Karate test in environments: {}", System.getProperty("karate.env"));
        return Karate.run("classpath:com/isa/api/features")
                .tags("@regression", "~@ignore")
                .relativeTo(getClass());
    }
}
