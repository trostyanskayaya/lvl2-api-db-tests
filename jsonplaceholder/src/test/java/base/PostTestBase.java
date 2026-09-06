package base;

import org.testng.annotations.AfterMethod;
import utils.ApiUtil;

import java.util.ArrayList;
import java.util.List;

public abstract class PostTestBase extends TestBase {
    private final List<Integer> createdPostIds = new ArrayList<>();

    protected void addCreatedPostId(int id) {
        createdPostIds.add(id);
    }

    @AfterMethod(alwaysRun = true)
    public void deleteCreatedPosts() {
        for (int id : createdPostIds) {
            ApiUtil.delete(String.format("/posts/%d", id));
        }
        createdPostIds.clear();
    }
}
