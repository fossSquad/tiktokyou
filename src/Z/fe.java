package Z;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewTreeObserver;
import com.windukk.mod.Main;
import com.windukk.stable.ResourceOverlay;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.ToLongFunction;
import ni.shikatu.kotlin.collections.MapsKt;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewParent;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class fe {
    public static final char[] a;
    public static final ConcurrentHashMap b;
    public static final d2 c;
    public static final ConcurrentHashMap d;
    public static final Map e;
    public static final Map f;
    public static final Map g;
    public static volatile Method h;
    public static volatile boolean i;
    public static volatile ee j;

    static {
        a = new char[]{'.', 'i', 'm', 'g'};
        b = new ConcurrentHashMap();
        c = new d2(16777216);
        d = new ConcurrentHashMap();
        e = Collections.synchronizedMap(new WeakHashMap());
        f = Collections.synchronizedMap(new WeakHashMap());
        g = Collections.synchronizedMap(new WeakHashMap());
    }

    public static void a(View view) {
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        String uid = null;
        try {
            Method profileGetter = a();
            if (profileGetter != null) {
                Object holder = profileGetter.invoke(null, view);
                if (holder != null) {
                    Object user = holder.getClass().getMethod("getUser", new Class[0]).invoke(holder, new Object[0]);
                    if (user != null) {
                        Object id = user.getClass().getMethod("getUid", new Class[0]).invoke(user, new Object[0]);
                        if (id != null) {
                            uid = id.toString();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            uid = null;
        }
        String badge = null;
        if (!TextUtils.isEmpty(uid)) {
            String cached = (String) b.get(uid);
            if (!TextUtils.isEmpty(cached)) {
                badge = cached;
            }
        }
        if (badge == null) {
            WeakReference hostRef = (WeakReference) f.remove(view);
            View host = hostRef != null ? (View) hostRef.get() : null;
            if (host != null) {
                if (host.getBackground() instanceof de) {
                    host.setBackground(((de) host.getBackground()).a);
                } else if (host.getBackground() instanceof ce) {
                    host.setBackground(null);
                }
            }
            e.remove(view);
            g.remove(view);
            return;
        }
        Bitmap bitmap = (Bitmap) c.get(badge);
        if (bitmap == null) {
            a(view.getContext(), badge, view);
            return;
        }
        int[] location = new int[2];
        ViewGroup container = null;
        ViewParent parent = view.getParent();
        while (parent instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) parent;
            if (group.getId() == 16908290 || group.getClass().getName().contains("DecorView")) {
                break;
            }
            group.getLocationInWindow(location);
            if (location[1] <= 24) {
                container = group;
                break;
            }
            parent = group.getParent();
        }
        if (container == null) {
            if (!(view.getBackground() instanceof ce) || !badge.equals(e.get(view))) {
                view.setBackground(new ce(bitmap, b()));
                e.put(view, badge);
                f.put(view, new WeakReference(view));
            }
            return;
        }
        int[] viewLocation = new int[2];
        int[] containerLocation = new int[2];
        view.getLocationInWindow(viewLocation);
        container.getLocationInWindow(containerLocation);
        int offset = viewLocation[1] - containerLocation[1];
        ee style = b();
        Map baselines = g;
        Integer baseline = (Integer) baselines.get(view);
        if (baseline == null) {
            baseline = Integer.valueOf(offset);
            baselines.put(view, baseline);
        }
        int shift = Math.min(0, offset - baseline.intValue());
        float width = container.getWidth();
        style.getClass();
        int height = Math.max(1, Math.round(width * 0.9292929f)) + shift;
        Map hosts = f;
        WeakReference previousRef = (WeakReference) hosts.get(view);
        View previous = previousRef != null ? (View) previousRef.get() : null;
        if (previous != null && previous != container) {
            if (previous.getBackground() instanceof de) {
                previous.setBackground(((de) previous.getBackground()).a);
            } else if (previous.getBackground() instanceof ce) {
                previous.setBackground(null);
            }
            baselines.remove(view);
        }
        Drawable current = container.getBackground();
        ce layer;
        if ((current instanceof de) && ((de) current).b.a == bitmap) {
            layer = ((de) current).b;
        } else {
            Drawable original = current instanceof de ? ((de) current).a : current;
            layer = new ce(bitmap, style);
            container.setBackground(new de(original, layer));
        }
        if (layer.f != style) {
            layer.f = style;
            layer.invalidateSelf();
        }
        if (!layer.g || layer.h != shift || layer.i != height) {
            layer.g = true;
            layer.h = shift;
            layer.i = height;
            layer.invalidateSelf();
        }
        e.put(view, badge + "@" + System.identityHashCode(container));
        hosts.put(view, new WeakReference(container));
        h(view);
    }

    public static void b(final View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public final void onGlobalLayout() {
                fe.a(view);
            }
        });
        viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
            @Override
            public final void onScrollChanged() {
                fe.a(view);
            }
        });
        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public final boolean onPreDraw() {
                return fe.e(view);
            }
        });
        view.post(new Runnable() {
            @Override
            public final void run() {
                fe.a(view);
            }
        });
    }

    public static  boolean e(View view) {
        h(view);
        return true;
    }

    public static void h(View view) {
        int i2;
        int iAlpha;
        int i3;
        WeakReference weakReference = (WeakReference) f.get(view);
        View view2 = null;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if ((view3 instanceof ViewGroup) && (view3.getBackground() instanceof de)) {
            ce ceVar = ((de) view3.getBackground()).b;
            View viewFindViewById = view3.findViewById(2131383804);
            if (viewFindViewById == null) {
                viewFindViewById = view3.getRootView().findViewById(2131383804);
            }
            if (viewFindViewById != null) {
                Object parent = viewFindViewById.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                    if (!"com.bytedance.tux.navigation.TuxNavBar".equals(view2.getClass().getName())) {
                        view2 = viewFindViewById;
                    }
                } else {
                    view2 = viewFindViewById;
                }
            }
            if (view2 == null || !(view2.getBackground() instanceof ColorDrawable)) {
                i2 = 0;
                iAlpha = 0;
                i3 = 0;
            } else {
                int color = ((ColorDrawable) view2.getBackground()).getColor();
                i2 = (-16777216) | color;
                iAlpha = Color.alpha(color);
                int[] iArr = new int[2];
                view2.getLocationInWindow(iArr);
                int i4 = iArr[1];
                view3.getLocationInWindow(iArr);
                i3 = i4 - iArr[1];
            }
            if (ceVar.j == i2 && ceVar.k == iAlpha && ceVar.l == i3) {
                return;
            }
            ceVar.j = i2;
            ceVar.k = iAlpha;
            ceVar.l = i3;
            ceVar.invalidateSelf();
        }
    }

    public static ee b() {
        ee eeVar;
        ee eeVar2 = j;
        if (eeVar2 != null) {
            return eeVar2;
        }
        synchronized (fe.class) {
            eeVar = j;
            if (eeVar == null) {
                eeVar = ee.e;
                try {
                    e9 e9Var = ma.a;
                    if (Boolean.TRUE.equals(e9Var.a(Class.forName(e9Var.a.b)).get(null))) {
                        eeVar = ee.d;
                    }
                } catch (Throwable th) {
                    String decrypt = "Failed to resolve profile_left_align; using centered profile";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                }
                j = eeVar;
            }
        }
        return eeVar;
    }

    public static byte[] b(String str) {
        String a2 = Main.userAgent("ProfileBanner");
        AtomicBoolean atomicBoolean = t.a;
        return t.a(str, a2, null, 25165824, MapsKt.emptyMap()).b;
    }

    public static void b(File file) {
        File parentFile = file != null ? file.getParentFile() : null;
        File[] listFiles = parentFile != null ? parentFile.listFiles(new FileFilter() {
            @Override
            public final boolean accept(File file2) {
                return fe.a(file2);
            }
        }) : null;
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        long j2 = 0;
        for (File file2 : listFiles) {
            j2 += Math.max(0L, file2.length());
        }
        if (j2 <= 67108864) {
            return;
        }
        Arrays.sort(listFiles, Comparator.comparingLong(new ToLongFunction() {
            @Override
            public final long applyAsLong(Object obj) {
                long lastModified;
                lastModified = ((File) obj).lastModified();
                return lastModified;
            }
        }));
        for (File file3 : listFiles) {
            if (j2 <= 67108864) {
                return;
            }
            if (file == null || !file.equals(file3)) {
                long max = Math.max(0L, file3.length());
                if (file3.delete()) {
                    j2 -= max;
                }
            }
        }
    }

    public static Method a() {
        if (!i) {
            synchronized (fe.class) {
                if (!i) {
                    try {
                        h = Class.forName("androidx.fragment.app.FragmentManager").getMethod("findFragment", View.class);
                    } catch (Throwable th) {
                        h = null;
                    }
                    i = true;
                }
            }
        }
        return h;
    }

    public static void a(Context context, final String str, View view) {
        if (c.get(str) == null && d.putIfAbsent(str, Boolean.TRUE) == null) {
            final Context applicationContext = context.getApplicationContext();
            final WeakReference weakReference = new WeakReference(view);
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    fe.a(str, applicationContext, weakReference);
                }
            }, "profile-banner-" + Integer.toHexString(str.hashCode())).start();
        }
    }

    public static void a(String str, Context context, WeakReference weakReference) {
        Bitmap bitmap = null;
        try {
            try {
                if (str.startsWith("asset:")) {
                    InputStream open = ResourceOverlay.open(context, str.substring("asset:".length()));
                    Bitmap a2;
                    try (InputStream inputStream = open) {
                        a2 = w4.a(a(inputStream), 1280);
                    }
                    bitmap = a2;
                } else {
                    bitmap = a(context, str);
                }
                if (bitmap != null) {
                    c.put(str, bitmap);
                }
            } catch (Throwable th) {
                g7.a(6, g7.a("Load failed for %s", new Object[]{str}), th);
            }
        } finally {
            d.remove(str);
        }
        if (bitmap == null) {
            return;
        }
        final View view = (View) weakReference.get();
        if (view != null) {
            view.post(new Runnable() {
                @Override
                public final void run() {
                    fe.a(view);
                }
            });
        }
    }

    public static byte[] a(final String str) {
        return (byte[]) t.a(new Callable() {
            @Override
            public final Object call() {
                return fe.b(str);
            }
        });
    }

    public static Bitmap a(Context context, String str) {
        File cacheDir = context.getCacheDir() != null ? context.getCacheDir() : context.getFilesDir();
        Bitmap bitmap = null;
        File file = cacheDir == null ? null : new File(new File(cacheDir, "tty_banners"), r6.a(str.getBytes(StandardCharsets.UTF_8)) + new String(a));
        boolean z = file != null && file.exists() && file.length() > 0;
        if (z && System.currentTimeMillis() - file.lastModified() < 10800000) {
            Bitmap a2 = w4.a(file, 1280);
            if (a2 != null) {
                b(file);
            }
            if (a2 != null) {
                return a2;
            }
        }
        try {
            byte[] a3 = a(str);
            if (a3 == null || a3.length == 0) {
                if (!z) {
                    return null;
                }
                Bitmap a4 = w4.a(file, 1280);
                if (a4 != null) {
                    b(file);
                }
                return a4;
            }
            Bitmap a5 = w4.a(a3, 1280);
            if (a5 != null && file != null) {
                try {
                    w4.a(file, a5);
                    b(file);
                    return a5;
                } catch (IOException e2) {
                    g7.a(6, g7.a("Cache write failed for %s: %s", new Object[]{r6.a(str.getBytes(StandardCharsets.UTF_8)), e2.getMessage()}), null);
                }
            }
            return a5;
        } catch (Exception e3) {
            if (z && (bitmap = w4.a(file, 1280)) != null) {
                b(file);
            }
            if (bitmap != null) {
                return bitmap;
            }
            throw e3;
        }
    }

    public static  boolean a(File file) {
        return file.isFile() && file.getName().endsWith(new String(a));
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            int read;
            try {
                read = inputStream.read(bArr);
            } catch (IOException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            if (read != -1) {
                if (byteArrayOutputStream.size() <= 25165824 - read) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    throw new IOException(d3.a("lsW8oallhODsQeo4cPI36s+6rDDG3KMXlmp42oPNpFc=", "iu4LEplXp7iJCGWY", "aes", new StringBuilder().append("Banner image exceeds ").append(25165824)));
                }
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
