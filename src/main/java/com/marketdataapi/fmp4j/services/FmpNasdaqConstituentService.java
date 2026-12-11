package com.marketdataapi.fmp4j.services;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.models.FmpNasdaqConstituent;
import java.util.Map;

public class FmpNasdaqConstituentService extends FmpService<FmpNasdaqConstituent> {
    public FmpNasdaqConstituentService(FmpConfig cfg, FmpHttpClient http) {
        super(cfg, http, FmpNasdaqConstituent.class);
    }

    @Override
    protected String relativeUrl() {
        return "/nasdaq-constituent";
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
