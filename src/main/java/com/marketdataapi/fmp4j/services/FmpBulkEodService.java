package com.marketdataapi.fmp4j.services;

import com.marketdataapi.fmp4j.cfg.FmpConfig;
import com.marketdataapi.fmp4j.http.FmpHttpClient;
import com.marketdataapi.fmp4j.models.FmpEodBulk;
import java.time.LocalDate;
import java.util.Map;

public class FmpBulkEodService extends FmpService<FmpEodBulk> {
    public FmpBulkEodService(FmpConfig cfg, FmpHttpClient http) {
        super(cfg, http, FmpEodBulk.class);
    }

    @Override
    protected String relativeUrl() {
        return "/eod-bulk";
    }

    @Override
    protected Map<String, Class<?>> requiredParams() {
        return Map.of("date", LocalDate.class);
    }

    @Override
    protected Map<String, Class<?>> optionalParams() {
        return Map.of();
    }
}
