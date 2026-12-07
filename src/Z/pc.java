package Z;

import com.ss.android.ugc.profile.business.ur.ui.ProfileEditActivity;
import com.ss.android.ugc.profile.business.ur.ui.ProfileEditNicknameFragment;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Member;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class pc {
    public static final HookMethod a = new lc();
    public static final HookMethod b = new mc();
    public static final HookMethod c = new nc();
    public static final HookMethod d = new oc();

    public static void a() {
        String decrypt = "onCreate";
        HookMethod hookMethod = a;
        a(ProfileEditNicknameFragment.class, decrypt, hookMethod);
        a(ProfileEditNicknameFragment.class, "onCreateView", hookMethod);
        a(ProfileEditNicknameFragment.class, "onResume", hookMethod);
        String decrypt2 = "onPause";
        HookMethod hookMethod2 = b;
        a(ProfileEditNicknameFragment.class, decrypt2, hookMethod2);
        a(ProfileEditNicknameFragment.class, "onDestroyView", hookMethod2);
        a(ProfileEditNicknameFragment.class, "onDestroy", hookMethod2);
        a(ProfileEditNicknameFragment.class, ja.a.c[0], c);
        a(ProfileEditNicknameFragment.class, ja.b.c[0], d);
        a(ProfileEditActivity.class, "onDestroy", hookMethod2);
    }

    public static void a(Class cls, String str, HookMethod hookMethod) {
        try {
            HookBridge.hookAllMethods(cls, str, hookMethod);
        } catch (Throwable th) {
            String decrypt = "Exception during nickname disabler";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(boolean z, HookMethod.HookMethodParam hookMethodParam) {
        String str;
        String str2;
        Member member;
        if (hookMethodParam == null || (member = hookMethodParam.method) == null) {
        } else {
            member.getName();
        }
        if (v1.z.getAndSet(z ? 1 : 0) != (z ? 1 : 0)) {
        }
    }
}
