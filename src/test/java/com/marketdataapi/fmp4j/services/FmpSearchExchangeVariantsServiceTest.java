package com.marketdataapi.fmp4j.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class FmpSearchExchangeVariantsServiceTest {
    @Test
    void relative_url_and_params() {
        var cfg = Mockito.mock(FmpConfig.class);
        Mockito.when(cfg.fmpApiKey()).thenReturn(new com.marketdataapi.fmp4j.types.FmpApiKey("0123456789abcdef0123456789abcdef"));
        var http = Mockito.mock(FmpHttpClient.class);
        var service = new FmpSearchExchangeVariantsService(cfg, http);
        assertEquals("/search-exchange-variants", service.relativeUrl());
        assertEquals(Map.of("symbol", FmpSymbol.class), service.requiredParams());
        assertEquals(Map.of(), service.optionalParams());
    }
}
