package c;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import util.PkgBridge;

public abstract class f {
    public static b a(InputStream inputStream) throws IOException {
        try (ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream))) {
            ZipEntry nextEntry;
            do {
                nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    throw new IOException("Missing manifest.json");
                }
            } while (!"manifest.json".equals(nextEntry.getName().replace('\\', '/')));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            int i = 0;
            while (true) {
                int i2 = zipInputStream.read(bArr);
                if (i2 == -1) {
                    return b.a(byteArrayOutputStream.toByteArray());
                }
                i += i2;
                if (i > 524288) {
                    throw new IOException("manifest.json is too large");
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        }
    }

    public static void a(b bVar, String str) throws IOException {
        if (str.equals(bVar.a)) {
            if (1795797831 != bVar.c) {
                throw new IOException("Stable API mismatch: expected " + 1795797831 + ", package is " + bVar.c);
            }
            return;
        }
        throw new IOException("Variant mismatch: expected " + str + ", package is " + bVar.a);
    }

    public static e a(File file, File file2, String str, byte[] bArr) throws IOException, InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (!file.isFile()) {
            throw new IOException("Package does not exist");
        }
        if (!file2.isDirectory() && !file2.mkdirs()) {
            throw new IOException("Cannot create staging directory");
        }
        try (ZipFile zipFile = new ZipFile(file)) {
            LinkedHashMap<String, ZipEntry> linkedHashMapA = a(zipFile);
            String strDecrypt = "manifest.json";
            ZipEntry zipEntry = linkedHashMapA.get(strDecrypt);
            if (zipEntry == null) {
                throw new IOException("Missing " + strDecrypt);
            }
            byte[] bArrA = a(zipFile, zipEntry, 524288);
            b bVarA = b.a(bArrA);
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            for (Object obj : bVarA.d) {
                linkedHashSet.add(((a) obj).b);
            }
            LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<>();
            for (String str2 : linkedHashMapA.keySet()) {
                if (str2.matches("classes(?:[2-9][0-9]*)?\\.dex")) {
                    linkedHashSet2.add(str2);
                }
            }
            if (!linkedHashSet2.equals(linkedHashSet)) {
                throw new IOException("Package dex payloads do not match manifest");
            }
            a(bVarA, str);
            String strDecrypt2 = "signature.der";
            ZipEntry zipEntry2 = linkedHashMapA.get(strDecrypt2);
            if (zipEntry2 == null) {
                throw new IOException("Missing " + strDecrypt2);
            }
            a(bArrA, a(zipFile, zipEntry2, 4096), bArr);
            LinkedHashSet<String> linkedHashSet3 = new LinkedHashSet<>();
            for (String str3 : linkedHashMapA.keySet()) {
                if (!str3.equals("manifest.json") && !str3.equals("signature.der")) {
                    linkedHashSet3.add(str3);
                }
            }
            if (!linkedHashSet3.equals(bVarA.e.keySet())) {
                throw new IOException("Manifest hashes do not exactly cover payload/resources");
            }
            for (String str4 : linkedHashSet3) {
                try (InputStream inputStream = zipFile.getInputStream(linkedHashMapA.get(str4))) {
                    d dVar = new d(inputStream);
                    MessageDigest messageDigest;
                    try {
                        messageDigest = MessageDigest.getInstance("SHA-256");
                    } catch (NoSuchAlgorithmException e) {
                        throw new AssertionError(e);
                    }
                    byte[] bArr2 = new byte[65536];
                    while (true) {
                        int i = dVar.read(bArr2);
                        if (i == -1) {
                            break;
                        }
                        messageDigest.update(bArr2, 0, i);
                    }
                    String strB = PkgBridge.b(messageDigest.digest());
                    if (!PkgBridge.a((String) bVarA.e.get(str4), strB)) {
                        throw new IOException("Hash mismatch for " + str4);
                    }
                }
            }
            ArrayList<File> arrayList = new ArrayList<>();
            for (Object obj2 : bVarA.d) {
                a aVar = (a) obj2;
                File file3 = new File(file2, aVar.a);
                String str5 = aVar.b;
                ZipEntry zipEntry3 = linkedHashMapA.get(str5);
                if (zipEntry3 == null) {
                    throw new IOException("Missing " + str5);
                }
                a(zipFile.getInputStream(zipEntry3), file3);
                if (file3.length() != aVar.d) {
                    throw new IOException("Target dex size mismatch for " + aVar.a);
                }
                try (FileInputStream fileInputStream = new FileInputStream(file3)) {
                    String str6 = aVar.c;
                    MessageDigest messageDigest2;
                    try {
                        messageDigest2 = MessageDigest.getInstance("SHA-256");
                    } catch (NoSuchAlgorithmException e2) {
                        throw new AssertionError(e2);
                    }
                    byte[] bArr4 = new byte[65536];
                    while (true) {
                        int i2 = fileInputStream.read(bArr4);
                        if (i2 == -1) {
                            break;
                        }
                        messageDigest2.update(bArr4, 0, i2);
                    }
                    if (!PkgBridge.a(str6, PkgBridge.b(messageDigest2.digest()))) {
                        throw new IOException("Target dex SHA-256 mismatch for " + aVar.a);
                    }
                }
                arrayList.add(file3);
            }
            PkgBridge.c(arrayList);
            File file4 = new File(file2, "resources");
            for (String str7 : linkedHashSet3) {
                if (str7.startsWith("resources/")) {
                    String strSubstring = str7.substring("resources/".length());
                    if (strSubstring.isEmpty()) {
                        throw new IOException("Empty resource path");
                    }
                    File fileA = a(file4, strSubstring);
                    a(zipFile.getInputStream(linkedHashMapA.get(str7)), fileA);
                    fileA.setReadOnly();
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                File file5 = arrayList.get(i3);
                i3++;
                file5.setReadOnly();
            }
            Files.write(new File(file2, "manifest.json").toPath(), bArrA, new OpenOption[0]);
            new File(file2, "manifest.json").setReadOnly();
            return new e(bVarA, arrayList);
        }
    }

    public static LinkedHashMap<String, ZipEntry> a(ZipFile zipFile) throws IOException {
        LinkedHashMap<String, ZipEntry> linkedHashMap = new LinkedHashMap<>();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String strReplace = zipEntryNextElement.getName().replace('\\', '/');
            if (!zipEntryNextElement.isDirectory()) {
                if (!strReplace.isEmpty() && !strReplace.startsWith("/") && !strReplace.contains("\u0000")) {
                    for (String str : strReplace.split("/", -1)) {
                        if (str.isEmpty() || str.equals(".") || str.equals("..")) {
                            throw new IOException((new StringBuilder()).append("Unsafe ZIP entry: ").append(strReplace).toString());
                        }
                    }
                    if (!strReplace.equals("manifest.json") && !strReplace.equals("signature.der") && !strReplace.matches("classes(?:[2-9][0-9]*)?\\.dex") && !strReplace.startsWith("resources/")) {
                        throw new IOException((new StringBuilder()).append("Unsupported package entry: ").append(strReplace).toString());
                    }
                    if (zipEntryNextElement.getSize() <= 134217728) {
                        if (linkedHashMap.put(strReplace, zipEntryNextElement) != null) {
                            throw new IOException((new StringBuilder()).append("Duplicate package entry: ").append(strReplace).toString());
                        }
                    } else {
                        throw new IOException((new StringBuilder()).append("Entry is too large: ").append(strReplace).toString());
                    }
                } else {
                    throw new IOException((new StringBuilder()).append("Unsafe ZIP entry: ").append(strReplace).toString());
                }
            }
        }
        return linkedHashMap;
    }

    public static File a(File file, String str) throws IOException {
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

    public static byte[] a(ZipFile zipFile, ZipEntry zipEntry, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        int i2 = 0;
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    inputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                i2 += i3;
                if (i2 <= i) {
                    byteArrayOutputStream.write(bArr, 0, i3);
                } else {
                    throw new IOException(zipEntry.getName() + " is too large");
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public static void a(InputStream inputStream, File file) throws IOException {
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IOException("Cannot create output directory");
        }
        try (InputStream inputStream2 = inputStream;
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file))) {
            byte[] bArr = new byte[65536];
            long j = 0;
            while (true) {
                int i = inputStream2.read(bArr);
                if (i == -1) {
                    return;
                }
                j += (long) i;
                if (j > 134217728) {
                    throw new IOException("Entry exceeds size limit");
                }
                bufferedOutputStream.write(bArr, 0, i);
            }
        }
    }

    public static void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, IOException {
        if (bArr3 != null && bArr3.length != 0) {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr3));
            if ((publicKeyGeneratePublic instanceof ECPublicKey) && ((ECPublicKey) publicKeyGeneratePublic).getParams().getCurve().getField().getFieldSize() == 256) {
                Signature signature = Signature.getInstance("SHA256withECDSA");
                signature.initVerify(publicKeyGeneratePublic);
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
