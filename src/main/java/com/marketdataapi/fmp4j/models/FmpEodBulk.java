package com.marketdataapi.fmp4j.models;

import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.Serial;
import java.time.LocalDate;

public record FmpEodBulk(
        FmpSymbol symbol,
        LocalDate date,
        Double open,
        Double low,
        Double high,
        Double close,
        Double adjClose,
        Long volume)
        implements FmpModel {
    @Serial
    private static final long serialVersionUID = 100L;
}
