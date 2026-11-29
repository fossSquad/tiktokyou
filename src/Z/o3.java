package Z;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Locale;
import java.util.Map;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class o3 {
    public final UrlModel a;
    public final String b;
    public final s4 c;
    public final dk d;
    public final zc e;
    public final ci f;
    public final long g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final l3 t;
    public final Map u;

    public o3(UrlModel urlModel, String str, s4 s4Var, dk dkVar, zc zcVar, ci ciVar, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, String str2, String str3, String str4, String str5, String str6, l3 l3Var, Map map) {
        this.a = urlModel;
        this.b = str;
        this.c = s4Var;
        this.d = dkVar;
        this.e = zcVar;
        this.f = ciVar;
        this.g = j;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.o = str2;
        this.p = str3;
        this.q = str4;
        this.r = str5;
        this.s = str6;
        this.t = l3Var;
        this.u = map;
    }

    public final String a() {
        String str;
        String str2;
        String lowerCase = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{this.p, this.q, this.o}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).toLowerCase(Locale.US);
        return (StringsKt.contains$default(lowerCase, "mp3", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "mpeg", false, 2, (Object) null) ? ".mp3" : ".m4a");
    }

    public final boolean b() {
        return this.f == ci.b;
    }

    public final boolean c() {
        return this.f == ci.c && this.t != null;
    }

    public final boolean d() {
        return this.d == dk.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return Intrinsics.areEqual(this.a, o3Var.a) && Intrinsics.areEqual(this.b, o3Var.b) && this.c == o3Var.c && this.d == o3Var.d && this.e == o3Var.e && this.f == o3Var.f && this.g == o3Var.g && this.h == o3Var.h && this.i == o3Var.i && this.j == o3Var.j && this.k == o3Var.k && this.l == o3Var.l && this.m == o3Var.m && this.n == o3Var.n && Intrinsics.areEqual(this.o, o3Var.o) && Intrinsics.areEqual(this.p, o3Var.p) && Intrinsics.areEqual(this.q, o3Var.q) && Intrinsics.areEqual(this.r, o3Var.r) && Intrinsics.areEqual(this.s, o3Var.s) && Intrinsics.areEqual(this.t, o3Var.t) && Intrinsics.areEqual(this.u, o3Var.u);
    }

    public final int hashCode() {
        int hashCode = (Integer.hashCode(this.n) + ((Integer.hashCode(this.m) + ((Integer.hashCode(this.l) + ((Integer.hashCode(this.k) + ((Integer.hashCode(this.j) + ((Integer.hashCode(this.i) + ((Integer.hashCode(this.h) + ((Long.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.o;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.p;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.q;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.r;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.s;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        l3 l3Var = this.t;
        return this.u.hashCode() + ((hashCode6 + (l3Var != null ? l3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        UrlModel urlModel = this.a;
        String str = this.b;
        s4 s4Var = this.c;
        dk dkVar = this.d;
        zc zcVar = this.e;
        ci ciVar = this.f;
        long j = this.g;
        int i = this.h;
        int i2 = this.i;
        int i3 = this.j;
        int i4 = this.k;
        int i5 = this.l;
        int i6 = this.m;
        int i7 = this.n;
        String str2 = this.o;
        String str3 = this.p;
        String str4 = this.q;
        String str5 = this.r;
        String str6 = this.s;
        l3 l3Var = this.t;
        return io.a("/gy2dd0yEo25mQcxr4zWnAbkUzNTYqMlrtyOtljSIAk=", "MYOpQJPWJYHkZmq6", "aes", io.a("pUSIsggTt/AWfr2nQz5fHcS6+BxZkdHlFu10Rf5aNAI=", "e7q7AkXjvLoxu3sE", "aes", io.a("y5PIonZ3JCKjK6GeHhl/6N4xvCQp2+rdvjlaqmp+KTY=", "xNa8xyWC5ue12iUu", "aes", io.a("oLcJvh0UyxP3I82Xk4jLnzC6HG4CsEJvuTqSeBoXUMQ=", "94CO7cfLASZk1M96", "aes", io.a("snPByV+fi83nThsoCDBQfSPIbticdL3nIosXQ+o0tdQ=", "3vEIbqpnR4UebFjJ", "aes", io.a("KyUVUpikqfbSTNW8Kesch0bxmWoMHgINKi+OCSbkcSo=", "X1wWLbwEw1GQ93Ud", "aes", new StringBuilder().append("DownloadChoice(urlModel=").append(urlModel), str).append(", sourceKind=").append(s4Var).append(", watermarkStatus=").append(dkVar).append(", originalStatus=").append(zcVar).append(", trackLayout=").append(ciVar).append(", size=").append(j).append(", bitRate=").append(i).append(", qualityType=").append(i2).append(", width=").append(i3).append(", height=").append(i4).append(", resolution=").append(i5).append(", qualityScore=").append(i6).append(", priority=").append(i7), str2), str3), str4), str5), str6).append(", dashSelection=").append(l3Var).append(", requestHeaders=").append(this.u).append(")").toString();
    }
}
