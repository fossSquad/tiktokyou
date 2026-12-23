package a;

import com.vapro.vae.stringfog.StringFogRuntime;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ni.shikatu.kotlin.UByte;

public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f8a = {100, 101, 120, 10};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f9b = {"Lcom/windukk/stable/", "Lcom/windukk/hook/", "Lcom/ss/android/ugc/aweme/utils/CommonUtils", "Lni/shikatu/RuntimeRegistered", "Lni/shikatu/kotlin/", "Lni/shikatu/okhttp3/", "Lni/shikatu/okio/"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f10c = {"Lkotlin/", "Lokhttp3/", "Lokio/"};

    public static void a(List list) {
        if (!list.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isFile() && file.length() >= 112) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = f8a;
                        for (int i = 0; i < 4; i++) {
                            if (fileInputStream.read() != (bArr[i] & UByte.MAX_VALUE)) {
                                throw new IOException("Invalid dex magic");
                            }
                        }
                        fileInputStream.close();
                        for (String str : d.a(file)) {
                            for (String str2 : f9b) {
                                if (str.startsWith(str2)) {
                                    throw new IOException(c.a("yWTBlDMv/5QkmylJbnIDXTFIilvHl8D0XFKsRk0LeqHc4VgsHGHsPwpSloT3MtkB1IFeveuVFZ8UXrsPzDnk/Q==", "tYyw8nITrvPJoTpU", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str));
                                }
                            }
                        }
                        for (String str3 : d.b(file)) {
                            for (String str4 : f10c) {
                                if (str3.startsWith(str4)) {
                                    throw new IOException(c.a("ZoLXwLZb5x+/3kqZBFl7kHHPw1FT/5kAqzdy/HZniMWItSy68ABEpWR+6Ldrw/9HDKl7NhS3kiAVpcqRsYTdWw==", "aiGlM7jZwSnJUd5I", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str3));
                                }
                            }
                        }
                        for (String str5 : d.a(file)) {
                            if (!linkedHashSet.add(str5)) {
                                throw new IOException(c.a("cBTeyFVt1M0mbgspVk/FHwatR2TsAs9f8SwsNXqMev6klqwVo6123X00ZVkloau+jijYwtwTuXIaXnbaYqEYXQ==", "yirUQRKMK0VB4QRi", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str5));
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    throw new IOException("Dynamic payload is not a dex file");
                }
            }
            return;
        }
        throw new IOException("Dynamic dex set is empty");
    }
}
