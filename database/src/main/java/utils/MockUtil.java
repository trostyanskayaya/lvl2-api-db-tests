package utils;

import db.entities.StatusEntity;
import db.entities.TestEntity;
import db.repositories.StatusRep;
import utils.readers.TestDataReader;

import java.time.LocalDateTime;
import java.util.List;

public class MockUtil {
    private MockUtil() {}

    public static void mockTests(List<TestEntity> tests) {
        List<StatusEntity> statuses = new StatusRep().findAll();
        for (TestEntity test : tests) {
            StatusEntity randomStatus = statuses.get(RandomUtil.randomInt(statuses.size()));
            LocalDateTime start = LocalDateTime.now();
            LocalDateTime end = start.plusSeconds(RandomUtil.randomInt(TestDataReader.getTestData().getMockMaxSeconds()) + 1);
            test.setStatus(randomStatus);
            test.setStartTime(start);
            test.setEndTime(end);
        }
    }
}
