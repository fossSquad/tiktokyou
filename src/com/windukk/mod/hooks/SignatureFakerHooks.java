package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class SignatureFakerHooks extends HookMethod {

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r8) {
        /*
            r7 = this;
            boolean r0 = Z.re.c()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r8.thisObject
            boolean r1 = r0 instanceof android.widget.TextView
            if (r1 == 0) goto L6a
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.Object[] r1 = r8.args
            int r2 = r1.length
            if (r2 == 0) goto L6a
            r2 = 0
            r1 = r1[r2]
            boolean r3 = r1 instanceof java.lang.CharSequence
            if (r3 == 0) goto L6a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L4d
            boolean r3 = r1 instanceof android.text.Spanned
            if (r3 == 0) goto L39
            r3 = r1
            android.text.Spanned r3 = (android.text.Spanned) r3
            int r4 = r3.length()
            java.lang.Class<Z.qe> r5 = Z.qe.class
            java.lang.Object[] r3 = r3.getSpans(r2, r4, r5)
            Z.qe[] r3 = (Z.qe[]) r3
            int r3 = r3.length
            if (r3 <= 0) goto L39
            goto L4d
        L39:
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            r3.<init>(r1)
            Z.qe r4 = new Z.qe
            r4.<init>()
            int r5 = r3.length()
            r6 = 33
            r3.setSpan(r4, r2, r5, r6)
            goto L4e
        L4d:
            r3 = r1
        L4e:
            if (r3 == r1) goto L54
            java.lang.Object[] r8 = r8.args
            r8[r2] = r3
        L54:
            java.util.Map r8 = Z.re.b
            boolean r1 = r8.containsKey(r0)
            if (r1 == 0) goto L5d
            goto L6a
        L5d:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r8.put(r0, r1)
            Z.oe r8 = new Z.oe
            r8.<init>(r0)
            r0.post(r8)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.me.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
