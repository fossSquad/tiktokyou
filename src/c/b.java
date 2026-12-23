package c;
import java.util.Map;
import java.util.Set;
import ni.shikatu.kotlin.text.Regex;

public final class b {
    public static final Regex e = new Regex("[a-z][a-z0-9_]{0,63}");

    /* renamed from: a, reason: collision with root package name */
    public final String f24a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f26c;
    public final Map d;

    public b(String str, long j, Set set, Map map) {
        this.f24a = str;
        this.f25b = j;
        this.f26c = set;
        this.d = map;
    }
}
