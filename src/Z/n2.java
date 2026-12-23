package Z;

import com.windukk.hook.HookMethod;

class n2 extends HookMethod {
    final  Object a;

    public n2(Object obj) {
        this.a = obj;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if ((objArr[0] instanceof Boolean) && objArr[1] == null) {
            objArr[1] = this.a;
        }
    }
}
