package com.windukk.hook;

import a.j;
import a.n;
import android.os.Build;
import android.util.Log;
import com.windukk.hook.HookMethod;
import com.windukk.stable.NativeCrashGuard;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import ni.shikatu.okhttp3.internal.url._UrlKt;
import org.lsposed.hiddenapibypass.HiddenApiBypass;
import sun.misc.Unsafe;

public final class HookBridge {
    private static volatile boolean crashGuardInstalled;
    private static volatile Boolean hiddenApiRestrictionsDisabled;
    private static volatile boolean nativeLoaded;
    private static volatile boolean nativeRuntimeReady;
    private static final String TAG = "HookBridge";
    static final Object[] EMPTY_ARRAY = new Object[0];
    private static final Method CALLBACK_METHOD = resolveCallbackMethod();
    private static final HashMap<Member, HookInfo> HOOKS = new HashMap<>();

    public static final class CopyOnWriteSortedSet<E> {
        private volatile Object[] elements = HookBridge.EMPTY_ARRAY;

        private int indexOf(Object[] objArr, Object obj) {
            for (int i = 0; i < objArr.length; i++) {
                if (obj.equals(objArr[i])) {
                    return i;
                }
            }
            return -1;
        }

        private int insertionIndex(Object[] objArr, E e) {
            for (Object obj : objArr) {
                if (e.equals(obj)) {
                    return -1;
                }
            }
            Comparable comparable = (Comparable) e;
            for (int i = 0; i < objArr.length; i++) {
                if (comparable.compareTo(objArr[i]) < 0) {
                    return i;
                }
            }
            return objArr.length;
        }

        public synchronized boolean add(E e) {
            Object[] objArr = this.elements;
            int insertionIndex = insertionIndex(objArr, e);
            if (insertionIndex < 0) {
                return false;
            }
            Object[] objArr2 = new Object[objArr.length + 1];
            System.arraycopy(objArr, 0, objArr2, 0, insertionIndex);
            objArr2[insertionIndex] = e;
            System.arraycopy(objArr, insertionIndex, objArr2, insertionIndex + 1, objArr.length - insertionIndex);
            this.elements = objArr2;
            return true;
        }

        public Object[] getSnapshot() {
            return this.elements;
        }

        public synchronized boolean remove(E e) {
            Object[] objArr = this.elements;
            int indexOf = indexOf(objArr, e);
            if (indexOf < 0) {
                return false;
            }
            Object[] objArr2 = new Object[objArr.length - 1];
            System.arraycopy(objArr, 0, objArr2, 0, indexOf);
            System.arraycopy(objArr, indexOf + 1, objArr2, indexOf, (objArr.length - indexOf) - 1);
            this.elements = objArr2;
            return true;
        }

        public int size() {
            return this.elements.length;
        }
    }

    public static final class HiddenApiAccess {
        private static final long ACCESSIBLE_OVERRIDE_OFFSET;
        private static final long ART_METHOD_BIAS;
        private static final long ART_METHOD_SIZE;
        private static final long CLASS_METHODS_OFFSET;
        private static final long EXECUTABLE_ART_METHOD_OFFSET;
        private static final Unsafe UNSAFE;

        public static class AccessibleObjectMirror {
            private boolean override;

            private AccessibleObjectMirror() {
            }
        }

        public static final class ClassMirror {
            private transient int accessFlags;
            private transient int classFlags;
            private transient ClassLoader classLoader;
            private transient int classSize;
            private transient int clinitThreadId;
            private transient Class<?> componentType;
            private transient short copiedMethodsOffset;
            private transient Object dexCache;
            private transient int dexClassDefIndex;
            private volatile transient int dexTypeIndex;
            private transient Object extData;
            private transient long iFields;
            private transient Object[] ifTable;
            private transient long methods;
            private transient String name;
            private transient int numReferenceInstanceFields;
            private transient int numReferenceStaticFields;
            private transient int objectSize;
            private transient int objectSizeAllocFastPath;
            private transient int primitiveType;
            private transient int referenceInstanceOffsets;
            private transient long sFields;
            private transient int status;
            private transient Class<?> superClass;
            private transient short virtualMethodsOffset;
            private transient Object vtable;

            private ClassMirror() {
            }
        }

        public static class ExecutableMirror extends AccessibleObjectMirror {
            private int accessFlags;
            private long artMethod;
            private ClassMirror declaringClass;
            private ClassMirror declaringClassOfOverriddenMethod;
            private Object[] parameters;

            private ExecutableMirror() {
                super();
            }
        }

        public static final class InvokeStub {
            private InvokeStub() {
            }

            private static Object invoke(Object... objArr) {
                throw new IllegalStateException("Hidden method trampoline was not replaced");
            }
        }

        public static final class NeverCall {
            private NeverCall() {
            }

            private static void first() {
            }

            private static void second() {
            }
        }

        static {
            try {
                Unsafe unsafe = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
                UNSAFE = unsafe;
                ACCESSIBLE_OVERRIDE_OFFSET = unsafe.objectFieldOffset(AccessibleObjectMirror.class.getDeclaredField("override"));
                long objectFieldOffset = unsafe.objectFieldOffset(ClassMirror.class.getDeclaredField("methods"));
                CLASS_METHODS_OFFSET = objectFieldOffset;
                long objectFieldOffset2 = unsafe.objectFieldOffset(ExecutableMirror.class.getDeclaredField("artMethod"));
                EXECUTABLE_ART_METHOD_OFFSET = objectFieldOffset2;
                Method declaredMethod = NeverCall.class.getDeclaredMethod("first", null);
                Method declaredMethod2 = NeverCall.class.getDeclaredMethod("second", null);
                makeAccessible(declaredMethod);
                makeAccessible(declaredMethod2);
                long j = unsafe.getLong(declaredMethod, objectFieldOffset2);
                long j2 = unsafe.getLong(declaredMethod2, objectFieldOffset2);
                long j3 = unsafe.getLong(NeverCall.class, objectFieldOffset);
                long j4 = j2 - j;
                ART_METHOD_SIZE = j4;
                ART_METHOD_BIAS = (j - j3) - j4;
            } catch (Throwable th) {
                throw new ExceptionInInitializerError(th);
            }
        }

        private HiddenApiAccess() {
        }

        public static void addExemptions(String... strArr) throws ReflectiveOperationException {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            invokeHiddenMethod(cls, invokeHiddenMethod(cls, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
        }

        private static Object invokeHiddenMethod(Class<?> cls, Object obj, String str, Object... objArr) throws ReflectiveOperationException {
            Method declaredMethod = InvokeStub.class.getDeclaredMethod("invoke", Object[].class);
            makeAccessible(declaredMethod);
            Unsafe unsafe = UNSAFE;
            long j = unsafe.getLong(cls, CLASS_METHODS_OFFSET);
            if (j != 0) {
                int i = unsafe.getInt(j);
                for (int i2 = 0; i2 < i; i2++) {
                    UNSAFE.putLong(declaredMethod, EXECUTABLE_ART_METHOD_OFFSET, ART_METHOD_BIAS + (i2 * ART_METHOD_SIZE) + j);
                    if (str.equals(declaredMethod.getName()) && parametersMatch(declaredMethod.getParameterTypes(), objArr)) {
                        return declaredMethod.invoke(obj, objArr);
                    }
                }
                throw new NoSuchMethodException(cls.getName() + "." + str);
            }
            throw new NoSuchMethodException(cls.getName() + "." + str);
        }

        private static void makeAccessible(AccessibleObject accessibleObject) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable th) {
                UNSAFE.putBoolean(accessibleObject, ACCESSIBLE_OVERRIDE_OFFSET, true);
            }
        }

        private static boolean parametersMatch(Class<?>[] clsArr, Object[] objArr) {
            if (clsArr.length != objArr.length) {
                return false;
            }
            for (int i = 0; i < clsArr.length; i++) {
                Object obj = objArr[i];
                Class<?> cls = clsArr[i];
                if (obj == null) {
                    if (cls.isPrimitive()) {
                        return false;
                    }
                } else if (cls.isPrimitive()) {
                    if (!primitiveParameterMatches(cls, obj)) {
                        return false;
                    }
                } else if (!cls.isInstance(obj)) {
                    return false;
                }
            }
            return true;
        }

        private static boolean primitiveParameterMatches(Class<?> cls, Object obj) {
            if (cls == Boolean.TYPE) {
                return obj instanceof Boolean;
            }
            if (cls == Byte.TYPE) {
                return obj instanceof Byte;
            }
            if (cls == Character.TYPE) {
                return obj instanceof Character;
            }
            if (cls == Short.TYPE) {
                return obj instanceof Short;
            }
            if (cls == Integer.TYPE) {
                return obj instanceof Integer;
            }
            if (cls == Long.TYPE) {
                return obj instanceof Long;
            }
            if (cls == Float.TYPE) {
                return obj instanceof Float;
            }
            if (cls == Double.TYPE) {
                return obj instanceof Double;
            }
            return false;
        }
    }

    public static final class HookInfo {
        private Method backup;
        final CopyOnWriteSortedSet<HookMethod> callbacks = new CopyOnWriteSortedSet<>();
        private final boolean isStatic;
        private final Member method;
        private final Class<?> returnType;

        public HookInfo(Member member) {
            this.method = member;
            this.isStatic = Modifier.isStatic(member.getModifiers());
            if (member instanceof Method) {
                Class<?> returnType = ((Method) member).getReturnType();
                this.returnType = returnType.isPrimitive() ? null : returnType;
            } else {
                this.returnType = null;
            }
        }

        public Object callback(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            return CallbackDispatcher.dispatch(this, objArr);
        }

        public Member getBackup() {
            return this.backup;
        }

        public Method getBackupMethod() {
            return this.backup;
        }

        public CopyOnWriteSortedSet<HookMethod> getCallbacks() {
            return this.callbacks;
        }

        public Member getMethod() {
            return this.method;
        }

        public Class<?> getReturnType() {
            return this.returnType;
        }

        public boolean isStaticHook() {
            return this.isStatic;
        }

        public void setBackup(Member member) {
            Method method = (Method) member;
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            this.backup = method;
        }
    }

    private HookBridge() {
    }

    private static native boolean deoptimize0(Member member);

    public static boolean deoptimizeMethod(Member member) {
        requireHookableMethod(member);
        if (NativeCrashGuard.f42a) {
            return false;
        }
        requireNativeLoaded();
        return deoptimize0(member);
    }

    public static boolean disableHiddenApiRestrictions() {
        Boolean bool = hiddenApiRestrictionsDisabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (HookBridge.class) {
            Boolean bool2 = hiddenApiRestrictionsDisabled;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            boolean tryDisableHiddenApiRestrictions = tryDisableHiddenApiRestrictions();
            if (!tryDisableHiddenApiRestrictions) {
                tryDisableHiddenApiRestrictions = tryDisableNativeHiddenApiRestrictions();
            }
            if (tryDisableHiddenApiRestrictions) {
                hiddenApiRestrictionsDisabled = Boolean.TRUE;
            }
            return tryDisableHiddenApiRestrictions;
        }
    }

    private static native boolean disableHiddenApiRestrictions0();

    public static boolean disableProfileSaver() {
        if (NativeCrashGuard.f42a) {
            return false;
        }
        if (NativeCrashGuard.f42a || !ensureNativeLibraryLoaded()) {
            return false;
        }
        try {
            return disableProfileSaver0();
        } catch (Throwable th) {
            Log.w("HookBridge", "Native ProfileSaver disable failed", th);
            return false;
        }
    }

    private static native boolean disableProfileSaver0();

    private static boolean ensureNativeLibraryLoaded() {
        if (nativeLoaded) {
            return true;
        }
        synchronized (HookBridge.class) {
            if (nativeLoaded) {
                return true;
            }
            try {
                System.loadLibrary("ttmod");
                nativeLoaded = true;
                return true;
            } catch (Throwable th) {
                Log.e("HookBridge", "Failed to load ttmod native library", th);
                return false;
            }
        }
    }

    private static native Member hook0(Object obj, Member member, Method method);

    public static Set<HookMethod.Unhook> hookAllConstructors(Class<?> cls, HookMethod hookMethod) {
        if (cls != null) {
            HashSet hashSet = new HashSet();
            try {
                for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                    hashSet.add(hookMethod(constructor, hookMethod));
                }
                return hashSet;
            } catch (Error | RuntimeException e) {
                rollbackHooks(hashSet, e);
                throw e;
            }
        }
        throw new NullPointerException("hookClass");
    }

    public static Set<HookMethod.Unhook> hookAllMethods(Class<?> cls, String str, HookMethod hookMethod) {
        if (cls == null) {
            throw new NullPointerException("hookClass");
        }
        if (str != null) {
            HashSet hashSet = new HashSet();
            try {
                for (Method method : cls.getDeclaredMethods()) {
                    if (str.equals(method.getName())) {
                        hashSet.add(hookMethod(method, hookMethod));
                    }
                }
                return hashSet;
            } catch (Error | RuntimeException e) {
                rollbackHooks(hashSet, e);
                throw e;
            }
        }
        throw new NullPointerException("methodName");
    }

    public static HookMethod.Unhook hookMethod(Member member, HookMethod hookMethod) {
        requireHookableMethod(member);
        if (hookMethod != null) {
            if (NativeCrashGuard.f42a) {
                return new HookMethod.Unhook(member);
            }
            requireNativeLoaded();
            HashMap<Member, HookInfo> hashMap = HOOKS;
            synchronized (hashMap) {
                HookInfo hookInfo = hashMap.get(member);
                if (hookInfo == null) {
                    hookInfo = new HookInfo(member);
                    setCrashContext("hook " + member);
                    Member hook0 = hook0(hookInfo, member, CALLBACK_METHOD);
                    if (hook0 != null) {
                        hookInfo.setBackup(hook0);
                        hashMap.put(member, hookInfo);
                    } else {
                        throw new IllegalStateException("Failed to hook method");
                    }
                }
                hookInfo.callbacks.add(hookMethod);
            }
            return new HookMethod.Unhook(member);
        }
        throw new NullPointerException("callback");
    }

    private static native boolean initialize0(String str);

    public static boolean installCrashGuard(String str, boolean z) {
        if (!ensureNativeLibraryLoaded()) {
            return false;
        }
        try {
            crashGuardInstalled = installCrashGuard0(str, z);
            return crashGuardInstalled;
        } catch (Throwable th) {
            Log.w("HookBridge", "Failed to install native crash guard", th);
            return false;
        }
    }

    private static native boolean installCrashGuard0(String str, boolean z);

    public static Object invokeMember(Member member, Object obj, Object[] objArr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
        if (objArr == null) {
            objArr = EMPTY_ARRAY;
        }
        if (member instanceof Method) {
            Method method = (Method) member;
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        }
        Constructor constructor = (Constructor) member;
        constructor.setAccessible(true);
        return constructor.newInstance(objArr);
    }

    public static Object invokeOriginalMethod(Member member, Object obj, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        HookInfo hookInfo;
        HashMap<Member, HookInfo> hashMap = HOOKS;
        synchronized (hashMap) {
            hookInfo = hashMap.get(member);
        }
        try {
            if (hookInfo != null) {
                Method backupMethod = hookInfo.getBackupMethod();
                if (objArr == null) {
                    objArr = EMPTY_ARRAY;
                }
                return backupMethod.invoke(obj, objArr);
            }
            return invokeMember(member, obj, objArr);
        } catch (InstantiationException e) {
            throw new IllegalArgumentException("Constructor invocation failed", e);
        }
    }

    public static boolean isHooked(Member member) {
        boolean z;
        if (NativeCrashGuard.f42a) {
            return false;
        }
        requireNativeLoaded();
        HashMap<Member, HookInfo> hashMap = HOOKS;
        synchronized (hashMap) {
            z = hashMap.containsKey(member) || isHooked0(member);
        }
        return z;
    }

    private static native boolean isHooked0(Member member);

    private static boolean loadNative() {
        if (nativeRuntimeReady) {
            return true;
        }
        if (NativeCrashGuard.f42a) {
            return false;
        }
        synchronized (HookBridge.class) {
            if (nativeRuntimeReady) {
                return true;
            }
            if (!disableHiddenApiRestrictions()) {
                Log.w("HookBridge", "Hidden API bypass was not confirmed before native initialization");
            }
            if (!ensureNativeLibraryLoaded()) {
                return false;
            }
            setCrashContext("lsplant init");
            nativeRuntimeReady = initialize0(n.a());
            if (!nativeRuntimeReady) {
                Log.e("HookBridge", "Failed to initialize LSPlant runtime");
                return false;
            }
            if (!disableProfileSaver0()) {
                Log.w("HookBridge", "ART ProfileSaver disable was not confirmed");
            }
            return true;
        }
    }

    public static void log(Throwable th) {
        Log.e("HookBridge", "Uncaught hook callback exception", th);
    }

    public static boolean makeClassInheritable(Class<?> cls) {
        if (cls != null) {
            if (NativeCrashGuard.f42a) {
                return false;
            }
            requireNativeLoaded();
            return makeClassInheritable0(cls);
        }
        if (NativeCrashGuard.f42a) {
            return false;
        }
        throw new NullPointerException("clazz");
    }

    private static native boolean makeClassInheritable0(Class<?> cls);

    private static native boolean pauseNativeLogging0();

    public static boolean pauseNativeLoggingForSnapshot() {
        if (!nativeLoaded) {
            return false;
        }
        try {
            return pauseNativeLogging0();
        } catch (Throwable th) {
            Log.w("HookBridge", "Failed to pause native logging", th);
            return false;
        }
    }

    private static void requireHookableMethod(Member member) {
        if (member != null) {
            if (!(member instanceof Method) && !(member instanceof Constructor)) {
                throw new IllegalArgumentException("method must be a Method or Constructor");
            }
            if (Modifier.isAbstract(member.getModifiers())) {
                throw new IllegalArgumentException("method must not be abstract");
            }
            return;
        }
        throw new NullPointerException("method");
    }

    private static void requireNativeLoaded() {
        if (!loadNative()) {
            throw new IllegalStateException("ttmod hook runtime is not initialized");
        }
    }

    private static Method resolveCallbackMethod() {
        try {
            return HookInfo.class.getMethod("callback", Object[].class);
        } catch (Throwable th) {
            throw new RuntimeException("Failed to initialize callback bridge", th);
        }
    }

    private static native void resumeNativeLogging0();

    public static void resumeNativeLoggingAfterSnapshot() {
        if (nativeLoaded) {
            try {
                resumeNativeLogging0();
            } catch (Throwable th) {
                Log.w("HookBridge", "Failed to resume native logging", th);
            }
        }
    }

    private static void rollbackHooks(Set<HookMethod.Unhook> set, Throwable th) {
        Iterator<HookMethod.Unhook> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().unhook();
            } catch (Throwable th2) {
                if (th2 != th) {
                    th.addSuppressed(th2);
                }
            }
        }
    }

    public static void setCrashContext(String str) {
        if (crashGuardInstalled) {
            try {
                setCrashContext0(str);
            } catch (Throwable th) {
                Log.w("HookBridge", "Failed to update native crash context", th);
            }
        }
    }

    private static native void setCrashContext0(String str);

    public static void setCrashStartup(boolean z) {
        if (crashGuardInstalled) {
            try {
                setCrashStartup0(z);
            } catch (Throwable th) {
                Log.w("HookBridge", "Failed to update native crash startup state", th);
            }
        }
    }

    private static native void setCrashStartup0(boolean z);

    private static boolean tryDisableHiddenApiRestrictions() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        try {
            if (HiddenApiBypass.addHiddenApiExemptions(_UrlKt.FRAGMENT_ENCODE_SET)) {
                return true;
            }
        } catch (Throwable th) {
            Log.w("HookBridge", "LSPosed HiddenApiBypass failed, trying local fallback", th);
        }
        try {
            HiddenApiAccess.addExemptions(_UrlKt.FRAGMENT_ENCODE_SET);
            return true;
        } catch (Throwable th2) {
            Log.w("HookBridge", "Failed to disable hidden API restrictions", th2);
            return false;
        }
    }

    private static boolean tryDisableNativeHiddenApiRestrictions() {
        if (!ensureNativeLibraryLoaded()) {
            return false;
        }
        try {
            return disableHiddenApiRestrictions0();
        } catch (Throwable th) {
            Log.w("HookBridge", "Native hidden API bypass failed", th);
            return false;
        }
    }

    private static native boolean unhook0(Member member);

    @Deprecated
    public static void unhookMethod(Member member, HookMethod hookMethod) {
        if (NativeCrashGuard.f42a) {
            return;
        }
        requireNativeLoaded();
        HashMap<Member, HookInfo> hashMap = HOOKS;
        synchronized (hashMap) {
            HookInfo hookInfo = hashMap.get(member);
            if (hookInfo == null) {
                return;
            }
            hookInfo.callbacks.remove(hookMethod);
            if (hookInfo.callbacks.size() == 0) {
                hashMap.remove(member);
                unhook0(member);
            }
        }
    }
}
