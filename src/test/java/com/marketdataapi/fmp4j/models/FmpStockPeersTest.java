package com.marketdataapi.fmp4j.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;
import org.junit.jupiter.api.Test;

class FmpStockPeersTest {
    @Test
    void is_serializable() {
        var model = new FmpStockPeers(
                FmpSymbol.symbol("AAPL"),
                List.of(FmpSymbol.symbol("MSFT"), FmpSymbol.symbol("GOOGL")));
        assertInstanceOf(Serializable.class, model);
    }

    @Test
    void serializes() throws Exception {
        var model = new FmpStockPeers(
                FmpSymbol.symbol("AAPL"),
                List.of(FmpSymbol.symbol("MSFT"), FmpSymbol.symbol("GOOGL")));
        var baos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(baos)) {
            oos.writeObject(model);
        }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            var deserialized = (FmpStockPeers) ois.readObject();
            assertEquals(model, deserialized);
        }
    }
}
