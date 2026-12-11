package com.marketdataapi.fmp4j.services;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.models.FmpDowJonesConstituent;
import java.util.Map;

public class FmpDowJonesConstituentService extends FmpService<FmpDowJonesConstituent> {
    public FmpDowJonesConstituentService(FmpConfig cfg, FmpHttpClient http) {
        super(cfg, http, FmpDowJonesConstituent.class);
    }

    @Override
    protected String relativeUrl() {
        return "/dowjones-constituent";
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
