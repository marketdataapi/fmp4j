package com.marketdataapi.fmp4j.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.marketdataapi.fmp4j.types.FmpCik;
import com.marketdataapi.fmp4j.types.FmpSector;
import com.marketdataapi.fmp4j.types.FmpSymbol;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class FmpSp500ConstituentTest {
    @Test
    void is_serializable() {
        var model = new FmpSp500Constituent(
                FmpSymbol.symbol("ARES"),
                "Ares Management Corporation",
                FmpSector.sector("Financial Services"),
                "Asset Management",
                "Los Angeles, California",
                LocalDate.parse("2025-12-11"),
                FmpCik.cik("0001176948"),
                LocalDate.parse("1977-01-01"));
        assertInstanceOf(Serializable.class, model);
    }

    @Test
    void serializes() throws Exception {
        var model = new FmpSp500Constituent(
                FmpSymbol.symbol("ARES"),
                "Ares Management Corporation",
                FmpSector.sector("Financial Services"),
                "Asset Management",
                "Los Angeles, California",
                LocalDate.parse("2025-12-11"),
                FmpCik.cik("0001176948"),
                LocalDate.parse("1977-01-01"));
        var baos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(baos)) {
            oos.writeObject(model);
        }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            var deserialized = (FmpSp500Constituent) ois.readObject();
            assertEquals(model, deserialized);
        }
    }
}
