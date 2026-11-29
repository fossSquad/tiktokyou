package com.windukk.mod.hooks.commentsticker;

import Z.y2;
import Z.z2;
import android.content.Context;
import com.ss.android.ugc.aweme.comment.model.CommentStickerStruct;
import com.ss.android.ugc.aweme.im.common.model.StickerImage;
import com.ss.android.ugc.aweme.im.common.model.StickerItem;
import com.ss.android.ugc.aweme.im.message.template.card.StickerTemplate;
import com.ss.android.ugc.aweme.im.message.template.component.BaseRequestComponent;
import com.ss.android.ugc.aweme.im.message.template.component.IconTypeComponent;
import com.ss.android.ugc.aweme.im.message.template.component.ImageComponent;
import com.ss.android.ugc.aweme.im.message.template.component.QueryDataComponent;
import com.ss.android.ugc.aweme.im.message.template.component.ResolutionComponent;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class b extends HookMethod {
    final  Constructor a;

    public b(Constructor constructor) {
        this.a = constructor;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws ReflectiveOperationException {
        int i;
        List list;
        List list2;
        y2 y2Var = (y2) z2.a.get();
        if (y2Var != null) {
            if (y2Var.a != null && !hookMethodParam.hasThrowable()) {
                if (hookMethodParam.getResult() == null) {
                    Object[] objArr = hookMethodParam.args;
                    Object obj = objArr[0];
                    if (obj instanceof Context) {
                        Context context = (Context) obj;
                        Object obj2 = objArr[1];
                        if (obj2 instanceof StickerItem) {
                            StickerItem stickerItem = (StickerItem) obj2;
                            StickerTemplate a = z2.a(context, stickerItem);
                            if (a != null) {
                                hookMethodParam.setResult(a);
                                y2Var.a.getStickerType();
                                return;
                            }
                            String str = y2Var.b;
                            if (str == null) {
                                StickerImage currentImage = stickerItem.currentImage();
                                if (currentImage != null && (list2 = currentImage.urlList) != null) {
                                    for (Object obj3 : list2) {
                                        if (obj3 instanceof String) {
                                            String str2 = (String) obj3;
                                            if (str2.startsWith("https://") || str2.startsWith("http://")) {
                                                str = str2;
                                                break;
                                            }
                                        }
                                    }
                                }
                                str = null;
                            }
                            if (str == null) {
                                StickerImage currentThumbnail = stickerItem.currentThumbnail();
                                if (currentThumbnail != null && (list = currentThumbnail.urlList) != null) {
                                    for (Object obj4 : list) {
                                        if (obj4 instanceof String) {
                                            String str3 = (String) obj4;
                                            if (str3.startsWith("https://") || str3.startsWith("http://")) {
                                                str = str3;
                                                break;
                                            }
                                        }
                                    }
                                }
                                str = null;
                            }
                            if (str != null) {
                                Constructor constructor = this.a;
                                CommentStickerStruct commentStickerStruct = y2Var.a;
                                String id = commentStickerStruct.getId();
                                ImageComponent imageComponent = new ImageComponent(Collections.singletonList(str), id, commentStickerStruct.getName(), (ResolutionComponent) null, (String) null, (IconTypeComponent) null);
                                HashMap hashMap = new HashMap();
                                if (id != null) {
                                    hashMap.put("a:sticker_id", id);
                                }
                                Integer stickerType = commentStickerStruct.getStickerType();
                                if (stickerType != null) {
                                    hashMap.put("a:sticker_type", stickerType.toString());
                                }
                                Long setId = commentStickerStruct.getSetId();
                                if (setId != null) {
                                    hashMap.put("a:sticker_set_id", setId.toString());
                                }
                                Long creatorUid = commentStickerStruct.getCreatorUid();
                                if (creatorUid == null) {
                                    i = 0;
                                } else {
                                    i = 0;
                                    hashMap.put("a:sticker_creator_user_id", creatorUid.toString());
                                }
                                BaseRequestComponent baseRequestComponent = new BaseRequestComponent(new QueryDataComponent(id, hashMap));
                                Method method = commentStickerStruct.getClass().getMethod("getSourceStickerSetId", null);
                                method.setAccessible(true);
                                Long l = (Long) method.invoke(commentStickerStruct, null);
                                Integer num = stickerItem.stickerVariant;
                                hookMethodParam.setResult((StickerTemplate) constructor.newInstance(imageComponent, null, null, null, Integer.valueOf(i), Integer.valueOf(num != null ? num.intValue() : i), null, null, stickerItem.blockedActions, Long.valueOf(l == null ? 0L : l.longValue()), Long.valueOf(setId != null ? setId.longValue() : 0L), null, null, baseRequestComponent, null, null, null, null));
                                y2Var.a.getStickerType();
                            }
                        }
                    }
                }
            }
        }
    }
}
