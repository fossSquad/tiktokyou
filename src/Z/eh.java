package Z;

import com.windukk.hook.HookMethod;

public class eh extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Integer num;
        int a;
        if (!ac.a().g() || (num = (Integer) hookMethodParam.getResult()) == null || (a = zh.a(num.intValue())) == num.intValue()) {
            return;
        }
        hookMethodParam.setResult(Integer.valueOf(a));
    }
}
