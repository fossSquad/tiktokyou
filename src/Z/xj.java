package Z;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.builtins.BuiltinSerializersKt;
import ni.shikatu.kotlinx.serialization.json.Json;
import ni.shikatu.kotlinx.serialization.json.JsonBuilder;
import ni.shikatu.kotlinx.serialization.json.JsonKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class xj {
    public static final Json a = JsonKt.Json$default((Json) null, new Function1() {
        public final Object invoke(Object obj) {
            return xj.a((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    public static final List a() {
        Object obj;
        String str = y5.a().n;
        if (str == null) {
            str = "[]";
        }
        if (StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor((List) a.decodeFromString(BuiltinSerializersKt.ListSerializer(uj.a), str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to parse UI hide rules", new Object[0]), th2);
        }
        List emptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = emptyList;
        }
        return (List) obj;
    }

    public static final String b() {
        PackageInfo packageInfo;
        Context a2 = Main.getApplicationContext();
        try {
            PackageManager packageManager = a2.getPackageManager();
            String packageName = a2.getPackageName();
            if (Build.VERSION.SDK_INT >= 33) {
                packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L));
            } else {
                packageInfo = packageManager.getPackageInfo(packageName, 0);
            }
            String str = packageInfo.versionName;
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
            return "47.9.3";
        } catch (Throwable th) {
            g7.a(6, g7.a("Failed to read host version name", new Object[0]), th);
            return "47.9.3";
        }
    }

    public static final Unit a(JsonBuilder jsonBuilder) {
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setLenient(true);
        jsonBuilder.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public static final void a(String str, String str2, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        List a2 = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : a2) {
            wj wjVar = (wj) obj;
            if (!Intrinsics.areEqual(wjVar.a, str) || !Intrinsics.areEqual(wjVar.e, str2) || !Intrinsics.areEqual(wjVar.d, str3)) {
                arrayList.add(obj);
            }
        }
        a(arrayList);
    }

    public static final wj a(String str) {
        List split$default = StringsKt.split$default(StringsKt.trim(str).toString(), new char[]{'|'}, false, 0, 6, (Object) null);
        if (split$default.size() == 3 && ((CharSequence) split$default.get(0)).length() != 0 && ((CharSequence) split$default.get(1)).length() != 0) {
            return new wj((String) split$default.get(0), (String) split$default.get(0), Intrinsics.areEqual(split$default.get(2), "alpha") ? "alpha" : "gone", "", (String) split$default.get(1), true);
        }
        g7.a(6, g7.a("Invalid UI hide export: " + str, new Object[0]), null);
        return null;
    }

    public static void a(List list) {
        ac a2 = ac.a();
        String encodeToString = a.encodeToString(BuiltinSerializersKt.ListSerializer(uj.a), list);
        a2.getClass();
        ac.e().d(encodeToString);
    }
}
