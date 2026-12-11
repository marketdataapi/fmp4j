package com.marketdataapi.fmp4j.models;

import com.marketdataapi.fmp4j.types.FmpCik;
import com.marketdataapi.fmp4j.types.FmpSector;
import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.Serial;
import java.time.LocalDate;

public record FmpNasdaqConstituent(
        FmpSymbol symbol,
        String name,
        FmpSector sector,
        String subSector,
        String headQuarter,
        LocalDate dateFirstAdded,
        FmpCik cik,
        LocalDate founded)
        implements FmpModel {
    @Serial
    private static final long serialVersionUID = 100L;
}
