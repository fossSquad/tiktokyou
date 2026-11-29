package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class t1 extends HookMethod {
    final  int a;

    public t1(int i) {
        this.a = i;
    }

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r6) {
        /*
            r5 = this;
            int r0 = r5.a
            java.lang.String r1 = Z.v1.b
            java.lang.Object[] r1 = r6.args
            int r2 = r1.length
            if (r2 <= r0) goto L4a
            r1 = r1[r0]
            boolean r2 = r1 instanceof java.lang.CharSequence
            if (r2 == 0) goto L4a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r2 = r6.thisObject
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L1a
            goto L31
        L1a:
            Z.ae r2 = Z.v1.a(r2)
            if (r2 != 0) goto L21
            goto L31
        L21:
            java.lang.String r3 = r1.toString()
            java.lang.String r2 = r2.a
            java.lang.String r2 = Z.v1.a(r2, r3)
            boolean r4 = android.text.TextUtils.equals(r2, r3)
            if (r4 == 0) goto L33
        L31:
            r2 = r1
            goto L44
        L33:
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>(r1)
            int r3 = r3.length()
            java.lang.String r2 = r2.substring(r3)
            android.text.SpannableStringBuilder r2 = r4.append(r2)
        L44:
            if (r2 == r1) goto L4a
            java.lang.Object[] r6 = r6.args
            r6[r0] = r2
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.t1.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
