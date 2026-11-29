package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xl$before$1 extends HookMethod {

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r10) {
        /*
            r9 = this;
            java.lang.String r0 = "zwPXjjeF1wonh2WIK1xvgP19IKY0gs8lkHlSADwMtTg="
            java.lang.String r1 = "ycgnC79TRoRy0ERM"
            java.lang.String r2 = "aes"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r1, r2)
            r0 = 0
            Z.xl r1 = Z.xl.a     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r3 = r10.args     // Catch: java.lang.Throwable -> L83
            r3 = r3[r0]     // Catch: java.lang.Throwable -> L83
            boolean r4 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L83
            r5 = 0
            if (r4 == 0) goto L18
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L83
            goto L19
        L18:
            r3 = r5
        L19:
            if (r3 == 0) goto L7c
            Z.ac r4 = Z.ac.a     // Catch: java.lang.Throwable -> L83
            r4.getClass()     // Catch: java.lang.Throwable -> L83
            boolean r4 = Z.ac.h()     // Catch: java.lang.Throwable -> L83
            if (r4 != 0) goto L27
            goto L7c
        L27:
            java.lang.String r4 = "YCi8Duyui3fLqtuIs/wof1O9ksuIlXsbgEOcIHnbv6k="
            java.lang.String r6 = "MVXlZ6iasU22w9Ih"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r6, r2)     // Catch: java.lang.Throwable -> L83
            r6 = 2
            boolean r4 = ni.shikatu.kotlin.text.StringsKt.startsWith$default(r3, r4, r0, r6, r5)     // Catch: java.lang.Throwable -> L83
            r6 = 1
            if (r4 != 0) goto L5c
            java.lang.String r4 = "3Wk7TEb5ri1fFJppsslJAcjz1Ad8klv1XjIdwx8Fpi0="
            java.lang.String r7 = "c2eybILC31y49IJp"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r7, r2)     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r7 = r10.args     // Catch: java.lang.Throwable -> L83
            r7 = r7[r6]     // Catch: java.lang.Throwable -> L83
            boolean r8 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> L83
            if (r8 == 0) goto L4a
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Throwable -> L83
            goto L4b
        L4a:
            r7 = r5
        L4b:
            if (r7 == 0) goto L52
            java.lang.Object r4 = r7.opt(r4)     // Catch: java.lang.Throwable -> L83
            goto L53
        L52:
            r4 = r5
        L53:
            boolean r1 = Z.xl.b(r1, r4)     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L5a
            goto L5c
        L5a:
            r6 = r0
            goto L5d
        L5c:
        L5d:
            if (r6 == 0) goto L7d
            java.util.Set r1 = Z.xl.h     // Catch: java.lang.Throwable -> L83
            boolean r1 = r1.add(r3)     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L7d
            java.lang.String r1 = "y+GUwvRabrAHXnqjdAwZ6//Q1aOHg+n15t0YeIdm7OB091gEUEftkHAQb1hvAvON1HHSy/TmWRcUZrYzEtW3lw=="
            java.lang.String r4 = "6Hw74lNhu76hEGh3"
            java.lang.String r1 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r4, r2)     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = Z.g7.a(r1, r3)     // Catch: java.lang.Throwable -> L83
            r3 = 4
            Z.g7.a(r3, r1, r5)     // Catch: java.lang.Throwable -> L83
            goto L7d
        L7c:
            r6 = r0
        L7d:
            if (r6 == 0) goto L82
            r10.setResult(r5)     // Catch: java.lang.Throwable -> L83
        L82:
            return
        L83:
            r1 = move-exception
            java.lang.reflect.Member r10 = r10.method
            java.lang.String r10 = r10.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "AW4r5Qlsa43rPAbRamZkT6JoPA65TsJDU2ThaI4YrXS68DhMR0AITXIZyvIxivWu"
            java.lang.String r5 = "pXDnvkp697h4Lnv4"
            java.lang.String r10 = Z.dm.a(r4, r5, r2, r3, r10)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r10 = Z.g7.a(r10, r0)
            r0 = 6
            Z.g7.a(r0, r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.xl$before$1.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
