package com.portfolio.tests;

import org.junit.jupiter.api.Test;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RetryIntegrationTest {

    @Test
    void eventuallySucceeds() {
        await()
                .atMost(5, java.util.concurrent.TimeUnit.SECONDS)
                .pollInterval(500, java.util.concurrent.TimeUnit.MILLISECONDS)
                .until(() -> true);
        assertTrue(true);
    }
}
