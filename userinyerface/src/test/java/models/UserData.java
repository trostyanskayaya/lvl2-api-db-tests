package models;

import utils.RandomUtil;

public class UserData {
    private final String email;
    private final String password;
    private static final int EMAIL_LENGTH = 8;
    private static final int PASSWORD_MIN_LENGTH = 10;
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
        String domain = RandomUtil.randomLowerLatin(EMAIL_LENGTH);
        String email = RandomUtil.randomLowerLatin(EMAIL_LENGTH);
        char emailLetter = email.charAt(0);
        String password = generatePassword(emailLetter);
        return new UserData(email, password, domain);
    }

    private static String generatePassword(char emailLetter) {
        String required = RandomUtil.randomUpperCyrillic(1)
                + RandomUtil.randomNumbers(1)
                + emailLetter;
        String others = RandomUtil.randomMixed(PASSWORD_MIN_LENGTH - required.length());
        return RandomUtil.mixedStr(required + others);
    }

    public static String randomDomain() {
        return DOMAINS[RandomUtil.randomIndex(DOMAINS.length)];
    }

}
