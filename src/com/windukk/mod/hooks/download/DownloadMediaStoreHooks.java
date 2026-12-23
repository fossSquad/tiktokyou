package com.windukk.mod.hooks.download;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Map;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class DownloadMediaStoreHooks {
    public final UrlModel a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final Map f;

    public DownloadMediaStoreHooks(UrlModel urlModel, String str, String str2, String str3, int i, Map map) {
        this.a = urlModel;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadMediaStoreHooks)) {
            return false;
        }
        DownloadMediaStoreHooks m3Var = (DownloadMediaStoreHooks) obj;
        return Intrinsics.areEqual(this.a, m3Var.a) && Intrinsics.areEqual(this.b, m3Var.b) && Intrinsics.areEqual(this.c, m3Var.c) && Intrinsics.areEqual(this.d, m3Var.d) && this.e == m3Var.e && Intrinsics.areEqual(this.f, m3Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return this.f.hashCode() + ((Integer.hashCode(this.e) + ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        UrlModel urlModel = this.a;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        int i = this.e;
        return qp.a("mHs1HDSXpbVeWm8ZaB3yDlydlpG0bem+CZKg25Rct+o=", "uFs5vqDQ1948GXf4", "aes", qp.a("p7mruHgX2ODYhcqtm5YcQ+JXDuCLC4mdY33Xt0pcy3w=", "nC4qDx3fzZBcUMCj", "aes", qp.a("64nKjP5qAmvzft5qEhAFwkqUQs+r+zjWQklbSnr5EzQ=", "JWjRPXhZNTBFnghV", "aes", new StringBuilder().append("DashTrack(urlModel=").append(urlModel), str), str2), str3).append(", bitRate=").append(i).append(", requestHeaders=").append(this.f).append(")").toString();
    }
}
