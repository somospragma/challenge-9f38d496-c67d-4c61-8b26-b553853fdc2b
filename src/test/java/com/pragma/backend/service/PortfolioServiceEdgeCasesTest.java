package com.pragma.backend.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class PortfolioServiceEdgeCasesTest {
    @Test
    void getPortfolioName_throwsExceptionForNullId() {
        PortfolioService service = new PortfolioService();
        assertThatThrownBy(() -> service.getPortfolioName(null))
           .isInstanceOf(IllegalArgumentException.class)
           .hasMessage("ID cannot be null or empty");
    }

    @Test
    void getPortfolioName_throwsExceptionForEmptyId() {
        PortfolioService service = new PortfolioService();
        assertThatThrownBy(() -> service.getPortfolioName(""))
           .isInstanceOf(IllegalArgumentException.class)
           .hasMessage("ID cannot be null or empty");
    }
}