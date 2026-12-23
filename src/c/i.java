package c;

import com.vapro.vae.stringfog.StringFogRuntime;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import ni.shikatu.kotlinx.serialization.json.internal.AbstractJsonLexerKt;

public abstract class i {
    public static e a(InputStream inputStream) {
        ZipEntry nextEntry;
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream));
        do {
            try {
                nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                } else {
                    zipInputStream.close();
                    throw new IOException("Missing manifest.json");
                }
            } catch (Throwable th) {
                try {
                    zipInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } while (!"manifest.json".equals(nextEntry.getName().replace(AbstractJsonLexerKt.STRING_ESC, '/')));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int read = zipInputStream.read(bArr);
            if (read == -1) {
                e a2 = e.a(byteArrayOutputStream.toByteArray());
                zipInputStream.close();
                return a2;
            }
            i += read;
            if (i <= 524288) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                throw new IOException("manifest.json is too large");
            }
        }
    }

    public static void a(e eVar, String str) {
        if (!str.equals(eVar.f33a)) {
            throw new IOException("Variant mismatch: expected " + str + ", package is " + eVar.f33a);
        }
    }

    public static h a(File file, File file2, String str, byte[] bArr) {
        FileInputStream fileInputStream;
        LinkedHashSet linkedHashSet;
        if (file.isFile()) {
            if (!file2.isDirectory() && !file2.mkdirs()) {
                throw new IOException("Cannot create staging directory");
            }
            ZipFile zipFile = new ZipFile(file);
            try {
                LinkedHashMap a2 = a(zipFile);
                String decrypt = "manifest.json";
                ZipEntry zipEntry = (ZipEntry) a2.get(decrypt);
                if (zipEntry != null) {
                    byte[] a3 = a(zipFile, zipEntry, 524288);
                    e a4 = e.a(a3);
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    Iterator it = a4.d.iterator();
                    while (it.hasNext()) {
                        linkedHashSet2.add(((d) it.next()).f31b);
                    }
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    for (String str2 : a2.keySet()) {
                        if (str2.matches("classes(?:[2-9][0-9]*)?\\.dex")) {
                            linkedHashSet3.add(str2);
                        }
                    }
                    if (linkedHashSet3.equals(linkedHashSet2)) {
                        a(a4, str);
                        a(a4, str);
                        if (1797959742 == a4.f35c) {
                            String decrypt2 = "signature.der";
                            ZipEntry zipEntry2 = (ZipEntry) a2.get(decrypt2);
                            if (zipEntry2 != null) {
                                a(a3, a(zipFile, zipEntry2, 4096), bArr);
                                LinkedHashSet<String> linkedHashSet4 = new LinkedHashSet();
                                for (String str3 : a2.keySet()) {
                                    if (!str3.equals("manifest.json") && !str3.equals("signature.der")) {
                                        linkedHashSet4.add(str3);
                                    }
                                }
                                if (linkedHashSet4.equals(a4.e.keySet())) {
                                    for (String str4 : linkedHashSet4) {
                                        InputStream inputStream = zipFile.getInputStream((ZipEntry) a2.get(str4));
                                        try {
                                            g gVar = new g(inputStream);
                                            try {
                                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                byte[] bArr2 = new byte[65536];
                                                while (true) {
                                                    int read = gVar.read(bArr2);
                                                    linkedHashSet = linkedHashSet4;
                                                    if (read == -1) {
                                                        break;
                                                    }
                                                    messageDigest.update(bArr2, 0, read);
                                                    linkedHashSet4 = linkedHashSet;
                                                }
                                                if (!b.a.a((String) a4.e.get(str4), b.a.a(messageDigest.digest()))) {
                                                    throw new IOException("Hash mismatch for " + str4);
                                                }
                                                if (inputStream == null) {
                                                    linkedHashSet4 = linkedHashSet;
                                                } else {
                                                    inputStream.close();
                                                    linkedHashSet4 = linkedHashSet;
                                                }
                                            } catch (NoSuchAlgorithmException e) {
                                                throw new AssertionError(e);
                                            }
                                        } finally {
                                        }
                                    }
                                    LinkedHashSet<String> linkedHashSet5 = linkedHashSet4;
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it2 = a4.d.iterator();
                                    while (it2.hasNext()) {
                                        d dVar = (d) it2.next();
                                        File file3 = new File(file2, dVar.f30a);
                                        String str5 = dVar.f31b;
                                        ZipEntry zipEntry3 = (ZipEntry) a2.get(str5);
                                        if (zipEntry3 != null) {
                                            a(zipFile.getInputStream(zipEntry3), file3);
                                            byte[] bArr3 = a3;
                                            e eVar = a4;
                                            if (file3.length() == dVar.d) {
                                                FileInputStream fileInputStream2 = new FileInputStream(file3);
                                                try {
                                                    String str6 = dVar.f32c;
                                                    try {
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        Iterator it3 = it2;
                                                        byte[] bArr4 = new byte[65536];
                                                        while (true) {
                                                            int read2 = fileInputStream2.read(bArr4);
                                                            fileInputStream = fileInputStream2;
                                                            if (read2 == -1) {
                                                                break;
                                                            }
                                                            try {
                                                                messageDigest2.update(bArr4, 0, read2);
                                                                fileInputStream2 = fileInputStream;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                Throwable th2 = th;
                                                                try {
                                                                    fileInputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    th2.addSuppressed(th3);
                                                                    throw th2;
                                                                }
                                                            }
                                                        }
                                                        if (b.a.a(str6, b.a.a(messageDigest2.digest()))) {
                                                            fileInputStream.close();
                                                            arrayList.add(file3);
                                                            it2 = it3;
                                                            a3 = bArr3;
                                                            a4 = eVar;
                                                        } else {
                                                            throw new IOException("Target dex SHA-256 mismatch for " + dVar.f30a);
                                                        }
                                                    } catch (NoSuchAlgorithmException e2) {
                                                        throw new AssertionError(e2);
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    fileInputStream = fileInputStream2;
                                                }
                                            } else {
                                                throw new IOException("Target dex size mismatch for " + dVar.f30a);
                                            }
                                        } else {
                                            throw new IOException("Missing " + str5);
                                        }
                                    }
                                    byte[] bArr5 = a3;
                                    e eVar2 = a4;
                                    a.e.a(arrayList);
                                    File file4 = new File(file2, "resources");
                                    for (String str7 : linkedHashSet5) {
                                        if (str7.startsWith("resources/")) {
                                            String substring = str7.substring("resources/".length());
                                            if (!substring.isEmpty()) {
                                                File a5 = a(file4, substring);
                                                a(zipFile.getInputStream((ZipEntry) a2.get(str7)), a5);
                                                a5.setReadOnly();
                                            } else {
                                                throw new IOException("Empty resource path");
                                            }
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj = arrayList.get(i);
                                        i++;
                                        ((File) obj).setReadOnly();
                                    }
                                    Files.write(new File(file2, "manifest.json").toPath(), bArr5, new OpenOption[0]);
                                    new File(file2, "manifest.json").setReadOnly();
                                    h hVar = new h(eVar2, arrayList);
                                    zipFile.close();
                                    return hVar;
                                }
                                throw new IOException("Manifest hashes do not exactly cover payload/resources");
                            }
                            throw new IOException("Missing " + decrypt2);
                        }
                        throw new IOException("Stable API mismatch: expected " + 1797959742 + ", package is " + a4.f35c);
                    }
                    throw new IOException("Package dex payloads do not match manifest");
                }
                throw new IOException("Missing " + decrypt);
            } finally {
            }
        } else {
            throw new IOException("Package does not exist");
        }
    }

    public static LinkedHashMap a(ZipFile zipFile) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            String replace = nextElement.getName().replace(AbstractJsonLexerKt.STRING_ESC, '/');
            if (!nextElement.isDirectory()) {
                if (!replace.isEmpty() && !replace.startsWith("/") && !replace.contains("\u0000")) {
                    for (String str : replace.split("/", -1)) {
                        if (str.isEmpty() || str.equals(".") || str.equals("..")) {
                            throw new IOException(a.c.a("i2EftliGzKSMR6KH2vL005PHOEk+hJAz+OJnpV8iM7QdGSlZmin7OoXc/tDQ4iOl", "GFgE5HDiG9lM2FlI", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                        }
                    }
                    if (!replace.equals("manifest.json") && !replace.equals("signature.der") && !replace.matches("classes(?:[2-9][0-9]*)?\\.dex") && !replace.startsWith("resources/")) {
                        throw new IOException(a.c.a("v4GcY/GOfAfI7cmCQ2zz1IMtm8Ptd7+jz0EDH1OnVV5fLB5PuGXmHnhQtxSSIKOP", "3wjtypUqqAIfkX9X", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                    }
                    if (nextElement.getSize() <= 134217728) {
                        if (linkedHashMap.put(replace, nextElement) != null) {
                            throw new IOException(a.c.a("Ivx4rpiipZWs+47qmaa1k8M0SGClbnHVigzo6MKhP7HWMEPt6H/S7satRq68haNM", "PRMYllp0iBS2xihn", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                        }
                    } else {
                        throw new IOException(a.c.a("4TYNSKtOO44cziGsNI4QJ6ilwT28GVJ/KnqXQRMzJkfrzqK2J2X12cRStwiLVqXO", "z13poqMUcJ7mzkoS", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                    }
                } else {
                    throw new IOException(a.c.a("v7CRVsc6/oFL8yCejKybiCRy6BhY2EBQCixFbRRFrRy1xtB12DpOHVNwzXtpgDNN", "c8UIsVT1J6xKqWk3", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                }
            }
        }
        return linkedHashMap;
    }

    public static File a(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath() + File.separator)) {
            File parentFile = file2.getParentFile();
            if (parentFile.isDirectory() || parentFile.mkdirs()) {
                return file2;
            }
            throw new IOException("Cannot create resource directory");
        }
        throw new IOException("Resource path escapes root");
    }

    public static byte[] a(java.util.zip.ZipFile r6, java.util.zip.ZipEntry r7, int r8) {

        throw new UnsupportedOperationException("Method not decompiled: c.i.a(java.util.zip.ZipFile, java.util.zip.ZipEntry, int):byte[]");
    }

    public static void a(java.io.InputStream r7, java.io.File r8) {

        throw new UnsupportedOperationException("Method not decompiled: c.i.a(java.io.InputStream, java.io.File):void");
    }

    public static void a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 != null && bArr3.length != 0) {
            PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr3));
            if ((generatePublic instanceof ECPublicKey) && ((ECPublicKey) generatePublic).getParams().getCurve().getField().getFieldSize() == 256) {
                Signature signature = Signature.getInstance("SHA256withECDSA");
                signature.initVerify(generatePublic);
                signature.update(bArr);
                if (!signature.verify(bArr2)) {
                    throw new IOException("Invalid .ttydyn signature");
                }
                return;
            }
            throw new IOException("Dynamic public key must use ECDSA P-256");
        }
        throw new IOException("No dynamic public key");
    }
}
