package Z;

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class r6 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = {'S', 'H', 'A', '-', '2', '5', '6'};

    public static String a(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        try {
            byte[] digest = MessageDigest.getInstance(new String(b)).digest(bArr);
            if (digest != null && digest.length != 0) {
                char[] cArr = new char[digest.length * 2];
                for (int i = 0; i < digest.length; i++) {
                    byte b2 = digest[i];
                    int i2 = i * 2;
                    char[] cArr2 = a;
                    cArr[i2] = cArr2[(b2 & 255) >>> 4];
                    cArr[i2 + 1] = cArr2[b2 & 15];
                }
                return new String(cArr);
            }
            return "";
        } catch (Throwable th) {
            return Integer.toHexString(Arrays.hashCode(bArr));
        }
    }
}
