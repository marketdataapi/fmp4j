package com.marketdataapi.fmp4j.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class FmpEodBulkTest {
    @Test
    void is_serializable() {
        var model = new FmpEodBulk(
                FmpSymbol.symbol("AAPL"),
                LocalDate.parse("2025-01-02"),
                248.93,
                241.82,
                249.10,
                243.85,
                243.85,
                55740700L);
        assertInstanceOf(Serializable.class, model);
    }

    @Test
    void serializes() throws Exception {
        var model = new FmpEodBulk(
                FmpSymbol.symbol("AAPL"),
                LocalDate.parse("2025-01-02"),
                248.93,
                241.82,
                249.10,
                243.85,
                243.85,
                55740700L);
        var baos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(baos)) {
            oos.writeObject(model);
        }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            var deserialized = (FmpEodBulk) ois.readObject();
            assertEquals(model, deserialized);
        }
    }
}
