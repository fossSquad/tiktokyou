package Z;
import ni.shikatu.kotlin.text.Charsets;
import ni.shikatu.okhttp3.Headers;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class s {
    public final int a;
    public final byte[] b;
    public final String c;
    public final String d;
    public final Headers e;

    public s(int i, byte[] bArr, String str, String str2, Headers headers) {
        this.a = i;
        this.b = bArr;
        this.c = str;
        this.d = str2;
        this.e = headers;
    }

    public final String a() {
        byte[] bArr = this.b;
        if (bArr != null) {
            return new String(bArr, Charsets.UTF_8);
        }
        return null;
    }
}
