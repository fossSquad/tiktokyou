package Z;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import com.windukk.hook.HookBridge;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

public abstract class bm {
    public static final Map a = Collections.synchronizedMap(new WeakHashMap());

    public static boolean a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char charAt = charSequence.charAt(i);
            if (charAt == 8291 || charAt == 8292 || charAt == 64976) {
                return true;
            }
            if (charAt == 65532) {
                if (charSequence instanceof Spanned) {
                    for (ReplacementSpan replacementSpan : (ReplacementSpan[]) ((Spanned) charSequence).getSpans(i, i + 1, ReplacementSpan.class)) {
                        if (!(replacementSpan instanceof w1)) {
                            break;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void a(android.text.Editable r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.bm.a(android.text.Editable):void");
    }

    public static void a() {
        try {
            Class a2 = com.windukk.mod.f0.a.a();
            zl zlVar = new zl();
            HookBridge.hookAllConstructors(a2, zlVar);
            HookBridge.hookAllMethods(a2, com.windukk.mod.f0.b.c[0], zlVar);
            HookBridge.hookAllMethods(a2, com.windukk.mod.f0.c.c[0], zlVar);
            a2.getName();
        } catch (Throwable th) {
            String decrypt = "Mention sticker badge strip hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
