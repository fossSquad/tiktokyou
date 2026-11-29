package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xl$before$6 extends HookMethod {

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r7) {
        /*
            r6 = this;
            java.lang.String r0 = "SqrYYlrCAn151GDA+u4gEcQdU7BO6lLNKr4t1sKH9ys="
            java.lang.String r1 = "Qe1ssSrSxlOFEprg"
            java.lang.String r2 = "aes"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r1, r2)
            r0 = 0
            Z.ac r1 = Z.ac.a     // Catch: java.lang.Throwable -> La3
            r1.getClass()     // Catch: java.lang.Throwable -> La3
            Z.bc r1 = Z.ac.c     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto L19
            boolean r1 = r1.K     // Catch: java.lang.Throwable -> La3
            r3 = 1
            if (r1 != r3) goto L19
            goto L1a
        L19:
            r3 = r0
        L1a:
            if (r3 == 0) goto La2
            java.lang.Object[] r1 = r7.args     // Catch: java.lang.Throwable -> La3
            r1 = r1[r0]     // Catch: java.lang.Throwable -> La3
            if (r1 != 0) goto L24
            goto La2
        L24:
            java.lang.reflect.Field r3 = Z.xl.e     // Catch: java.lang.Throwable -> La3
            r4 = 0
            if (r3 != 0) goto L31
            java.lang.String r3 = "OXkON6zsrm/7+40c/wcvs90gX2otU4Kk1sxNAG2g9Ts="
            java.lang.String r5 = "h8ZUDcuJsFfqOluy"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r5, r2)     // Catch: java.lang.Throwable -> La3
            r3 = r4
        L31:
            java.lang.Object r1 = r3.get(r1)     // Catch: java.lang.Throwable -> La3
            if (r1 != 0) goto L39
            goto La2
        L39:
            java.lang.reflect.Field r3 = Z.xl.f     // Catch: java.lang.Throwable -> La3
            if (r3 != 0) goto L45
            java.lang.String r3 = "eQC7GuppK6bajM1hPFOSRUS9qcR4mLHKeDwJz8gZJCY="
            java.lang.String r5 = "VoCJxiWtBMtQxbyB"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r5, r2)     // Catch: java.lang.Throwable -> La3
            r3 = r4
        L45:
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L58
            Z.bc r1 = Z.ac.c     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto La2
            boolean r3 = r1.K     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto La2
            boolean r1 = r1.M     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto La2
            goto L98
        L58:
            java.util.List r3 = Z.xl.g     // Catch: java.lang.Throwable -> La3
            if (r3 != 0) goto L64
            java.lang.String r3 = "GmRuDrtUO7F5hmA2L7tsxcjytyL/qwf47gXfJBefENg="
            java.lang.String r5 = "NIGG6JgwRRgoeeMv"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r5, r2)     // Catch: java.lang.Throwable -> La3
            goto L65
        L64:
            r4 = r3
        L65:
            boolean r3 = r4 instanceof java.util.Collection     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L71
            boolean r3 = r4.isEmpty()     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L71
            goto La2
        L71:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> La3
        L75:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> La3
            if (r4 == 0) goto La2
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> La3
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4     // Catch: java.lang.Throwable -> La3
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> La3
            if (r4 == 0) goto L75
            Z.ac r1 = Z.ac.a     // Catch: java.lang.Throwable -> La3
            r1.getClass()     // Catch: java.lang.Throwable -> La3
            Z.bc r1 = Z.ac.c     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto La2
            boolean r3 = r1.K     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto La2
            boolean r1 = r1.N     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto La2
        L98:
        L99:
            r3 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> La3
            r7.setResult(r1)     // Catch: java.lang.Throwable -> La3
        La2:
            return
        La3:
            r1 = move-exception
            java.lang.reflect.Member r7 = r7.method
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "7T7MHMJDX6ezkUciyEA3A9xB0+Cr7/CEi/UYuzFEEl3aT7mW8edzGd5h27mHfBi3"
            java.lang.String r5 = "hIGT4cU6iivu0SQn"
            java.lang.String r7 = Z.dm.a(r4, r5, r2, r3, r7)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r7 = Z.g7.a(r7, r0)
            r0 = 6
            Z.g7.a(r0, r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.xl$before$6.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
