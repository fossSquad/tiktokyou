package Z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.ies.foundation.activity.BaseActivity;
import com.windukk.stable.ResourceOverlay;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class we {
    public static Bitmap a(Context context, String str) {
        try {
            InputStream open = ResourceOverlay.open(context, str);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (IOException e) {
            return null;
        }
    }

    public static Drawable a(BaseActivity baseActivity, te teVar, int i) {
        String str;
        if (teVar == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(Color.parseColor("#444444"));
            gradientDrawable.setSize(i, i);
            return gradientDrawable;
        }
        String str2 = teVar.d;
        Bitmap bitmap = null;
        Bitmap a = af$$ExternalSyntheticBackport0.m(str2) ? null : a(baseActivity, "mod_icons/flags_new/ic_flag_" + str2.toLowerCase(Locale.ROOT) + ".png");
        if (a != null) {
            bitmap = a;
        } else {
            String str3 = teVar.b;
            if (!af$$ExternalSyntheticBackport0.m(str3)) {
                switch (str3.hashCode()) {
                    case -1990164040:
                        if (str3.equals("region_usa")) {
                            str = "ic_flag_usa";
                            break;
                        }
                        str = null;
                        break;
                    case -1394777067:
                        if (str3.equals("region_poland")) {
                            str = "ic_flag_poland";
                            break;
                        }
                        str = null;
                        break;
                    case -1302302896:
                        if (str3.equals("region_egypt")) {
                            str = "ic_flag_egypt";
                            break;
                        }
                        str = null;
                        break;
                    case -743130581:
                        if (str3.equals("region_finland")) {
                            str = "ic_flag_finland";
                            break;
                        }
                        str = null;
                        break;
                    case -254844880:
                        if (str3.equals("region_ukraine")) {
                            str = "ic_flag_ukraine";
                            break;
                        }
                        str = null;
                        break;
                    case -114852787:
                        if (str3.equals("region_belarus")) {
                            str = "ic_flag_belarus";
                            break;
                        }
                        str = null;
                        break;
                    case 1093032083:
                        if (str3.equals("region_kazakhstan")) {
                            str = "ic_flag_kazakhstan";
                            break;
                        }
                        str = null;
                        break;
                    default:
                        str = null;
                        break;
                }
                if (str != null) {
                    bitmap = a(baseActivity, io.a("PHVCVKoNX9WLDPQJkfcUvuuUREK7p7yQLr3PPCoJYFA=", "RLuNsHvIy6xKFxFw", "aes", new StringBuilder(), str).append(".png").toString());
                }
            }
        }
        if (bitmap == null) {
            bitmap = a(baseActivity, "mod_icons/ic_flag_custom.png");
        }
        if (bitmap == null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(Color.parseColor("#444444"));
            gradientDrawable2.setSize(i, i);
            return gradientDrawable2;
        }
        Resources resources = baseActivity.getResources();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i, true);
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        float f = i / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(createScaledBitmap, 0.0f, 0.0f, paint);
        return new BitmapDrawable(resources, createBitmap);
    }
}
