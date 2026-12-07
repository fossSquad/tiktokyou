package Z;

import com.windukk.hook.HookMethod;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class gl extends HookMethod {

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj = hookMethodParam.thisObject;
        if (!(obj instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) obj;
        Pattern patternInit = il.a;
        try {
            CharSequence text = textView.getText();
            if (!(text instanceof Spannable) || text.length() < 4) {
                return;
            }
            int length = text.length();
            boolean hasColon = false;
            for (int i = 0; i < length; i++) {
                if (text.charAt(i) == ':') {
                    hasColon = true;
                    break;
                }
            }
            if (!hasColon) {
                return;
            }
            Spannable spannable = (Spannable) text;
            for (hl old : (hl[]) spannable.getSpans(0, spannable.length(), hl.class)) {
                spannable.removeSpan(old);
            }
            long durationMs = 0;
            try {
                Method playerGetter = il.c;
                Object player = playerGetter != null ? playerGetter.invoke(null, (Object[]) null) : null;
                if (player != null) {
                    Object duration = com.windukk.mod.t.d.a(player.getClass(), new Class[0]).invoke(player, (Object[]) null);
                    if (duration instanceof Number) {
                        durationMs = ((Number) duration).longValue();
                    }
                }
            } catch (Throwable ignored) {
                durationMs = 0;
            }
            int position = 0;
            Method positionGetter = il.b;
            if (positionGetter != null) {
                try {
                    Object value = positionGetter.invoke(textView, (Object[]) null);
                    if (value instanceof Integer) {
                        position = ((Integer) value).intValue();
                    }
                } catch (Throwable ignored) {
                }
            }
            Matcher matcher = il.a.matcher(spannable);
            while (matcher.find()) {
                String hours = matcher.group(1);
                long minutes = Long.parseLong(matcher.group(2));
                long seconds = Long.parseLong(matcher.group(3));
                long total;
                if (hours == null) {
                    total = minutes * 60 + seconds;
                } else if (minutes > 59) {
                    total = -1;
                } else {
                    total = Long.parseLong(hours) * 3600 + minutes * 60 + seconds;
                }
                if (total < 0) {
                    continue;
                }
                if (durationMs > 0 && total * 1000 >= durationMs) {
                    continue;
                }
                if (((ClickableSpan[]) spannable.getSpans(matcher.start(), matcher.end(), ClickableSpan.class)).length > 0) {
                    continue;
                }
                spannable.setSpan(new hl(total, position), matcher.start(), matcher.end(), 33);
            }
        } catch (Throwable th) {
            g7.a(6, "Comment timestamp span error", th);
        }
    }
}
