package Z;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.widget.EditText;
import android.widget.TextView;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class g1 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        CharSequence charSequence;
        Object[] objArr = hookMethodParam.args;
        if (objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof CharSequence) {
                CharSequence charSequence2 = (CharSequence) obj;
                Object obj2 = hookMethodParam.thisObject;
                if (obj2 instanceof EditText) {
                    EditText editText = (EditText) obj2;
                    if (bm.a.put(editText, Boolean.TRUE) == null) {
                        editText.addTextChangedListener(new am());
                    }
                    if (bm.a(charSequence2)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                        bm.a((Editable) spannableStringBuilder);
                        charSequence = spannableStringBuilder;
                    } else {
                        charSequence = charSequence2;
                    }
                    if (charSequence != charSequence2) {
                        hookMethodParam.args[0] = charSequence;
                        return;
                    }
                    return;
                }
                CharSequence a = v1.a((TextView) obj2, charSequence2);
                if (a != charSequence2) {
                    hookMethodParam.args[0] = a;
                }
            }
        }
    }
}
