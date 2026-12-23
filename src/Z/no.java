package Z;

import java.util.LinkedHashMap;
import java.util.Map;

public final class no extends LinkedHashMap {
    public final  int a;

    public no(int i) {
        super(16, 0.75f, true);
        this.a = i;
    }

    @Override
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > this.a;
    }
}
