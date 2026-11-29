package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$2", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qd$before$2 extends HookMethod {

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r9) {
        /*
            r8 = this;
            java.lang.String r0 = "R1YtI42+SzKT7vlP0L3Msu//nuUvytkw0wOr4etBbWI="
            java.lang.String r1 = "3pPUbMVgxNBBGViM"
            java.lang.String r2 = "aes"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r1, r2)
            r0 = 0
            java.lang.Object[] r1 = r9.args     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r3 = "NSZPPOWDpyuh8WyY2kYp+Gk7sBlsn5XeEoul4asTHaE="
            java.lang.String r4 = "GPf1VM7kOehOVlmj"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r1 = ni.shikatu.kotlin.collections.ArraysKt.getOrNull(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            boolean r3 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> Lb0
            r4 = 0
            if (r3 == 0) goto L1f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lb0
            goto L20
        L1f:
            r1 = r4
        L20:
            java.lang.Object[] r3 = r9.args     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r5 = "NCfePRK91OVSM/ZUfvfiigULlHtmlTgeyLzZyiUraPg="
            java.lang.String r6 = "lCkrBeZJkrb1IDGL"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r2)     // Catch: java.lang.Throwable -> Lb0
            r5 = 1
            java.lang.Object r3 = ni.shikatu.kotlin.collections.ArraysKt.getOrNull(r3, r5)     // Catch: java.lang.Throwable -> Lb0
            boolean r5 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> Lb0
            if (r5 == 0) goto L35
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Lb0
            goto L36
        L35:
            r3 = r4
        L36:
            java.lang.reflect.Field r5 = Z.qd.n     // Catch: java.lang.Throwable -> Lb0
            if (r5 != 0) goto L42
            java.lang.String r5 = "IKsYrNsDZXkdGla56KZLmVI2scKvCGm/ov9Nu5BE1Y3v0fKHGnfXQZPOmJViFBza"
            java.lang.String r6 = "HRu6a8LuEnoNMhyP"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r2)     // Catch: java.lang.Throwable -> Lb0
            r5 = r4
        L42:
            java.lang.Object r6 = r9.thisObject     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> Lb0
            if (r5 == 0) goto L8b
            if (r1 == 0) goto L62
            int r6 = r1.length()     // Catch: java.lang.Throwable -> Lb0
            if (r6 != 0) goto L53
            goto L62
        L53:
            java.lang.reflect.Field r6 = Z.qd.o     // Catch: java.lang.Throwable -> Lb0
            if (r6 != 0) goto L5f
            java.lang.String r6 = "FPZ23MT9RiljxFK1ntIe9HtpakRv1zjP7CxrvTOkotwW23XxCqsFgyI1KPUadeZP"
            java.lang.String r7 = "JbVfcPEJWWRdvkXq"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r2)     // Catch: java.lang.Throwable -> Lb0
            r6 = r4
        L5f:
            r6.set(r5, r1)     // Catch: java.lang.Throwable -> Lb0
        L62:
            if (r3 == 0) goto L7a
            int r6 = r3.length()     // Catch: java.lang.Throwable -> Lb0
            if (r6 != 0) goto L6b
            goto L7a
        L6b:
            java.lang.reflect.Field r6 = Z.qd.p     // Catch: java.lang.Throwable -> Lb0
            if (r6 != 0) goto L77
            java.lang.String r6 = "voZEMFSbX3tXRk2jF/WCZ+29nkfa0ddYV3ZrloDz2xlcxzdxjLD8Akh7GdfPwbM2"
            java.lang.String r7 = "Ub0M7w5rxv4d83Wr"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r2)     // Catch: java.lang.Throwable -> Lb0
            r6 = r4
        L77:
            r6.set(r5, r3)     // Catch: java.lang.Throwable -> Lb0
        L7a:
            boolean r5 = Z.qd.a(r5, r1, r3)     // Catch: java.lang.Throwable -> Lb0
            if (r5 == 0) goto L8b
            java.lang.String r1 = "zQPCRFxFAddhCnHRGHtjLE0FzUvMbhFjNCD6KC+zRVY8GvvF7komss3QaHz08u011HF7fC/ruYLCr4rK0TO0Pw=="
            java.lang.String r3 = "tDRwOEZSYbjymNRB"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r3, r2)     // Catch: java.lang.Throwable -> Lb0
            r9.setResult(r4)     // Catch: java.lang.Throwable -> Lb0
            return
        L8b:
            if (r1 == 0) goto Laf
            int r5 = r1.length()     // Catch: java.lang.Throwable -> Lb0
            if (r5 != 0) goto L94
            goto Laf
        L94:
            if (r3 == 0) goto Laf
            int r5 = r3.length()     // Catch: java.lang.Throwable -> Lb0
            if (r5 != 0) goto L9d
            goto Laf
        L9d:
            Z.qd r5 = Z.qd.a     // Catch: java.lang.Throwable -> Lb0
            boolean r1 = Z.qd.a(r1, r3)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto Laf
            java.lang.String r1 = "owWriEKuvLEATsmt6thMosnpQt88p6lrv7O9ck6ieC/f6ONSD4C2Ep2G7FaNJPyCaKIQQeWvySJI8Un97nfJA7p8QRMBqjoFyHscZSveHb0="
            java.lang.String r3 = "GY4p3r0E137AGOEa"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r3, r2)     // Catch: java.lang.Throwable -> Lb0
            r9.setResult(r4)     // Catch: java.lang.Throwable -> Lb0
        Laf:
            return
        Lb0:
            r1 = move-exception
            java.lang.reflect.Member r9 = r9.method
            java.lang.String r9 = r9.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "dM+cXWaymUEPFApFGlW78kJUCydC8PyWgqXaRQzMnop7NKpiARW1Cmp6cJhFZSKh"
            java.lang.String r5 = "fABRudL3K9Figp3W"
            java.lang.String r9 = Z.dm.a(r4, r5, r2, r3, r9)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r9 = Z.g7.a(r9, r0)
            r0 = 6
            Z.g7.a(r0, r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.qd$before$2.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
