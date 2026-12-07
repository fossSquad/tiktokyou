package Z;

import android.os.Handler;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.SearchHooks;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class wd extends HookMethod {
    final  String a;

    public wd(String str) {
        this.a = str;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj = hookMethodParam.thisObject;
        String str = this.a;
        float f = SearchHooks.f;
        if (obj == null || SearchHooks.a(f) || SearchHooks.h != null) {
            return;
        }
        long j = SearchHooks.j;
        if ((j <= 0 || System.currentTimeMillis() - j >= 1200) && !Boolean.TRUE.equals(SearchHooks.l.get())) {
            SearchHooks.a(obj, f);
            Handler handler = SearchHooks.k;
            handler.postDelayed(new xd(obj, f, d3.a("6V1Ezfc7oPLShXwuiKZPdi5bY0lJAtNH+6DYFjFqM60=", "YFjvPU4Oxj8KJ3UP", "aes", new StringBuilder().append(str))), 80L);
            handler.postDelayed(new xd(obj, f, d3.a("AlqAWpEi2DSpa+hyEORhoZzByGQ2Bt5P3VH32R2zo7M=", "qvgxR8CXW38IZAch", "aes", new StringBuilder().append(str))), 250L);
            handler.postDelayed(new xd(obj, f, d3.a("Gxt10QWEKPCL8oP2JpSfnwESW108seY912XaO4U+hUs=", "yOfSXpRmLhO83qyo", "aes", new StringBuilder().append(str))), 600L);
        }
    }
}
