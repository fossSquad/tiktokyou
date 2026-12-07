package Z;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class w7 {
    public final String a;
    public final String b;

    public w7(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final Class a() {
        try {
            return Class.forName(this.b, false, w7.class.getClassLoader());
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public final String toString() {
        return this.a + "=" + this.b;
    }
}
