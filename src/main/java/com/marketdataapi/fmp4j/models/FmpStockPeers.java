package com.marketdataapi.fmp4j.models;

import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.Serial;
import java.util.List;

public record FmpStockPeers(FmpSymbol symbol, List<FmpSymbol> peersList) implements FmpModel {
    @Serial
    private static final long serialVersionUID = 100L;
}
