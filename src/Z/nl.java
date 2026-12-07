package Z;

import com.windukk.hook.HookMethod;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class nl extends HookMethod {
    final  Class a;

    public nl(Class cls) {
        this.a = cls;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] args = hookMethodParam.args;
        if (args.length < 6 || !(args[4] instanceof String)) {
            return;
        }
        String text = (String) args[4];
        List structs = args[5] instanceof List ? (List) args[5] : null;
        User user = args[2] instanceof User ? (User) args[2] : null;
        Class structClass = this.a;
        int unused = ol.a;
        bf patched;
        if (TextUtils.isEmpty(text) || v1.a(text)) {
            patched = null;
        } else if (structs == null || structs.isEmpty()) {
            if (user == null) {
                patched = null;
            } else {
                String updated = v1.a(user.getUid(), text);
                patched = TextUtils.equals(text, updated) ? null : new bf(updated, (ArrayList) null);
            }
        } else {
            try {
                Constructor constructor = structClass.getDeclaredConstructor(Integer.class, Integer.class, String.class, Integer.class, String.class);
                constructor.setAccessible(true);
                StringBuilder builder = new StringBuilder(text);
                ArrayList rebuilt = new ArrayList(structs.size());
                int inserted = 0;
                boolean changed = false;
                for (Object struct : structs) {
                    if (struct == null) {
                        rebuilt.add(null);
                        continue;
                    }
                    Integer spanStart = (Integer) se.a(struct.getClass(), "spanStart").get(struct);
                    Integer spanEnd = (Integer) se.a(struct.getClass(), "spanEnd").get(struct);
                    String mentionUserId = (String) se.a(struct.getClass(), "mentionUserId").get(struct);
                    Integer mentionType = (Integer) se.a(struct.getClass(), "mentionType").get(struct);
                    String emojiId = (String) se.a(struct.getClass(), "emojiId").get(struct);
                    int start = spanStart != null ? Math.max(0, spanStart.intValue() + inserted) : 0;
                    int end = spanEnd != null ? Math.max(start, spanEnd.intValue() + inserted) : start;
                    x1 badge = v1.c(mentionUserId);
                    if (badge != null && end <= builder.length() && !ol.a(builder, end)) {
                        if (start < end) {
                            v1.a(builder.substring(start, end), badge);
                        }
                        String marker = "\ufdd0" + ("\u2063\u2063\u2064" + v1.a(badge) + "\u2064\u2063\u2063");
                        builder.insert(end, marker);
                        inserted += marker.length();
                        changed = true;
                    }
                    rebuilt.add(constructor.newInstance(spanStart != null ? Integer.valueOf(start) : null, spanEnd != null ? Integer.valueOf(end) : null, mentionUserId, mentionType, emojiId));
                }
                patched = changed ? new bf(builder.toString(), rebuilt) : null;
            } catch (Throwable th) {
                Object obj = g7.a;
                g7.a(6, String.valueOf("Failed to patch repost text"), th);
                patched = null;
            }
        }
        if (patched == null) {
            return;
        }
        Object[] target = hookMethodParam.args;
        target[4] = patched.a;
        if (patched.b != null) {
            target[5] = patched.b;
        }
    }
}
