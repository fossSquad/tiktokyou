package Z;

import android.os.Handler;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.SearchHooks;

class wd extends HookMethod {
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
            handler.postDelayed(new xd(obj, f, ks.a("eXrGgFHkp1uQetmY1M3/MOJfVxICOPedH2LOWcZORxQ=", "d7bKhh7WjIgZTXsa", "aes", new StringBuilder().append(str))), 80L);
            handler.postDelayed(new xd(obj, f, ks.a("+7zy1WRxE9wQTR0Fd3Q/1hDiGm2dJdIgEkw23qnp0MU=", "WCJoAQaSblkiEaCK", "aes", new StringBuilder().append(str))), 250L);
            handler.postDelayed(new xd(obj, f, ks.a("gAjjEi7n5PwjBs8Ou3aj+fry8d3INhtutbyQhxOldcw=", "3LcXOTvInPcn9bW7", "aes", new StringBuilder().append(str))), 600L);
        }
    }
}
