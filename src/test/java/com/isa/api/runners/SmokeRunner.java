package com.isa.api.runners;

import com.intuit.karate.junit5.Karate;

/**
 * Solo ejecuta tests críticos
 */
public class SmokeRunner {
    @Karate.Test
    Karate runSmoke() {
        return Karate.run("classpath:com/isa/api/features")
                .tags("@smoke")
                .relativeTo(getClass());
    }
}
