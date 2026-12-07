package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.Map;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class SignatureFakerHooks extends HookMethod {

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj;
        if (re.c()) {
            Object obj2 = hookMethodParam.thisObject;
            if (obj2 instanceof TextView) {
                TextView textView = (TextView) obj2;
                Object[] objArr = hookMethodParam.args;
                if (objArr.length != 0) {
                    Object obj3 = objArr[0];
                    if (obj3 instanceof CharSequence) {
                        CharSequence charSequence = (CharSequence) obj3;
                        if (TextUtils.isEmpty(charSequence)) {
                            obj = charSequence;
                        } else {
                            if (charSequence instanceof Spanned) {
                                Spanned spanned = (Spanned) charSequence;
                                if (((qe[]) spanned.getSpans(0, spanned.length(), qe.class)).length > 0) {
                                    obj = charSequence;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                            spannableStringBuilder.setSpan(new qe(), 0, spannableStringBuilder.length(), 33);
                            obj = spannableStringBuilder;
                        }
                        if (obj != charSequence) {
                            hookMethodParam.args[0] = obj;
                        }
                        Map map = re.b;
                        if (map.containsKey(textView)) {
                            return;
                        }
                        map.put(textView, Boolean.TRUE);
                        textView.post(new oe(textView));
                    }
                }
            }
        }
    }
}
