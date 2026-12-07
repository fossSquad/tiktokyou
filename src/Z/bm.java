package Z;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import com.windukk.hook.HookBridge;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import android.text.Editable;
import java.util.ArrayList;
import java.util.Comparator;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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

    public static void a(Editable editable) {
        String text = editable.toString();
        ArrayList ranges = new ArrayList();
        String marker = "\u2063\u2064\u2063\u2064\u2063";
        int index = text.indexOf(marker);
        while (index >= 0) {
            ranges.add(new int[]{index, marker.length() + index});
            index = text.indexOf(marker, marker.length() + index);
        }
        String placeholder = "\ufdd0";
        index = text.indexOf(placeholder);
        while (index >= 0) {
            int end = index + 1;
            ranges.add(new int[]{index, end});
            index = text.indexOf(placeholder, end);
        }
        String open = "\u2063\u2063\u2064";
        String close = "\u2064\u2063\u2063";
        index = text.indexOf(open);
        while (index >= 0) {
            int closeAt = text.indexOf(close, open.length() + index);
            int end = closeAt >= 0 ? close.length() + closeAt : open.length() + index;
            ranges.add(new int[]{index, end});
            index = text.indexOf(open, end);
        }
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != '\ufffc') {
                continue;
            }
            int end = i + 1;
            boolean ours = true;
            for (ReplacementSpan span : (ReplacementSpan[]) editable.getSpans(i, end, ReplacementSpan.class)) {
                if (!(span instanceof w1)) {
                    ours = false;
                    break;
                }
            }
            if (!ours) {
                continue;
            }
            int start = (i > 0 && text.charAt(i - 1) == '\u00a0') ? i - 1 : i;
            ranges.add(new int[]{start, end});
        }
        if (ranges.isEmpty()) {
            return;
        }
        ranges.sort(new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((int[]) obj)[0], ((int[]) obj2)[0]);
            }
        });
        ArrayList merged = new ArrayList();
        int size = ranges.size();
        for (int i = 0; i < size; i++) {
            int[] range = (int[]) ranges.get(i);
            int[] last = merged.isEmpty() ? null : (int[]) merged.get(merged.size() - 1);
            if (last != null && range[0] <= last[1]) {
                last[1] = Math.max(last[1], range[1]);
            } else {
                merged.add(new int[]{range[0], range[1]});
            }
        }
        for (int i = merged.size() - 1; i >= 0; i--) {
            int[] range = (int[]) merged.get(i);
            editable.delete(range[0], range[1]);
        }
        for (w1 span : (w1[]) editable.getSpans(0, editable.length(), w1.class)) {
            editable.removeSpan(span);
        }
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
