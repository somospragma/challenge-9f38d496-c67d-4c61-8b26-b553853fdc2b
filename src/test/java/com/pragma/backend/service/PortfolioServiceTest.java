package com.pragma.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class PortfolioServiceTest {
    @Test
    void getPortfolioName_returnsCorrectName() {
        PortfolioService service = new PortfolioService();
        String result = service.getPortfolioName("123");
        assertThat(result).isEqualTo("Portfolio 123");
    }
}