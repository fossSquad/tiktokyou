package Z;

import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class a3 extends HookMethod {
    final  int a;
    final  Method b;
    final  String c;

    public a3(int i, Method method, String str) {
        this.a = i;
        this.b = method;
        this.c = str;
    }

// Original debug logs (">>> JSON/FORCE/DISABLE/OVERRIDE (", ">>> FIELDS ") were stripped by R8.
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] args = hookMethodParam.args;
        if (args.length <= this.a || !(args[this.a] instanceof String)) {
            return;
        }
        String key = (String) args[this.a];
        Class returnType = this.b.getReturnType();
        HashMap overrides = b3.a;
        if (overrides.containsKey(key)) {
            Object value = overrides.get(key);
            Object original = hookMethodParam.getResult();
            boolean jsonHandled = false;
            if (value instanceof String) {
                String json = (String) value;
                String trimmed = json.trim();
                if (((trimmed.startsWith("{") && trimmed.endsWith("}")) || (trimmed.startsWith("[") && trimmed.endsWith("]"))) && !vj.a(returnType)) {
                    Class target = b3.a(key, hookMethodParam.args, original, returnType);
                    if (target != null && !vj.a(target)) {
                        jsonHandled = true;
                        ConcurrentHashMap jsonCache = b3.f;
                        com.windukk.mod.hooks.a cached = (com.windukk.mod.hooks.a) jsonCache.get(key);
                        Object parsed;
                        if (cached != null && cached.a.equals(json) && cached.b == target) {
                            parsed = cached.c;
                        } else {
                            try {
                                parsed = vj.a(json, target);
                                if (parsed != null) {
                                    jsonCache.put(key, new com.windukk.mod.hooks.a(target, parsed, json));
                                }
                            } catch (Throwable th) {
                                Object obj = g7.a;
                                g7.a(6, String.valueOf(dm.a("07iXf8yMM0KqlEyudpMF3iXlAx21MPzScAf/N/5nEa3X4sY4EN33m9mR/BYN6H0wkzbo2VDK1wtGVudKPSmJbg==", "DTKhokwRxHkABN6L", "aes", new StringBuilder(), key)), th);
                                parsed = null;
                            }
                        }
                        if (parsed != null) {
                            hookMethodParam.setResult(parsed);
                        }
                    }
                }
            }
            if (!jsonHandled) {
                Object forced = null;
                boolean simpleReturn = returnType.isPrimitive() || returnType == Boolean.class || returnType == Integer.class || returnType == Long.class || returnType == String.class;
                boolean disabled = (value instanceof Boolean) && !((Boolean) value).booleanValue();
                if (!simpleReturn && !disabled) {
                    if ("comment_new_long_press_panel".equals(key)) {
                        int mode = value instanceof Number ? ((Number) value).intValue() : 1;
                        try {
                            forced = Class.forName("com.ss.android.ugc.aweme.comment.experiment.CommentLongPressConfig").getConstructor(Integer.TYPE, Long.TYPE, Integer.TYPE).newInstance(Integer.valueOf(mode), Long.valueOf(500L), Integer.valueOf(15));
                        } catch (Throwable th) {
                            Object obj = g7.a;
                            g7.a(6, String.valueOf("Failed to force comment_new_long_press_panel"), th);
                            forced = null;
                        }
                    } else if ("comment_sticker_consumption_spec".equals(key)) {
                        int mode = value instanceof Number ? ((Number) value).intValue() : 1;
                        try {
                            forced = Class.forName("com.ss.android.ugc.aweme.experiment.CommentStickerConsumptionSpecExp$CommentStickerConsumptionConfig").getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE).newInstance(Integer.valueOf(mode), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0));
                        } catch (Throwable th) {
                            Object obj = g7.a;
                            g7.a(6, String.valueOf("Failed to force comment_sticker_consumption_spec"), th);
                            forced = null;
                        }
                    }
                }
                if (forced != null) {
                    hookMethodParam.setResult(forced);
                } else {
                    boolean valueType = returnType == Void.TYPE || returnType == Void.class || returnType.isPrimitive() || returnType == Boolean.class || returnType == Integer.class || returnType == Long.class || returnType == Float.class || returnType == Double.class || returnType == String.class;
                    if (!valueType && (value == null || disabled)) {
                        hookMethodParam.setResult(b3.a(hookMethodParam.args, returnType));
                    } else {
                        Object converted = value;
                        if (value != null) {
                            try {
                                if (returnType == Boolean.TYPE || returnType == Boolean.class) {
                                    if (!(value instanceof Boolean)) {
                                        if (value instanceof Number) {
                                            converted = Boolean.valueOf(((Number) value).intValue() != 0);
                                        } else if (value instanceof String) {
                                            converted = Boolean.valueOf(Boolean.parseBoolean((String) value));
                                        }
                                    }
                                } else if (returnType == Integer.TYPE || returnType == Integer.class) {
                                    if (value instanceof Number) {
                                        converted = Integer.valueOf(((Number) value).intValue());
                                    } else if (value instanceof Boolean) {
                                        converted = Integer.valueOf(((Boolean) value).booleanValue() ? 1 : 0);
                                    } else if (value instanceof String) {
                                        converted = Integer.valueOf(Integer.parseInt((String) value));
                                    }
                                } else if (returnType == Long.TYPE || returnType == Long.class) {
                                    if (value instanceof Number) {
                                        converted = Long.valueOf(((Number) value).longValue());
                                    } else if (value instanceof String) {
                                        converted = Long.valueOf(Long.parseLong((String) value));
                                    }
                                } else if (returnType == Float.TYPE || returnType == Float.class) {
                                    if (value instanceof Number) {
                                        converted = Float.valueOf(((Number) value).floatValue());
                                    } else if (value instanceof String) {
                                        converted = Float.valueOf(Float.parseFloat((String) value));
                                    }
                                } else if (returnType == Double.TYPE || returnType == Double.class) {
                                    if (value instanceof Number) {
                                        converted = Double.valueOf(((Number) value).doubleValue());
                                    } else if (value instanceof String) {
                                        converted = Double.valueOf(Double.parseDouble((String) value));
                                    }
                                } else if (returnType == String.class) {
                                    converted = String.valueOf(value);
                                }
                            } catch (Exception e) {
                                // The raw value is still applied below, as in the bytecode.
                                Object obj = g7.a;
                                g7.a(6, String.valueOf("Failed to convert value " + value + " to " + returnType.getName()), e);
                            }
                        }
                        if (converted != null) {
                            hookMethodParam.setResult(converted);
                        }
                    }
                }
            }
        }
        if (vj.a(returnType)) {
            return;
        }
        Map fieldOverrides = (Map) b3.b.get(key);
        if (fieldOverrides != null && !fieldOverrides.isEmpty()) {
            Object current = hookMethodParam.getResult();
            Class target = b3.a(key, hookMethodParam.args, hookMethodParam.getResult(), returnType);
            com.windukk.mod.hooks.b patchedCache = (com.windukk.mod.hooks.b) b3.g.get(key);
            Object patched = null;
            if (patchedCache != null && (patchedCache.a == current || patchedCache.b == current)) {
                patched = patchedCache.b;
            } else {
                Object base = current;
                boolean usable = true;
                if (base == null) {
                    usable = false;
                    if (target != null && !vj.a(target)) {
                        try {
                            base = vj.a("{}", target);
                            usable = base != null;
                        } catch (Throwable th) {
                            Object obj = g7.a;
                            g7.a(6, String.valueOf(dm.a("jsZ8CedUN+vZCjsViiAmce73nm947O2w2IGmETOWSnc=", "hWgzFSJHyH0HjMB8", "aes", new StringBuilder().append("Failed to create ").append(target.getName()), key)), th);
                        }
                    }
                }
                if (usable && !(base instanceof Class)) {
                    Class baseClass = base.getClass();
                    if (!vj.a(baseClass) && !baseClass.isArray() && !(base instanceof Iterable) && !(base instanceof Map)) {
                        Object instance = null;
                        boolean copied = true;
                        if (base == b3.h.get(key)) {
                            try {
                                instance = vj.a(vj.a(base), base.getClass());
                            } catch (Throwable th) {
                                copied = false;
                                Object obj = g7.a;
                                g7.a(6, String.valueOf(dm.a("ZeqZnhrqyJ8i93C3KHW9fy2H5JJ9haztcG2s00+5mhQlbhpw6VzVZNJVkZ1M6Mh9ycV9y1QQKFg7v/u2lWr24A==", "PYIJEk4caZqe5wc1", "aes", new StringBuilder(), key)), th);
                            }
                        } else {
                            instance = base;
                        }
                        if (copied) {
                            for (Object entryObject : fieldOverrides.entrySet()) {
                                Map.Entry entry = (Map.Entry) entryObject;
                                try {
                                    Field field = se.a(instance.getClass(), (String) entry.getKey());
                                    field.set(instance, vj.a((String) entry.getValue(), field.getGenericType()));
                                } catch (Throwable th) {
                                    Object obj = g7.a;
                                    g7.a(6, String.valueOf(io.a("WbnV+lYiAXBxwRd8YFsg82+CUdOOON3p5XaCZxIcO3WwD63a3SzeAY/MkG9PdELp", "k6eWCTmBIKRqIoLP", "aes", new StringBuilder(), key).append(".").append((String) entry.getKey()).toString()), th);
                                }
                            }
                            b3.g.put(key, new com.windukk.mod.hooks.b(current, instance));
                            patched = instance;
                        }
                    }
                }
            }
            if (patched != null) {
                hookMethodParam.setResult(patched);
            }
        }
        Object[] currentArgs = hookMethodParam.args;
        Object result = hookMethodParam.getResult();
        if (currentArgs != null) {
            for (Object arg : currentArgs) {
                if (arg instanceof Class) {
                    b3.e.put(key, (Class) arg);
                    break;
                }
            }
        }
        if (result != null && !vj.a(result.getClass())) {
            b3.d.put(key, result);
        }
    }
}
