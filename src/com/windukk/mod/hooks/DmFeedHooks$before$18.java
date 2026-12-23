package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$18 extends HookMethod {
    final  WeakHashMap a;

    public DmFeedHooks$before$18(WeakHashMap weakHashMap) {
        this.a = weakHashMap;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        vp vpVar;
        try {
            WeakReference weakReference = (WeakReference) this.a.remove(hookMethodParam.thisObject);
            if (weakReference != null && (vpVar = (vp) weakReference.get()) != null) {
                if (DmFeedHooks.c.get() == vpVar) {
                    DmFeedHooks.c.clear();
                    DmFeedHooks.a.getClass();
                    DmFeedHooks.q();
                }
                vpVar.x = true;
                vpVar.h.removeCallbacks(vpVar.B);
                ur urVar = vpVar.b;
                urVar.a = false;
                vp vpVar2 = (vp) urVar.g.get();
                if (vpVar2 != null) {
                    vpVar2.e();
                }
                vpVar.a.removeView(vpVar.h);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("Y+byzJuxAUAI32uLMzaOjV3JmZJuTg8LHcy8ICUrP3TPf1uxzCEBDAoeiMFXkZqx", "5tqnbxe3NAaEP81P", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
