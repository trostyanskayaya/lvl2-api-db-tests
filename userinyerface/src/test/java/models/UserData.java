package models;

import lombok.Getter;
import utils.RandomUtil;
import utils.readers.TestDataReader;

@Getter
public class UserData {
    private final String email;
    private final String password;
    private final String domain;

    private UserData(String email, String password, String domain) {
        this.email = email;
        this.password = password;
        this.domain = domain;
    }

    public static UserData generate() {
        String domain = RandomUtil.randomLowerLatin(TestDataReader.getEmailLength());
        String email = RandomUtil.randomLowerLatin(TestDataReader.getEmailLength());
        char emailLetter = email.charAt(0);
        String password = RandomUtil.generatePassword(emailLetter);
        return new UserData(email, password, domain);
    }
}
