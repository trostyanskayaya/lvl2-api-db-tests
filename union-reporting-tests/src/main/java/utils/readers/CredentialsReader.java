package utils.readers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dto.Credentials;

import java.io.IOException;
import java.io.InputStream;

public class CredentialsReader {
    private static final String CREDENTIALS_FILE = "credentials.json";
    private static final Credentials CREDENTIALS = readCredentials();

    private static Credentials readCredentials() {
        try (InputStream is = CredentialsReader.class.getClassLoader()
                .getResourceAsStream(CREDENTIALS_FILE)) {
            if (is == null) {
                throw new IllegalStateException(
                        String.format("Resource '%s' not found in classpath. Create the file and try again.", CREDENTIALS_FILE));
            }
            return new ObjectMapper().readValue(is, Credentials.class);
        } catch (IOException ioException) {
            throw new RuntimeException(String.format("Failed to read %s", CREDENTIALS_FILE), ioException);
        }
    }

    public static Credentials getCredentials() {
        return CREDENTIALS;
    }
}