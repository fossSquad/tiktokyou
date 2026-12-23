package com.windukk.mod.hooks;

import android.R;
import android.content.Context;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$7 extends HookMethod {
    final  Field a;
    final  WeakHashMap b;
    final  Method c;
    final  Constructor d;
    final  Class e;
    final  Constructor f;
    final  Field g;

    public DmFeedHooks$before$7(Field field, WeakHashMap weakHashMap, Field field2, Method method, Constructor constructor, Class cls, Constructor constructor2) {
        this.a = field;
        this.b = weakHashMap;
        this.g = field2;
        this.c = method;
        this.d = constructor;
        this.e = cls;
        this.f = constructor2;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        WeakReference weakReference;
        char c;
        char c2;
        Object newInstance;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        try {
            DmFeedHooks.a.getClass();
            int o = DmFeedHooks.o();
            if (o != 0) {
                Object[] objArr = hookMethodParam.args;
                Object obj2 = objArr[2];
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list != null) {
                    Object obj3 = objArr[3];
                    List list2 = obj3 instanceof List ? (List) obj3 : null;
                    if (list2 != null && list.size() == list2.size()) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(this.c.invoke(it.next(), null));
                        }
                        if (!arrayList3.contains("TopicDM")) {
                            int indexOf = arrayList3.indexOf("FRIENDS_FEED");
                            if (o != 2 || indexOf >= 0) {
                                int indexOf2 = (indexOf < 0 || o == 1) ? arrayList3.indexOf("For You") : indexOf;
                                if (indexOf2 >= 0) {
                                    Object obj4 = this.a.get(list.get(indexOf2));
                                    Context context = (Context) obj4;
                                    try {
                                        synchronized (this.b) {
                                            try {
                                                weakReference = (WeakReference) this.b.get(hookMethodParam.args[0]);
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                            try {
                                                if (weakReference != null && (obj = weakReference.get()) != null) {
                                                    newInstance = this.a.get(obj) == context ? obj : null;
                                                    if (newInstance != null) {
                                                        c = 2;
                                                        c2 = 3;
                                                        arrayList = new ArrayList(list);
                                                        arrayList2 = new ArrayList(list2);
                                                        if (indexOf < 0 && o != 1) {
                                                            arrayList.set(indexOf, newInstance);
                                                            arrayList2.set(indexOf, this.g.get(newInstance));
                                                        } else {
                                                            int i = indexOf2 + 1;
                                                            arrayList.add(i, newInstance);
                                                            arrayList2.add(i, this.g.get(newInstance));
                                                        }
                                                        Object[] objArr2 = hookMethodParam.args;
                                                        objArr2[c] = arrayList;
                                                        objArr2[c2] = arrayList2;
                                                        return;
                                                    }
                                                }
                                                newInstance = this.f.newInstance(context, this.d.newInstance(Integer.valueOf(R.string.untitled), this.e, "TopicDM", "homepage_ttmod_dm", 1002));
                                                this.b.put(hookMethodParam.args[0], new WeakReference(newInstance));
                                                arrayList = new ArrayList(list);
                                                arrayList2 = new ArrayList(list2);
                                                if (indexOf < 0) {
                                                }
                                                int i2 = indexOf2 + 1;
                                                arrayList.add(i2, newInstance);
                                                arrayList2.add(i2, this.g.get(newInstance));
                                                Object[] objArr22 = hookMethodParam.args;
                                                objArr22[c] = arrayList;
                                                objArr22[c2] = arrayList2;
                                                return;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                throw th;
                                            }
                                            c = 2;
                                            c2 = 3;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        g7.a(6, g7.a(dm.a("G34L9e4zMme1DC5UaSQPUFp3Me7tnYQi06M1rUqsfk6Nfrab71HF8YGXU07wNWXL", "wBDXVFKWD4Nfq1YY", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
