package com.windukk.stable;

import a.f;
import a.i;
import a.k;
import android.content.Context;
import android.net.Uri;
import c.e;
import c.h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public final class DynamicUpdates {
    public static final long MAX_PACKAGE_BYTES = 201326592;

    public static void a(final Context context, i iVar, File file) {
        File c2 = iVar.c();
        try {
            final h a2 = c.i.a(file, c2, "release", a(context));
            iVar.a(c2, a2.f41a.f34b, new f() {
                @Override
                public final void run() {
                    k.a(context, a2.f41a.f);
                }
            });
        } catch (Throwable th) {
            i.c(c2);
            throw th;
        }
    }

    public static DynamicStatus getStatus(Context context) {
        return new i(context).o();
    }

    public static long highestAcceptedVersion(Context context) {
        return new i(context).g();
    }

    public static void importFile(Context context, Uri uri) {
        File createTempFile = File.createTempFile("tty-dynamic-import-", ".tmp", context.getCacheDir());
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                if (openInputStream != null) {
                    a(openInputStream, createTempFile);
                    openInputStream.close();
                    importPackage(context, createTempFile);
                    return;
                }
                throw new IOException("Cannot open selected file");
            } finally {
            }
        } finally {
            createTempFile.delete();
        }
    }

    public static void importPackage(Context context, File file) {
        if (file != null && file.isFile()) {
            i iVar = new i(context);
            boolean z = false;
            if (file.length() >= 4) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    if (fileInputStream.read() == 100 && fileInputStream.read() == 101 && fileInputStream.read() == 120) {
                        if (fileInputStream.read() == 10) {
                            z = true;
                        }
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (!z) {
                a(context, iVar, file);
                return;
            }
            throw new IOException("Raw dex import is disabled in release builds");
        }
        throw new IOException("Package does not exist");
    }

    public static long otaVersionFloor(Context context) {
        long g;
        i iVar = new i(context);
        synchronized (iVar) {
            g = iVar.g();
            if (g > 0) {
                if (iVar.a(g)) {
                    g--;
                }
            }
        }
        return g;
    }

    public static void preview(Context context, Uri uri) {
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        try {
            if (openInputStream != null) {
                e a2 = c.i.a(openInputStream);
                c.i.a(a2, "release");
                c.i.a(a2, "release");
                if (1797959742 == a2.f35c) {
                    new i(context).b(a2.f34b);
                    openInputStream.close();
                    return;
                }
                throw new IOException("Stable API mismatch: expected " + 1797959742 + ", package is " + a2.f35c);
            }
            throw new IOException("Cannot open selected file");
        } catch (Throwable th) {
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void scheduleBundled(Context context) {
        i iVar = new i(context);
        synchronized (iVar) {
            iVar.f();
            i.c(iVar.k());
            i.b(new File(iVar.f15b, "force_bundled"), "1");
        }
    }

    public static void scheduleRollback(Context context) {
        i iVar = new i(context);
        synchronized (iVar) {
            if (iVar.j(iVar.l())) {
                File c2 = iVar.c();
                i.a(iVar.l(), c2);
                new File(c2, "healthy").delete();
                iVar.a(c2);
            } else {
                throw new IOException("No previous compatible healthy dynamic dex");
            }
        }
    }

    public static int stableApiVersion() {
        return 1797959742;
    }

    public static long workingDynamicVersion(Context context) {
        long i;
        i iVar = new i(context);
        synchronized (iVar) {
            iVar.f();
            File a2 = iVar.a();
            if (!i.e(a2).isEmpty() && iVar.b(a2)) {
                i = i.i(iVar.a());
            } else {
                i = iVar.j(iVar.l()) ? i.i(iVar.l()) : iVar.e();
            }
        }
        return i;
    }

    public static byte[] a(Context context) {
        InputStream open = context.getAssets().open("tty/public_key.der");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    open.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void a(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[65536];
            long j = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    return;
                } else {
                    j += read;
                    if (j <= MAX_PACKAGE_BYTES) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        throw new IOException("Selected file is too large");
                    }
                }
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
