package Z;
import java.lang.reflect.Member;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class u3 {
    public final  p4 a;
    public final  o3 b;
    public final  Member c;
    public final  Object[] d;

    public u3(o3 o3Var, p4 p4Var, Member member, Object[] objArr) {
        this.a = p4Var;
        this.b = o3Var;
        this.c = member;
        this.d = objArr;
    }

    public final void a() {
        if (this.b != null) {
            g7.a(4, g7.a("DASH failed, starting progressive fallback source=%s", new Object[]{this.b.b}), null);
            ThreadLocal threadLocal = v3.a;
            v3.a(this.b, this.a, this.c, this.d);
            return;
        }
        AtomicLong atomicLong = r4.a;
        r4.a(this.a);
    }
}
