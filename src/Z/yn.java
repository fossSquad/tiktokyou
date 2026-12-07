package Z;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.Log;
import com.windukk.mod.Main;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.net.ssl.SSLException;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONException;
import java.util.Arrays;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class yn {

    public static final String a(Throwable th) {
        xn kind = c(th);
        switch (kind.ordinal()) {
            case 0:
                return k7.a("err_offline");
            case 1:
                return k7.a("err_dns");
            case 2:
                return k7.a("err_timeout");
            case 3:
                return k7.a("err_tls");
            case 4:
            case 5:
                return k7.a("err_unreachable");
            case 6:
                return k7.a("err_rate_limit");
            case 7:
            case 8: {
                String format = k7.a("err_http");
                Integer code = b(th);
                return String.format(format, Arrays.copyOf(new Object[]{Integer.valueOf(code != null ? code.intValue() : 0)}, 1));
            }
            case 9:
                return k7.a("err_bad_data");
            case 10: {
                String format = k7.a("err_other");
                String detail;
                if (th != null) {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    detail = simpleName + (message != null ? ": " + StringsKt.take(message, 120) : "");
                } else {
                    detail = kind.name();
                }
                return String.format(format, Arrays.copyOf(new Object[]{detail}, 1));
            }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static Integer b(Throwable th) {
        if (!(th instanceof un)) {
            while (th != null) {
                if (th instanceof r) {
                    return Integer.valueOf(((r) th).a);
                }
                th = th.getCause();
            }
            return null;
        }
        ArrayList arrayList = ((un) th).a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer b = b(((vn) obj).b);
            if (b != null) {
                return b;
            }
        }
        return null;
    }

    public static final xn c(Throwable th) {
        String message;
        Object obj = null;
        int i = 0;
        if (th instanceof un) {
            ArrayList arrayList = ((un) th).a;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(c(((vn) obj2).b));
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int ordinal = ((xn) obj).ordinal();
                    do {
                        Object next = it.next();
                        int ordinal2 = ((xn) next).ordinal();
                        if (ordinal > ordinal2) {
                            obj = next;
                            ordinal = ordinal2;
                        }
                    } while (it.hasNext());
                }
            }
            xn xnVar = (xn) obj;
            return xnVar == null ? xn.l : xnVar;
        }
        while (th != null) {
            if (th instanceof r) {
                int i2 = ((r) th).a;
                if (i2 == 429) {
                    return xn.h;
                }
                if (i2 >= 500) {
                    return xn.i;
                }
                return xn.j;
            }
            if (th instanceof UnknownHostException) {
                return a() ? xn.b : xn.c;
            }
            if (th instanceof SocketTimeoutException) {
                return xn.d;
            }
            if (th instanceof SSLException) {
                return xn.e;
            }
            if ((th instanceof ConnectException) || (th instanceof NoRouteToHostException)) {
                return a() ? xn.b : xn.f;
            }
            if (th instanceof SocketException) {
                return xn.g;
            }
            if (th instanceof JSONException) {
                return xn.k;
            }
            if ((th instanceof IOException) && (message = ((IOException) th).getMessage()) != null && StringsKt.startsWith$default(message, "Invalid", false, 2, (Object) null)) {
                return xn.k;
            }
            th = th.getCause();
        }
        return xn.l;
    }

    public static final String a(String str, Throwable th) {
        Object obj;
        Object obj2;
        Object obj3;
        String joinToString$default;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        Context context = (Context) obj;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date());
        StringBuilder sb = new StringBuilder();
        io.a("gBgivogmUARpA93R7nZa9SSGJVI8o04SCTeVpjEoM0M=", "dCOOaJpDmPTXOtM3", "aes", sb, str).append('\n');
        io.a("dckviRx8Mb/5yJwh1p9RJZ4imDR5levQJVl02DxsMKU=", "yZoB8yP2xkBxQd1i", "aes", sb, format).append('\n');
        sb.append("mod: ").append(Main.MOD_VERSION).append(" (").append(Main.versionCode).append(")\n");
        StringBuilder append = sb.append("tiktok: ");
        int i = 0;
        try {
            Result.Companion companion3 = Result.Companion;
            String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 == null) {
                str2 = "?";
            }
            obj2 = ResultCompat.constructor(str2);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        if (ResultCompat.isFailure(obj2)) {
            obj2 = "?";
        }
        append.append((String) obj2).append(", android ").append(Build.VERSION.RELEASE).append(" (sdk ").append(Build.VERSION.SDK_INT).append(")\n");
        StringBuilder append2 = sb.append("network: ");
        try {
            Result.Companion companion5 = Result.Companion;
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                joinToString$default = "offline";
            } else {
                List createListBuilder = CollectionsKt.createListBuilder();
                if (networkCapabilities.hasTransport(1)) {
                    createListBuilder.add("wifi");
                }
                if (networkCapabilities.hasTransport(0)) {
                    createListBuilder.add("cellular");
                }
                if (networkCapabilities.hasTransport(3)) {
                    createListBuilder.add("ethernet");
                }
                if (networkCapabilities.hasTransport(4)) {
                    createListBuilder.add("vpn");
                }
                if (!networkCapabilities.hasCapability(16)) {
                    createListBuilder.add("not validated");
                }
                joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.build(createListBuilder), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (joinToString$default.length() == 0) {
                    joinToString$default = "other";
                }
            }
            obj3 = ResultCompat.constructor(joinToString$default);
        } catch (Throwable th4) {
            Result.Companion companion6 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th4));
        }
        append2.append((String) (ResultCompat.isFailure(obj3) ? "?" : obj3)).append('\n');
        sb.append("api: ").append(zm.a.a()).append('\n');
        sb.append("error: ").append(a(th)).append('\n');
        if (th instanceof un) {
            sb.append("attempts:\n");
            ArrayList arrayList = ((un) th).a;
            int size = arrayList.size();
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                vn vnVar = (vn) obj4;
                sb.append("  ").append(vnVar.a).append(" (").append(vnVar.c).append(" ms): ").append(vnVar.b.getClass().getSimpleName()).append(": ").append(vnVar.b.getMessage()).append('\n');
            }
        }
        if (th != null) {
            sb.append("stack:\n");
            String stackTraceString = Log.getStackTraceString(th);
            Iterator it = SequencesKt.take(StringsKt.lineSequence(stackTraceString), 40).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next()).append('\n');
            }
        }
        String sb2 = sb.toString();
        return sb2;
    }

    public static final boolean a(sf sfVar, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = sfVar.getSystemService("clipboard");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("TikTok You report", str));
            obj = ResultCompat.constructor(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (ResultCompat.isFailure(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static boolean a() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = Main.getApplicationContext().getSystemService("connectivity");
            obj = ResultCompat.constructor(Boolean.valueOf(((ConnectivityManager) systemService).getActiveNetwork() == null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (ResultCompat.isFailure(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
