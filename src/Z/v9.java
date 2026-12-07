package Z;

import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class v9 {
    public final w7 a;
    public final String b;
    public final String[] c;

    public v9(w7 w7Var, String str, String[] strArr) {
        this.a = w7Var;
        this.b = str;
        String[] strArr2 = (String[]) strArr.clone();
        this.c = strArr2;
        wb.a("method", str, strArr2);
    }

    public final Method a(Class cls, Class... clsArr) throws NoSuchMethodException {
        for (String str : this.c) {
            try {
                return se.a(cls, str, clsArr);
            } catch (NoSuchMethodException e) {
            }
        }
        throw new NoSuchMethodException(cls.getName() + "#" + this.b + " names=" + Arrays.toString(this.c));
    }

    public final String toString() {
        return (this.a != null ? this.a.a + "." : "") + this.b + "=" + Arrays.toString(this.c);
    }
}
