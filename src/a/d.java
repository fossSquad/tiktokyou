package a;

import com.vapro.vae.stringfog.StringFogRuntime;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.LinkedHashSet;
import ni.shikatu.kotlin.jvm.internal.ByteCompanionObject;

public abstract class d {
    public static LinkedHashSet a(File file) {
        byte[] readAllBytes = Files.readAllBytes(file.toPath());
        if (readAllBytes.length >= 112) {
            ByteBuffer order = ByteBuffer.wrap(readAllBytes).order(ByteOrder.LITTLE_ENDIAN);
            int a2 = a(order.getInt(56), "string_ids_size");
            int a3 = a(order.getInt(60), readAllBytes.length, "string_ids_off");
            int a4 = a(order.getInt(64), "type_ids_size");
            int a5 = a(order.getInt(68), readAllBytes.length, "type_ids_off");
            int a6 = a(order.getInt(96), "class_defs_size");
            int a7 = a(order.getInt(100), readAllBytes.length, "class_defs_off");
            a(a3, a2, 4, readAllBytes.length);
            a(a5, a4, 4, readAllBytes.length);
            a(a7, a6, 32, readAllBytes.length);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i = 0; i < a6; i++) {
                int i2 = order.getInt((i * 32) + a7);
                if (i2 >= 0 && i2 < a4) {
                    int i3 = order.getInt((i2 * 4) + a5);
                    if (i3 >= 0 && i3 < a2) {
                        linkedHashSet.add(a(readAllBytes, a(order.getInt((i3 * 4) + a3), readAllBytes.length, "string_data_off")));
                    } else {
                        throw new IOException("Invalid descriptor index");
                    }
                } else {
                    throw new IOException("Invalid class type index");
                }
            }
            return linkedHashSet;
        }
        throw new IOException("Truncated dex header");
    }

    public static LinkedHashSet b(File file) {
        byte[] readAllBytes = Files.readAllBytes(file.toPath());
        if (readAllBytes.length >= 112) {
            ByteBuffer order = ByteBuffer.wrap(readAllBytes).order(ByteOrder.LITTLE_ENDIAN);
            int a2 = a(order.getInt(56), "string_ids_size");
            int a3 = a(order.getInt(60), readAllBytes.length, "string_ids_off");
            int a4 = a(order.getInt(64), "type_ids_size");
            int a5 = a(order.getInt(68), readAllBytes.length, "type_ids_off");
            a(a3, a2, 4, readAllBytes.length);
            a(a5, a4, 4, readAllBytes.length);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i = 0; i < a4; i++) {
                int i2 = order.getInt((i * 4) + a5);
                if (i2 >= 0 && i2 < a2) {
                    linkedHashSet.add(a(readAllBytes, a(order.getInt((i2 * 4) + a3), readAllBytes.length, "string_data_off")));
                } else {
                    throw new IOException("Invalid type descriptor index");
                }
            }
            return linkedHashSet;
        }
        throw new IOException("Truncated dex header");
    }

    public static String a(byte[] bArr, int i) {
        int[] iArr = {i};
        for (int i2 = 0; i2 < 35; i2 += 7) {
            int i3 = iArr[0];
            if (i3 < bArr.length) {
                int i4 = i3 + 1;
                iArr[0] = i4;
                if ((bArr[i3] & ByteCompanionObject.MIN_VALUE) == 0) {
                    int i5 = i4;
                    while (i5 < bArr.length && bArr[i5] != 0) {
                        i5++;
                    }
                    if (i5 != bArr.length) {
                        return new String(bArr, i4, i5 - i4, StandardCharsets.UTF_8);
                    }
                    throw new IOException("Unterminated dex string");
                }
            } else {
                throw new IOException("Truncated uleb128");
            }
        }
        throw new IOException("Invalid uleb128");
    }

    public static int a(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IOException(c.a("tFuuu7sgM4iog5/PH3zPcpFf3GCSwERjXUtFYk3RI4Q=", "8uOybmCuGJ1uavFn", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str));
    }

    public static int a(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IOException(c.a("xD1hPf3S74rTqgSDc5jnM/eBcpku5qNOdxgexTkC6BI=", "jVXD94CSQA8PyfBv", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str));
        }
        return i;
    }

    public static void a(int i, int i2, int i3, int i4) {
        if ((i2 * i3) + i > i4) {
            throw new IOException("Dex table outside file");
        }
    }
}
