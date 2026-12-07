package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class c extends HookMethod {
    final  Class a;
    final  Method b;
    final  Field c;

    public c(Class cls, Method method, Field field) {
        this.a = cls;
        this.b = method;
        this.c = field;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] args = hookMethodParam.args;
        Object first = args[0];
        if (!(first instanceof List)) {
            return;
        }
        // Move the configured actions to the front of the sheet.
        List original = (List) first;
        Class actionClass = this.a;
        Method keyMethod = this.b;
        List priorityKeys = m5.b;
        ArrayList prioritized = new ArrayList();
        ArrayList rest = new ArrayList();
        for (Object item : original) {
            if (actionClass.isInstance(item)) {
                Object key = null;
                try {
                    key = keyMethod.invoke(item, (Object[]) null);
                } catch (Throwable ignored) {
                }
                if (priorityKeys.contains(key)) {
                    prioritized.add(item);
                    continue;
                }
            }
            rest.add(item);
        }
        List reordered = original;
        if (!prioritized.isEmpty()) {
            prioritized.addAll(rest);
            if (!prioritized.equals(original)) {
                try {
                    for (int i = 0; i < prioritized.size(); i++) {
                        original.set(i, prioritized.get(i));
                    }
                } catch (UnsupportedOperationException e) {
                    reordered = prioritized;
                }
            }
        }
        args[0] = reordered;
        // Insert the "aweme info" action next to the save action.
        Object mode;
        try {
            mode = this.c.get(hookMethodParam.thisObject);
        } catch (IllegalAccessException e) {
            // The Kotlin original lets this escape; the dispatcher catches it either way.
            throw new IllegalStateException(e);
        }
        boolean longPress = "long_press".equals(mode);
        Object[] currentArgs = hookMethodParam.args;
        List actions = (List) currentArgs[0];
        Class cls = this.a;
        Method method = this.b;
        pg pgInit = pg.a;
        try {
            int index = 0;
            int insertAt = 0;
            Aweme aweme = null;
            Object template = null;
            for (Object item : actions) {
                int current = index++;
                if (current < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (item == null || !cls.isInstance(item)) {
                    continue;
                }
                Object keyResult;
                try {
                    keyResult = ResultCompat.constructor(method.invoke(item, (Object[]) null));
                } catch (Throwable th) {
                    keyResult = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                Object key = ResultCompat.isFailure(keyResult) ? null : keyResult;
                if (Intrinsics.areEqual(key, "ttmod_aweme_info")) {
                    currentArgs[0] = actions;
                    return;
                }
                if (Intrinsics.areEqual(key, "save") || Intrinsics.areEqual(key, "save_photo")) {
                    insertAt = index;
                }
                if (aweme == null) {
                    pg.a.getClass();
                    Aweme found = pg.a(item);
                    if (found != null) {
                        aweme = found;
                        template = item;
                    }
                }
            }
            if (aweme != null && template != null) {
                pg.a.getClass();
                Object action = pg.a(cls, template, aweme, longPress);
                try {
                    actions.add(RangesKt.coerceAtMost(insertAt, actions.size()), action);
                } catch (UnsupportedOperationException e) {
                    ArrayList copy = new ArrayList(actions);
                    copy.add(RangesKt.coerceAtMost(insertAt, copy.size()), action);
                    actions = copy;
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a("Aweme info action inject failed", new Object[0]), th);
        }
        currentArgs[0] = actions;
    }
}
