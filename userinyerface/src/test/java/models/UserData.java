package models;

import utils.RandomUtil;
import utils.readers.TestDataReader;

public class UserData {
    private final String email;
    private final String password;
    private static final String[] DOMAINS = {".org", ".co.uk", ".net", ".gov", ".de", ".fr", ".nl", ".com", ".be"};
    private final String domain;

    private UserData(String email, String password, String domain) {
        this.email = email;
        this.password = password;
        this.domain = domain;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getDomain() {
        return domain;
    }

    public static UserData generate() {
        String domain = RandomUtil.randomLowerLatin(TestDataReader.getEmailLength());
        String email = RandomUtil.randomLowerLatin(TestDataReader.getEmailLength());
        char emailLetter = email.charAt(0);
        String password = generatePassword(emailLetter);
        return new UserData(email, password, domain);
    }

    private static String generatePassword(char emailLetter) {
        String required = RandomUtil.randomUpperCyrillic(1)
                + RandomUtil.randomNumbers(1)
                + emailLetter;
        String others = RandomUtil.randomMixed(TestDataReader.getPasswordMinLength() - required.length());
        return RandomUtil.mixedStr(required + others);
    }

    public static String randomDomain() {
        return DOMAINS[RandomUtil.randomIndex(DOMAINS.length)];
    }

}
