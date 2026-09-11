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

    public static String toString(TestEntity test) {
        return String.format("id=%d, name=%s, method=%s, status=%s, project=%s, author=%s, session=%s, env=%s, browser=%s, start=%s, end=%s",
                test.getId(), test.getName(), test.getMethodName(),
                test.getStatus() != null ? test.getStatus().getName() : "null",
                test.getProject() != null ? test.getProject().getName() : "null",
                test.getAuthor() != null ? test.getAuthor().getName() : "null",
                test.getSession() != null ? test.getSession().getSessionKey() : "null",
                test.getEnv(), test.getBrowser(),
                test.getStartTime(), test.getEndTime());
    }
}
