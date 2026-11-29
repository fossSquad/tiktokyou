package Z;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import com.windukk.hook.HookMethod;
import com.windukk.mod.Main;
import com.windukk.stable.ResourceOverlay;
import java.io.InputStream;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.io.CloseableKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class mi$before$3 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Context a = Main.getApplicationContext();
            try {
                InputStream open = ResourceOverlay.open(a, "ic_mod_logo_status.png");
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(open);
                    if (decodeStream != null) {
                        int round = Math.round(a.getResources().getDisplayMetrics().density * 24.0f);
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, round, round, true);
                        if (decodeStream != createScaledBitmap) {
                            decodeStream.recycle();
                        }
                        hookMethodParam.args[0] = Icon.createWithBitmap(createScaledBitmap);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(open, (Throwable) null);
                } finally {
                }
            } catch (Throwable th) {
                g7.a(6, g7.a("Error setting small icon", new Object[0]), th);
            }
        } catch (Throwable th2) {
            g7.a(6, g7.a(dm.a("6s335iccSh4zuT42LhVhr7uYfRC8qBcirsTCAPZKAHqwp9R8HkTlVfiQIvdUYbKa", "dnBr0eK7bJrRg9Qm", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th2);
        }
    }
}
