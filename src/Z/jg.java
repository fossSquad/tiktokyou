package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class jg extends HookMethod {

    public void afterHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r8) {
        /*
            r7 = this;
            java.lang.Object[] r0 = r8.args     // Catch: java.lang.Throwable -> L69
            r1 = 0
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L69
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto La
            return
        La:
            java.util.Map r1 = Z.kg.a     // Catch: java.lang.Throwable -> L69
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()     // Catch: java.lang.Throwable -> L69
            r1 = 0
            if (r0 != 0) goto L15
            goto L1b
        L15:
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L1d
        L1b:
            r3 = r1
            goto L21
        L1d:
            long r3 = r0.getShareCount()     // Catch: java.lang.Throwable -> L69
        L21:
            r5 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L30
            long r0 = java.lang.Math.max(r1, r3)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = java.lang.Long.toString(r0)     // Catch: java.lang.Throwable -> L69
            goto L53
        L30:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L3e
            java.lang.String r0 = "K"
            java.lang.String r0 = Z.kg.a(r3, r5, r0)     // Catch: java.lang.Throwable -> L69
            goto L53
        L3e:
            r5 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 >= 0) goto L4c
            java.lang.String r2 = "M"
            java.lang.String r0 = Z.kg.a(r3, r0, r2)     // Catch: java.lang.Throwable -> L69
            goto L53
        L4c:
            java.lang.String r0 = "B"
            java.lang.String r0 = Z.kg.a(r3, r5, r0)     // Catch: java.lang.Throwable -> L69
        L53:
            java.util.Map r1 = Z.kg.d     // Catch: java.lang.Throwable -> L69
            java.lang.Object r2 = r8.thisObject     // Catch: java.lang.Throwable -> L69
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L69
            java.util.Map r1 = Z.kg.b     // Catch: java.lang.Throwable -> L69
            java.lang.Object r8 = r8.thisObject     // Catch: java.lang.Throwable -> L69
            java.lang.Object r8 = r1.get(r8)     // Catch: java.lang.Throwable -> L69
            android.widget.TextView r8 = (android.widget.TextView) r8     // Catch: java.lang.Throwable -> L69
            Z.kg.b(r8, r0)     // Catch: java.lang.Throwable -> L69
            return
        L69:
            r8 = move-exception
            java.lang.String r0 = "DOSVdzWhrL6qjqzq"
            java.lang.String r1 = "aes"
            java.lang.String r2 = "nv1hDb1MdP79hU4F6IaQ7FRwECugo1tlL4hWzCvVtodE0T9tVLa45SwXnipkvlfw"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r0, r1)
            java.lang.Object r1 = Z.g7.a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1 = 6
            Z.g7.a(r1, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.jg.afterHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
