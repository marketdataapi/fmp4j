package com.marketdataapi.fmp4j.services;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.models.FmpSp500Constituent;
import java.util.Map;

public class FmpSp500ConstituentService extends FmpService<FmpSp500Constituent> {
    public FmpSp500ConstituentService(FmpConfig cfg, FmpHttpClient http) {
        super(cfg, http, FmpSp500Constituent.class);
    }

    @Override
    protected String relativeUrl() {
        return "/sp500-constituent";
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
