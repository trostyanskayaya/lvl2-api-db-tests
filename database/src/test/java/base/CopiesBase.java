package base;

import db.entities.TestEntity;
import org.testng.annotations.AfterMethod;

import java.util.List;

public abstract class CopiesBase extends DbBase {
    protected List<TestEntity> copiedTests;

    @AfterMethod(alwaysRun = true)
    public void deleteCopies() {
        if (copiedTests != null) {
            getDbManager().deleteTests(copiedTests);
        }
    }
}
