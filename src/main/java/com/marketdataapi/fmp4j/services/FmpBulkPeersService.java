package com.marketdataapi.fmp4j.services;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.models.FmpStockPeers;
import java.util.Map;

public class FmpBulkPeersService extends FmpService<FmpStockPeers> {
    public FmpBulkPeersService(FmpConfig cfg, FmpHttpClient http) {
        super(cfg, http, FmpStockPeers.class);
    }

    @Override
    protected String relativeUrl() {
        return "/peers-bulk";
    }

    @Override
    protected Map<String, Class<?>> requiredParams() {
        return Map.of();
    }

    @Override
    protected Map<String, Class<?>> optionalParams() {
        return Map.of();
    }
}
