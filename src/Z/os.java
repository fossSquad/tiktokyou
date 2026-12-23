package Z;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.windukk.mod.Main;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class os {
    public static synchronized void a(String str) {
        synchronized (os.class) {
            if (qo.a()) {
                try {
                    if (ns.b().getBoolean("remote_enabled", true)) {
                        b(str);
                    }
                } catch (Throwable th) {
                    g7.a(4, g7.a("Remote audio banners pull failed: %s", new Object[]{th}), null);
                }
                try {
                    if (!ns.d().isEmpty()) {
                        a();
                    }
                } catch (Throwable th2) {
                    g7.a(4, g7.a("Audio banner report failed: %s", new Object[]{th2}), null);
                }
            }
        }
    }

    public static void b(String str) throws IOException {
        long j;
        byte[] bArr;
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            long parseLong = Long.parseLong(str.trim());
            synchronized (ns.class) {
                ns.a();
                j = ns.b;
            }
            if (parseLong <= 0 || parseLong == j) {
                return;
            }
            SharedPreferences b = ns.b();
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = b.getLong("remote_checked_at", 0L);
            if ((j <= 0 || j2 <= 0 || j2 > currentTimeMillis || currentTimeMillis - j2 >= 1800000) && (bArr = t.a(zm.b("api/v1/banners?since=" + Math.max(0L, j)), Main.userAgent("Banners"), (String) null, 8388608, Collections.singletonMap("Cache-Control", "no-cache")).b) != null) {
                int a = ns.a(bArr);
                b.edit().putLong("remote_checked_at", System.currentTimeMillis()).apply();
                g7.a(4, g7.a("Remote audio banners seq=%d changes=%d total=%d", new Object[]{Long.valueOf(ns.c()), Integer.valueOf(a), Integer.valueOf(ns.a().size())}), null);
            }
        } catch (NumberFormatException e) {
        }
    }

    public static boolean c(String str) {
        if (str == null || !str.matches("ttb_[A-Za-z0-9_-]{43}")) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("X-Banner-Key", str);
        try {
            return t.a(zm.b("api/v1/banners/key"), Main.userAgent("Banners"), (String) null, 1024, hashMap).a == 204;
        } catch (r e) {
            if (e.a == 403) {
                return false;
            }
            throw e;
        }
    }

    public static void a() throws IOException, JSONException, r {
        Context a = Main.getApplicationContext();
        String d = ns.d();
        dd.a.getClass();
        HashMap hashMap = new HashMap(dd.a(a));
        String str = (String) hashMap.get("X-SSAID");
        if (str == null || "anonymous".equals(str)) {
            String decrypt = "X-SSAID";
            String string = Settings.Secure.getString(a.getContentResolver(), "android_id");
            if (string == null || !string.matches("[0-9a-fA-F]{1,16}")) {
                string = "0";
            }
            hashMap.put(decrypt, string);
        }
        hashMap.put("X-Banner-Key", d);
        SharedPreferences b = ns.b();
        HashSet hashSet = new HashSet(b.getStringSet("reported", new HashSet()));
        List<ro> a2 = so.a();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1414808146);
        dataOutputStream.writeInt(1);
        dataOutputStream.writeInt(0);
        for (ro roVar : a2) {
            hashSet2.add(roVar.a);
            if (!hashSet.contains(roVar.a) && arrayList.size() < 32) {
                if (byteArrayOutputStream.size() + (roVar.g.a.length * 2) + a(roVar).length() + 22 <= 60000) {
                    dataOutputStream.writeUTF(a(roVar));
                    dataOutputStream.writeLong(roVar.d);
                    dataOutputStream.writeLong(roVar.g.b);
                    dataOutputStream.writeInt(roVar.g.a.length);
                    for (short s : roVar.g.a) {
                        dataOutputStream.writeShort(s);
                    }
                    arrayList.add(roVar);
                }
            }
        }
        boolean retainAll = hashSet.retainAll(hashSet2);
        if (arrayList.isEmpty()) {
            if (retainAll) {
                b.edit().putStringSet("reported", hashSet).apply();
                return;
            }
            return;
        }
        dataOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int size = arrayList.size();
        byteArray[8] = (byte) (size >>> 24);
        byteArray[9] = (byte) (size >>> 16);
        byteArray[10] = (byte) (size >>> 8);
        byteArray[11] = (byte) size;
        try {
            String a3 = t.a(zm.b("api/v1/banners/report"), Main.userAgent("Banners"), byteArray, "application/octet-stream", hashMap).a();
            if (a3 != null) {
                JSONArray jSONArray = new JSONObject(a3).getJSONArray("results");
                int i = 0;
                for (int i2 = 0; i2 < Math.min(jSONArray.length(), arrayList.size()); i2++) {
                    String optString = jSONArray.optString(i2);
                    if (!"later".equals(optString)) {
                        if ("published".equals(optString)) {
                            i++;
                        }
                        hashSet.add(((ro) arrayList.get(i2)).a);
                    }
                }
                b.edit().putStringSet("reported", hashSet).apply();
                g7.a(4, g7.a("Audio banners reported=%d published=%d", new Object[]{Integer.valueOf(arrayList.size()), Integer.valueOf(i)}), null);
                return;
            }
            throw new IOException("Empty report response");
        } catch (r e) {
            if (e.a == 403 && d.equals(ns.d())) {
                ns.a("");
                String decrypt2 = "Audio banner key was revoked";
                Object obj = g7.a;
                g7.a(4, String.valueOf(decrypt2), null);
            }
            throw e;
        }
    }

    public static String a(ro roVar) {
        String str = roVar.c;
        if (str == null) {
            str = "";
        }
        if (str.length() > 32) {
            return "";
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '0' || charAt > '9') {
                return "";
            }
        }
        return str;
    }
}
