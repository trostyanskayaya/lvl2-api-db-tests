package utils;

import db.entities.TestEntity;

import java.util.Objects;

public class TestEntityUtil {
    private TestEntityUtil() {}

    public static boolean contentEquals(TestEntity a, TestEntity b) {
        return Objects.equals(a.getName(), b.getName()) &&
                Objects.equals(a.getMethodName(), b.getMethodName()) &&
                Objects.equals(a.getEnv(), b.getEnv()) &&
                Objects.equals(a.getBrowser(), b.getBrowser());
    }
}
