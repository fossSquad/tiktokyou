package Z;

import com.ss.android.ugc.aweme.comment.model.CommentStickerStruct;
import com.ss.android.ugc.aweme.comment.model.StickerUrlStruct;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;

public class v2 extends HookMethod {
    final  Field a;

    public v2(Field field) {
        this.a = field;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (hookMethodParam.hasThrowable()) {
            String decrypt = "Sticker click failed";
            Throwable throwable = hookMethodParam.getThrowable();
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), throwable);
        }
        z2.a.remove();
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws IllegalAccessException {
        String a;
        CommentStickerStruct commentStickerStruct = (CommentStickerStruct) this.a.get(hookMethodParam.thisObject);
        if (commentStickerStruct != null) {
            commentStickerStruct.getStickerType();
        }
        if (commentStickerStruct != null) {
            commentStickerStruct.getSetId();
        }
        ThreadLocal threadLocal = z2.a;
        String str = null;
        if (commentStickerStruct != null) {
            StickerUrlStruct animatedUrl = commentStickerStruct.getAnimatedUrl();
            if (animatedUrl == null) {
                a = null;
            } else {
                a = z2.a(animatedUrl.highResolutionUrl);
                if (a == null) {
                    a = z2.a(animatedUrl.midResolutionUrl);
                }
                if (a == null) {
                    a = z2.a(animatedUrl.lowResolutionUrl);
                }
            }
            if (a != null) {
                str = a;
            } else {
                StickerUrlStruct staticUrl = commentStickerStruct.getStaticUrl();
                if (staticUrl != null) {
                    str = z2.a(staticUrl.highResolutionUrl);
                    if (str == null) {
                        str = z2.a(staticUrl.midResolutionUrl);
                    }
                    if (str == null) {
                        str = z2.a(staticUrl.lowResolutionUrl);
                    }
                }
            }
        }
        threadLocal.set(new y2(commentStickerStruct, str));
    }
}
