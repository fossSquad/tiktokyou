package Z;

import com.windukk.hook.HookMethod;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class t1 extends HookMethod {
    final  int a;

    public t1(int i) {
        this.a = i;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        CharSequence charSequenceAppend;
        ae aeVarA;
        int i = this.a;
        String str = v1.b;
        Object[] objArr = hookMethodParam.args;
        if (objArr.length > i) {
            Object obj = objArr[i];
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                Object obj2 = hookMethodParam.thisObject;
                if (TextUtils.isEmpty(charSequence) || (aeVarA = v1.a(obj2)) == null) {
                    charSequenceAppend = charSequence;
                } else {
                    String string = charSequence.toString();
                    String strA = v1.a(aeVarA.a, string);
                    if (TextUtils.equals(strA, string)) {
                        charSequenceAppend = charSequence;
                    } else {
                        charSequenceAppend = new SpannableStringBuilder(charSequence).append((CharSequence) strA.substring(string.length()));
                    }
                }
                if (charSequenceAppend != charSequence) {
                    hookMethodParam.args[i] = charSequenceAppend;
                }
            }
        }
    }
}
