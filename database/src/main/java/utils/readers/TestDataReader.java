package utils.readers;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestData;

import java.io.IOException;
import java.io.InputStream;

public class TestDataReader {
    private static final TestData TEST_DATA = readTestData();

    private static TestData readTestData() {
        try (InputStream is = TestDataReader.class.getClassLoader()
                .getResourceAsStream("testdata.json")) {
            return new ObjectMapper().readValue(is, TestData.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read testdata.json", e);
        }
    }

    public static TestData getTestData() {
        return TEST_DATA;
    }
}