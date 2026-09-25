package utils.readers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dto.TestData;

import java.io.IOException;
import java.io.InputStream;

public class TestDataReader {
    private static final String TEST_DATA_FILE = "testdata.json";
    private static final TestData TEST_DATA = readTestData();

    private static TestData readTestData() {
        try (InputStream is = TestDataReader.class.getClassLoader()
                .getResourceAsStream(TEST_DATA_FILE)) {
            if (is == null) {
                throw new IllegalStateException(
                        String.format("Resource '%s' not found in classpath. Create the file and try again.", TEST_DATA_FILE));
            }
            return new ObjectMapper().readValue(is, TestData.class);
        } catch (IOException ioException) {
            throw new RuntimeException(String.format("Failed to read %s", TEST_DATA_FILE), ioException);
        }
    }

    public static TestData getTestData() {
        return TEST_DATA;
    }
}