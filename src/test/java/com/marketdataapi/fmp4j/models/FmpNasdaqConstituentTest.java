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

class FmpNasdaqConstituentTest {
    @Test
    void is_serializable() {
        var model = new FmpNasdaqConstituent(
                FmpSymbol.symbol("ADBE"),
                "Adobe Inc.",
                FmpSector.sector("Technology"),
                "Software - Infrastructure",
                "San Jose, CA",
                null,
                FmpCik.cik("0000796343"),
                LocalDate.parse("1982-12-01"));
        assertInstanceOf(Serializable.class, model);
    }

    @Test
    void serializes() throws Exception {
        var model = new FmpNasdaqConstituent(
                FmpSymbol.symbol("ADBE"),
                "Adobe Inc.",
                FmpSector.sector("Technology"),
                "Software - Infrastructure",
                "San Jose, CA",
                null,
                FmpCik.cik("0000796343"),
                LocalDate.parse("1982-12-01"));
        var baos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(baos)) {
            oos.writeObject(model);
        }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            var deserialized = (FmpNasdaqConstituent) ois.readObject();
            assertEquals(model, deserialized);
        }
    }
}
