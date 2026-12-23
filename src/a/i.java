package a;

import Z.SneakyThrow;
import android.content.Context;
import com.windukk.stable.DynamicStatus;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;
import ni.shikatu.kotlinx.serialization.json.internal.AbstractJsonLexerKt;

public final class i {
    public static final Object e;

    /* renamed from: a, reason: collision with root package name */
    public final Context f14a;

    /* renamed from: b, reason: collision with root package name */
    public final File f15b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16c = "release";
    public final int d = 1797959742;

    static {
        e = new Object();
    }

    public i(Context context) {
        this.f14a = context;
        this.f15b = new File(context.getNoBackupFilesDir(), "tty_dynamic");
    }

    public static List e(File file) throws IOException {
        if (!file.isDirectory()) {
            return Collections.EMPTY_LIST;
        }
        File[] listFiles = file.listFiles(new FileFilter() {
            @Override
            public final boolean accept(File file2) {
                return i.f(file2);
            }
        });
        if (listFiles != null && listFiles.length != 0) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, listFiles);
            arrayList.sort(Comparator.comparingInt(new ToIntFunction() {
                @Override
                public final int applyAsInt(Object obj) {
                    int a2;
                    a2 = i.a(((File) obj).getName());
                    return a2;
                }
            }));
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((File) obj).getName());
            }
            a(arrayList2);
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public static boolean f(File file) {
        String name;
        return file.isFile() && (name = file.getName()) != null && name.matches("classes(?:[2-9][0-9]*)?\\.dex");
    }

    public final File a() {
        return new File(this.f15b, "active");
    }

    public final File b() {
        return new File(this.f15b, "startup_attempt");
    }

    public final synchronized File c() throws IOException {
        File file;
        f();
        file = new File(this.f15b, "pending.tmp");
        c(file);
        if (!file.mkdirs()) {
            throw new IOException("Cannot create pending staging directory");
        }
        return file;
    }

    public final a.g d() {

        throw new UnsupportedOperationException("Method not decompiled: a.i.d():a.g");
    }

    public final synchronized long g() throws IOException {
        long i;
        f();
        File a2 = a();
        if (!e(a2).isEmpty() && b(a2)) {
            i = i(a());
        } else {
            i = j(l()) ? i(l()) : e();
        }
        if (new File(this.f15b, "highest_accepted_version").isFile()) {
            try {
                i = Math.max(i, Long.parseLong(new String(Files.readAllBytes(new File(this.f15b, "highest_accepted_version").toPath()), StandardCharsets.US_ASCII).trim()));
            } catch (NumberFormatException e2) {
                throw new IOException("Invalid highest accepted dynamic version", e2);
            }
        }
        File[] fileArr = {k(), a(), l()};
        for (int i2 = 0; i2 < 3; i2++) {
            File file = fileArr[i2];
            if (b(file)) {
                i = Math.max(i, i(file));
            }
        }
        return i;
    }

    public final  long h() throws IOException {
        return i(a());
    }

    public final  long i() throws IOException {
        return i(l());
    }

    public final  long j() throws IOException {
        return i(k());
    }

    public final File k() {
        return new File(this.f15b, "pending");
    }

    public final File l() {
        return new File(this.f15b, "previous");
    }

    public final synchronized g m() throws IOException {
        int parseInt;
        f();
        int i = 0;
        if (b().exists()) {
            if (a().exists() && !j(a())) {
                File a2 = a();
                String decrypt = "startup-crash";
                File n = n();
                if (n.isFile()) {
                    try {
                        parseInt = Integer.parseInt(new String(Files.readAllBytes(n.toPath()), StandardCharsets.US_ASCII).trim());
                    } catch (NumberFormatException e2) {
                        throw new IOException("Invalid startup crash count", e2);
                    }
                } else {
                    parseInt = 0;
                }
                int i2 = parseInt + 1;
                if (i2 >= 3) {
                    a(a2, decrypt);
                    b().delete();
                    n().delete();
                } else {
                    b(n(), Integer.toString(i2));
                    b().delete();
                }
            } else {
                b().delete();
            }
        }
        if (new File(this.f15b, "force_bundled").exists()) {
            c(k());
            if (a().isDirectory()) {
                File a3 = a();
                File l = l();
                c(l);
                b(a3, l);
            }
            new File(this.f15b, "force_bundled").delete();
            return d();
        }
        if (k().isDirectory() && !b(k())) {
            a(k(), "incompatible-pending");
        }
        if (k().isDirectory()) {
            if (a().isDirectory() && j(a())) {
                File a4 = a();
                File l2 = l();
                c(l2);
                b(a4, l2);
            } else {
                a(a(), "unhealthy-active");
            }
            b(k(), a());
            b().delete();
            n().delete();
            b(b(), "active");
            String decrypt2 = "pending";
            File a5 = a();
            List d = d(a5);
            e.a(d);
            return new g(decrypt2, d, a5, true, a(d));
        }
        if (j(a())) {
            String decrypt3 = "active";
            File a6 = a();
            List d2 = d(a6);
            e.a(d2);
            return new g(decrypt3, d2, a6, false, a(d2));
        }
        File n2 = n();
        if (n2.isFile()) {
            try {
                i = Integer.parseInt(new String(Files.readAllBytes(n2.toPath()), StandardCharsets.US_ASCII).trim());
            } catch (NumberFormatException e3) {
                throw new IOException("Invalid startup crash count", e3);
            }
        }
        if (i > 0 && i < 3 && a().isDirectory() && b(a()) && !e(a()).isEmpty()) {
            b(b(), "active");
            String decrypt4 = "active";
            File a7 = a();
            List d3 = d(a7);
            e.a(d3);
            return new g(decrypt4, d3, a7, true, a(d3));
        }
        if (a().exists()) {
            a(a(), "unhealthy-active");
        }
        if (j(l())) {
            String decrypt5 = "previous";
            File l3 = l();
            List d4 = d(l3);
            e.a(d4);
            return new g(decrypt5, d4, l3, false, a(d4));
        }
        if (l().exists()) {
            a(l(), "unhealthy-previous");
        }
        return d();
    }

    public final File n() {
        return new File(this.f15b, "startup_crashes");
    }

    public final synchronized DynamicStatus o() throws IOException {
        String str;
        String a2;
        String a3;
        String a4;
        boolean exists;
        long j;
        long j2;
        long j3;
        long j4;
        f();
        str = d().e;
        List e2 = e(a());
        a2 = e2.isEmpty() ? null : a(e2);
        List e3 = e(l());
        a3 = e3.isEmpty() ? null : a(e3);
        List e4 = e(k());
        a4 = e4.isEmpty() ? null : a(e4);
        exists = b().exists();
        j = 0;
        try {
            j2 = new h() {
                @Override
                public final long a() {
                    try {
                        return i.this.e();
                    } catch (IOException sneaky) {
                        throw SneakyThrow.sneakyThrow(sneaky);
                    }
                }
            }.a();
        } catch (IOException e5) {
            j2 = 0;
        }
        try {
            j3 = new h() {
                @Override
                public final long a() {
                    try {
                        return i.this.h();
                    } catch (IOException sneaky) {
                        throw SneakyThrow.sneakyThrow(sneaky);
                    }
                }
            }.a();
        } catch (IOException e6) {
            j3 = 0;
        }
        try {
            j4 = new h() {
                @Override
                public final long a() {
                    try {
                        return i.this.i();
                    } catch (IOException sneaky) {
                        throw SneakyThrow.sneakyThrow(sneaky);
                    }
                }
            }.a();
        } catch (IOException e7) {
            j4 = 0;
        }
        try {
            j = new h() {
                @Override
                public final long a() {
                    try {
                        return i.this.j();
                    } catch (IOException sneaky) {
                        throw SneakyThrow.sneakyThrow(sneaky);
                    }
                }
            }.a();
        } catch (IOException e8) {
        }
        return new DynamicStatus(str, a2, a3, a4, exists, j2, j3, j4, j);
    }

    public static void h(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                h(file2);
            }
        }
        if (file.isFile()) {
            file.setReadOnly();
        }
    }

    public static long i(File file) throws IOException {
        File file2 = new File(file, "manifest.json");
        if (file2.isFile()) {
            return c.e.a(Files.readAllBytes(file2.toPath())).f34b;
        }
        return 0L;
    }

    public final boolean a(long j) throws IOException {
        if (j <= 0 || !new File(this.f15b, "highest_accepted_version").isFile()) {
            return false;
        }
        try {
            if (Long.parseLong(new String(Files.readAllBytes(new File(this.f15b, "highest_accepted_version").toPath()), StandardCharsets.US_ASCII).trim()) != j) {
                return false;
            }
            File[] fileArr = {k(), a(), l()};
            for (int i = 0; i < 3; i++) {
                File file = fileArr[i];
                if (file.isDirectory() && b(file) && i(file) == j) {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException e2) {
            throw new IOException("Invalid highest accepted dynamic version", e2);
        }
    }

    public final void b(long j) throws IOException {
        synchronized (e) {
            f();
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f15b, "verified_install.lock"), "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    FileLock lock = channel.lock();
                    try {
                        c(j);
                        if (lock != null) {
                            lock.close();
                        }
                        channel.close();
                        randomAccessFile.close();
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
    }

    public final boolean j(File file) throws IOException {
        return !e(file).isEmpty() && new File(file, "healthy").isFile() && b(file);
    }

    public final void f() throws IOException {
        if (!this.f15b.isDirectory() && !this.f15b.mkdirs()) {
            throw new IOException("Cannot create dynamic store");
        }
    }

    public final boolean c(long j) throws IOException {
        long g = g();
        boolean z = j == g && a(g);
        if (z || j > g) {
            return z;
        }
        throw new IOException("Dynamic version " + j + " is not newer than the accepted version " + g);
    }

    public static void c(File file, String str) throws IOException {
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(str.getBytes(StandardCharsets.US_ASCII));
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            try {
                Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e2) {
                Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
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

    public final synchronized void a(g gVar) throws IOException {
        if (gVar.f13c != null) {
            b(new File(gVar.f13c, "healthy"), gVar.e);
        }
        b().delete();
        n().delete();
    }

    public final long e() throws IOException {
        Context context = this.f14a;
        if (context == null) {
            return 0L;
        }
        InputStream open = context.getAssets().open("tty/bundled/manifest.json");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            int i = 0;
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    open.close();
                    c.e a2 = c.e.a(byteArray);
                    if (this.f16c.equals(a2.f33a) && this.d == a2.f35c) {
                        return a2.f34b;
                    }
                    throw new IOException("Bundled dex manifest is incompatible");
                }
                i += read;
                if (i <= 262144) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    throw new IOException("Bundled dex manifest is too large");
                }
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

    public final synchronized void a(g gVar, Throwable th) {
        int parseInt;
        if (gVar.f13c == null) {
            b().delete();
            n().delete();
            return;
        }
        try {
            b(new File(gVar.f13c, "failure.txt"), th.toString());
            File file = gVar.f13c;
            String decrypt = "entrypoint";
            File n = n();
            if (n.isFile()) {
                try {
                    parseInt = Integer.parseInt(new String(Files.readAllBytes(n.toPath()), StandardCharsets.US_ASCII).trim());
                } catch (NumberFormatException e2) {
                    throw new IOException("Invalid startup crash count", e2);
                }
            } else {
                parseInt = 0;
            }
            int i = parseInt + 1;
            if (i >= 3) {
                a(file, decrypt);
                b().delete();
                n().delete();
            } else {
                b(n(), Integer.toString(i));
                b().delete();
            }
        } catch (IOException e3) {
        }
    }

    public final boolean b(File file) {
        if (this.f16c == null || !file.isDirectory()) {
            return true;
        }
        File file2 = new File(file, "manifest.json");
        if (!file2.isFile()) {
            return false;
        }
        try {
            c.e a2 = c.e.a(Files.readAllBytes(file2.toPath()));
            if (this.f16c.equals(a2.f33a)) {
                if (this.d == a2.f35c) {
                    return true;
                }
            }
            return false;
        } catch (IOException e2) {
            return false;
        }
    }

    public static void c(File file) throws IOException {
        if (file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    c(file2);
                }
            }
            if (!file.delete()) {
                throw new IOException("Cannot delete " + file);
            }
        }
    }

    public static void b(File file, String str) throws IOException {
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IOException("Cannot create state directory");
        }
        Files.write(file.toPath(), str.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
    }

    public static void b(File file, File file2) throws IOException {
        File parentFile = file2.getParentFile();
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IOException("Cannot create destination");
        }
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException e2) {
            Files.move(file.toPath(), file2.toPath(), new CopyOption[0]);
        }
    }

    public final void a(java.io.File r9, long r10, a.f r12) {

        throw new UnsupportedOperationException("Method not decompiled: a.i.a(java.io.File, long, a.f):void");
    }

    public final synchronized void a(File file) throws IOException {
        e.a(d(file));
        c(k());
        b(file, k());
        h(k());
        if (new File(this.f15b, "force_bundled").exists() && !new File(this.f15b, "force_bundled").delete()) {
            throw new IOException("Cannot cancel the bundled dex request");
        }
    }

    public static int a(String str) {
        if ("classes.dex".equals(str)) {
            return 1;
        }
        return Integer.parseInt(str.substring("classes".length(), str.length() - ".dex".length()));
    }

    public static void a(ArrayList arrayList) throws IOException {
        if (!arrayList.isEmpty()) {
            int i = 0;
            while (i < arrayList.size()) {
                String decrypt = i == 0 ? "classes.dex" : "classes" + (i + 1) + ".dex";
                if (!decrypt.equals(arrayList.get(i))) {
                    throw new IOException(new StringBuilder().append("Non-sequential dex set; expected ").append(decrypt).toString());
                }
                i++;
            }
            return;
        }
        throw new IOException("Bundled dex set is empty");
    }

    public static String a(List list) throws IOException {
        FileInputStream fileInputStream;
        if (list.size() == 1) {
            fileInputStream = new FileInputStream((File) list.get(0));
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            String a2 = b.a.a(messageDigest.digest());
                            fileInputStream.close();
                            return a2;
                        }
                        messageDigest.update(bArr, 0, read);
                    }
                } finally {
                }
            } catch (NoSuchAlgorithmException e2) {
                throw new AssertionError(e2);
            }
        } else {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file = (File) it.next();
                StringBuilder append = sb.append(file.getName()).append(AbstractJsonLexerKt.COLON);
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                        byte[] bArr2 = new byte[65536];
                        while (true) {
                            int read2 = fileInputStream.read(bArr2);
                            if (read2 == -1) {
                                break;
                            }
                            messageDigest2.update(bArr2, 0, read2);
                        }
                        String a3 = b.a.a(messageDigest2.digest());
                        fileInputStream.close();
                        append.append(a3).append('\n');
                    } finally {
                    }
                } catch (NoSuchAlgorithmException e3) {
                    throw new AssertionError(e3);
                }
            }
            try {
                return b.a.a(MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(StandardCharsets.UTF_8)));
            } catch (NoSuchAlgorithmException e4) {
                throw new AssertionError(e4);
            }
        }
    }

    public final void a(File file, String str) throws IOException {
        if (file.exists()) {
            File file2 = new File(new File(this.f15b, "quarantine"), System.currentTimeMillis() + "-" + str);
            File parentFile = file2.getParentFile();
            if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                throw new IOException("Cannot create quarantine");
            }
            b(file, file2);
        }
    }

    public static void a(File file, File file2) throws IOException {
        if (file.isDirectory()) {
            if (!file2.isDirectory() && !file2.mkdirs()) {
                throw new IOException("Cannot copy directory");
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file3 : listFiles) {
                    if (!file3.getName().equals("healthy")) {
                        a(file3, new File(file2, file3.getName()));
                    }
                }
                return;
            }
            return;
        }
        Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    public static List d(File file) throws IOException {
        List e2 = e(file);
        if (e2.isEmpty()) {
            throw new IOException("Dynamic dex set is empty in " + file);
        }
        return e2;
    }
}
