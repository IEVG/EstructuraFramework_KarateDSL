package com.isa.api.config;

import com.intuit.karate.core.MockServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MockManager {

    public static Logger log = LoggerFactory.getLogger(MockManager.class);

    private static MockServer paymentMock;
    private static MockServer inventoryMock;

    public static void startMocks() {
        if (paymentMock == null) {
            paymentMock = MockServer.feature("classpath:com/isa/api/mocks/fake-payment.feature")
                    .http(8097)
                    .build();
        }

        if (inventoryMock == null) {
            inventoryMock = MockServer.feature("classpath:com/isa/api/mocks/fake-inventory.feature")
                    .http(9082)
                    .build();
        }
        log.info("Mocks levantados");
    }

    public static void stopMock() {
        if(paymentMock != null) {
            paymentMock.stop();
            paymentMock = null;
        }
        if(inventoryMock != null) {
            inventoryMock.stop();
            inventoryMock = null;
        }
        log.info("Mocks detenidos");
    }

}
