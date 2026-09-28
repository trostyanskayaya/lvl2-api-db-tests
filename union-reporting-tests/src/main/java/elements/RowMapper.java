package elements;

import java.util.Map;

@FunctionalInterface
public interface RowMapper<T> {
    T map(Map<String, String> row);
}