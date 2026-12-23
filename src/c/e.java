package c;

import com.vapro.vae.stringfog.StringFogRuntime;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ni.shikatu.kotlin.jvm.internal.IntCompanionObject;

public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f33a;

    /* renamed from: b, reason: collision with root package name */
    public final long f34b;

    /* renamed from: c, reason: collision with root package name */
    public final int f35c;
    public final List d;
    public final Map e;
    public final List f;

    public e(String str, long j, int i, ArrayList arrayList, LinkedHashMap linkedHashMap, List list) {
        this.f33a = str;
        this.f34b = j;
        this.f35c = i;
        this.d = Collections.unmodifiableList(arrayList);
        String str2 = ((d) arrayList.get(0)).f32c;
        this.e = Collections.unmodifiableMap(linkedHashMap);
        this.f = Collections.unmodifiableList(list);
    }

    public static e a(byte[] bArr) {
        String str;
        long j;
        ArrayList arrayList;
        f fVar = new f(new String(bArr, StandardCharsets.UTF_8));
        Serializable b2 = fVar.b(IntCompanionObject.MAX_VALUE);
        fVar.a();
        if (b2 instanceof Map) {
            Map map = (Map) b2;
            if ("full".equals(b(map, "payloadType"))) {
                String b3 = b(map, "variant");
                if (!b3.equals("debug") && !b3.equals("release")) {
                    throw new IOException("variant must be debug or release");
                }
                long a2 = a(map, "dynamicVersion");
                long a3 = a(map, "stableApiVersion");
                if (a2 >= 0 && a3 >= 0 && a3 <= 2147483647L) {
                    ArrayList arrayList2 = new ArrayList();
                    Object obj = map.get("dexFiles");
                    if (obj == null) {
                        String a4 = a(b(map, "targetDexSha256"), "targetDexSha256");
                        long a5 = a(map, "targetSize");
                        String decrypt = "targetSize";
                        if (a5 > 0) {
                            arrayList2.add(new d(a5, "classes.dex", a4));
                            str = b3;
                            j = a2;
                        } else {
                            throw new IOException(a.c.a("ML4L9CsgQ+R1ZY92CzT5T8zSQ2VRbB6xaHYzEfp+LJI=", "T8b44kLm6lfC5jq2", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), decrypt));
                        }
                    } else {
                        if (obj instanceof List) {
                            List list = (List) obj;
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                int i = 1;
                                int i2 = 1;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (next instanceof Map) {
                                        Map map2 = (Map) next;
                                        String decrypt2 = i2 == i ? "classes.dex" : "classes" + i2 + ".dex";
                                        String b4 = b(map2, "name");
                                        if (b4.equals(decrypt2)) {
                                            if (b4.equals(b(map2, "payload"))) {
                                                Iterator it2 = it;
                                                String str2 = b3;
                                                String a6 = a(b(map2, "targetSha256"), b4 + ".targetSha256");
                                                long a7 = a(map2, "targetSize");
                                                long j2 = a2;
                                                String str3 = b4 + ".targetSize";
                                                if (a7 > 0) {
                                                    arrayList2.add(new d(a7, b4, a6));
                                                    i2++;
                                                    it = it2;
                                                    b3 = str2;
                                                    a2 = j2;
                                                    i = 1;
                                                } else {
                                                    throw new IOException(a.c.a("ML4L9CsgQ+R1ZY92CzT5T8zSQ2VRbB6xaHYzEfp+LJI=", "T8b44kLm6lfC5jq2", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str3));
                                                }
                                            } else {
                                                throw new IOException(a.c.a("5tXIHYnK8nxYSu36dfT8x8jXyecnFejFrwkJfdy2focbmQy2uuzOTfb6JP7ahfn6", "iCZPMmpSMehcvwcM", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), b4));
                                            }
                                        } else {
                                            throw new IOException(a.c.a("pK6GAXT9FPzeVsCrItMYWpO3R665OVWd5n8FRsdnxYXbOm7B0TGcY0eaIc9fTVt9SrjsOYxuozcjyL9oY9pEPg==", "BqFIHNVpt7dy2b1d", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), decrypt2));
                                        }
                                    } else {
                                        throw new IOException("dexFiles entries must be objects");
                                    }
                                }
                                str = b3;
                                j = a2;
                            }
                        }
                        throw new IOException("dexFiles must be a non-empty array");
                    }
                    Object obj2 = map.get("hashes");
                    if (obj2 instanceof Map) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) obj2).entrySet()) {
                            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                                linkedHashMap.put((String) entry.getKey(), a((String) entry.getValue(), "hashes." + entry.getKey()));
                            } else {
                                throw new IOException("hashes must map names to SHA-256 strings");
                            }
                        }
                        int i3 = (int) a3;
                        Object obj3 = map.get("commands");
                        if (obj3 == null) {
                            arrayList = Collections.EMPTY_LIST;
                        } else if (obj3 instanceof List) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : (List) obj3) {
                                if (obj4 instanceof String) {
                                    String str4 = (String) obj4;
                                    if (!str4.trim().isEmpty()) {
                                        arrayList3.add(str4);
                                    }
                                }
                                throw new IOException("commands must contain non-empty strings");
                            }
                            arrayList = arrayList3;
                        } else {
                            throw new IOException("commands must be an array");
                        }
                        return new e(str, j, i3, arrayList2, linkedHashMap, arrayList);
                    }
                    throw new IOException("hashes must be an object");
                }
                throw new IOException("Invalid numeric manifest field");
            }
            throw new IOException("Only full .ttydyn payloads are supported");
        }
        throw new IOException("manifest.json must be an object");
    }

    public static String b(Map map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.isEmpty()) {
                return str2;
            }
        }
        throw new IOException(a.c.a("Dz7pQ3XOUIXO78Hziwy8MD0WIeFQkT2YS/rDoHWCa0bv4ksxffApS8xpQcvF+Zj2", "LIDEsd2NzxL6o0zI", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str));
    }

    public static long a(Map map, String str) {
        Object obj = map.get(str);
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        throw new IOException(a.c.a("uww6aDgcxeZaoSFdSdVFbgOtqLGldYpBMx+Wlxy7f7iakhvEkPzfjgw2WIlr+qf2", "0EdYsmcW2HFYsNA1", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str));
    }

    public static String a(String str, String str2) {
        if (str.length() == 64 && str.matches("[0-9a-fA-F]{64}")) {
            return str.toLowerCase(Locale.ROOT);
        }
        throw new IOException(a.c.a("G94tdMIB1Yim0pNBFKptZzK56d9x6DKqwBm5j77N9pw63arwlHGdm2aGSxsapRbB", "Yd6hYfKiYs8dCo6X", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), str2));
    }
}
