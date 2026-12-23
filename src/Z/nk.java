package Z;

import java.util.LinkedHashMap;
import java.util.Map;

public final class nk extends LinkedHashMap {
    public nk() {
        super(16, 0.75f, true);
    }

    @Override
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 64;
    }
}
