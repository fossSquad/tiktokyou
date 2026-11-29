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

    public static void a(android.view.View r12) {

        throw new UnsupportedOperationException("Method not decompiled: Z.fe.a(android.view.View):void");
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

    public static void h(android.view.View r6) {
        /*
            java.util.Map r0 = Z.fe.f
            java.lang.Object r6 = r0.get(r6)
            java.lang.ref.WeakReference r6 = (java.lang.ref.WeakReference) r6
            r0 = 0
            if (r6 == 0) goto L12
            java.lang.Object r6 = r6.get()
            android.view.View r6 = (android.view.View) r6
            goto L13
        L12:
            r6 = r0
        L13:
            boolean r1 = r6 instanceof android.view.ViewGroup
            if (r1 == 0) goto La4
            android.graphics.drawable.Drawable r1 = r6.getBackground()
            boolean r1 = r1 instanceof Z.de
            if (r1 != 0) goto L21
            goto La4
        L21:
            android.graphics.drawable.Drawable r1 = r6.getBackground()
            Z.de r1 = (Z.de) r1
            Z.ce r1 = r1.b
            r2 = 2131383804(0x7f0a55fc, float:1.8387992E38)
            android.view.View r3 = r6.findViewById(r2)
            if (r3 != 0) goto L3a
            android.view.View r3 = r6.getRootView()
            android.view.View r3 = r3.findViewById(r2)
        L3a:
            if (r3 != 0) goto L3d
            goto L61
        L3d:
            android.view.ViewParent r0 = r3.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L60
            android.view.View r0 = (android.view.View) r0
            java.lang.String r2 = "oX2xiHYtAyV3U2JI"
            java.lang.String r4 = "aes"
            java.lang.String r5 = "dVqAMdXhmeBOFA5lQgzdmDtfKXjU+SddgDwHRpOdF9Y4/hYH0w0MUFKjqiVpJpDxb1M/aNyrOUAyo5qCFs6haQ=="
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r2, r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L60
            goto L61
        L60:
            r0 = r3
        L61:
            if (r0 == 0) goto L8c
            android.graphics.drawable.Drawable r2 = r0.getBackground()
            boolean r2 = r2 instanceof android.graphics.drawable.ColorDrawable
            if (r2 == 0) goto L8c
            android.graphics.drawable.Drawable r2 = r0.getBackground()
            android.graphics.drawable.ColorDrawable r2 = (android.graphics.drawable.ColorDrawable) r2
            int r2 = r2.getColor()
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3 = r3 | r2
            int r2 = android.graphics.Color.alpha(r2)
            r4 = 2
            int[] r4 = new int[r4]
            r0.getLocationInWindow(r4)
            r0 = 1
            r5 = r4[r0]
            r6.getLocationInWindow(r4)
            r6 = r4[r0]
            int r5 = r5 - r6
            goto L8f
        L8c:
            r3 = 0
            r2 = r3
            r5 = r2
        L8f:
            int r6 = r1.j
            if (r6 != r3) goto L9b
            int r6 = r1.k
            if (r6 != r2) goto L9b
            int r6 = r1.l
            if (r6 == r5) goto La4
        L9b:
            r1.j = r3
            r1.k = r2
            r1.l = r5
            r1.invalidateSelf()
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.fe.h(android.view.View):void");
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
        final View view;
        Bitmap bitmap = null;
        try {
            if (str.startsWith("asset:")) {
                InputStream open = ResourceOverlay.open(context, str.substring("asset:".length()));
                try {
                    Bitmap a2 = w4.a(a(open), 1280);
                    open.close();
                    bitmap = a2;
                } finally {
                }
            } else {
                bitmap = a(context, str);
            }
            if (bitmap != null) {
                c.put(str, bitmap);
            }
        } finally {
            try {
                if (bitmap == null) {
                    return;
                }
                view.post(new Runnable() {
                    @Override
                    public final void run() {
                        fe.a(view);
                    }
                });
            } finally {
            }
        }
        if (bitmap == null && (view = (View) weakReference.get()) != null) {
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

    public static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            int read = inputStream.read(bArr);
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
