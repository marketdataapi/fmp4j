package com.marketdataapi.fmp4j.models;

import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.Serial;
import java.time.LocalDate;

public record FmpDowJonesConstituent(
        FmpSymbol symbol,
        String name,
        String sector,
        String subSector,
        String headQuarter,
        LocalDate dateFirstAdded,
        String cik,
        String founded)
        implements FmpModel {
    @Serial
    private static final long serialVersionUID = 100L;
}
