package Z;

import android.util.AtomicFile;
import com.windukk.mod.Main;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public abstract class so {
    public static volatile List a;
    public static volatile long b;

    public static void a(boolean z) {
        cm.a("3NY8qak08y3vcWeqCx+7ns5xJJWM0RZT9NnxM+y0PPw=", "yERGORmT5kt25V1S", "aes", Main.getApplicationContext().getSharedPreferences("audio_banners", 0).edit(), z);
    }

    public static synchronized List a() {
        synchronized (so.class) {
            if (a != null) {
                return a;
            }
            ArrayList arrayList = new ArrayList();
            AtomicFile atomicFile = new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_v1.bin"));
            if (atomicFile.getBaseFile().exists() || new File(ks.a("s5RiVys+UGYUxmOk2OwOajZ+SunD9EFbdggLc+HBrMU=", "89v0LRn4u6gmXp9h", "aes", new StringBuilder().append(atomicFile.getBaseFile()))).exists()) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(atomicFile.openRead());
                    try {
                        int readInt = dataInputStream.readInt();
                        int i = 1094992434;
                        if (readInt != 1094992433 && readInt != 1094992434) {
                            throw new IOException("Unknown banner format");
                        }
                        int readInt2 = dataInputStream.readInt();
                        if (readInt2 >= 0 && readInt2 <= 32) {
                            int i2 = 0;
                            while (i2 < readInt2) {
                                String readUTF = dataInputStream.readUTF();
                                String readUTF2 = dataInputStream.readUTF();
                                String readUTF3 = dataInputStream.readUTF();
                                long readLong = dataInputStream.readLong();
                                long readLong2 = dataInputStream.readLong();
                                long readLong3 = readInt == i ? dataInputStream.readLong() : 0L;
                                int readInt3 = dataInputStream.readInt();
                                if (readInt3 >= 0 && readInt3 <= 16000 && readInt3 % 6 == 0) {
                                    short[] sArr = new short[readInt3];
                                    for (int i3 = 0; i3 < readInt3; i3++) {
                                        sArr[i3] = dataInputStream.readShort();
                                    }
                                    to toVar = new to(sArr, readLong2);
                                    if (uo.a(toVar)) {
                                        arrayList.add(new ro(readUTF, readUTF2, readUTF3, readLong, readLong3, toVar));
                                        i2++;
                                        i = 1094992434;
                                    } else {
                                        throw new IOException("Invalid fingerprint");
                                    }
                                } else {
                                    throw new IOException("Banner bounds");
                                }
                            }
                            dataInputStream.close();
                        } else {
                            throw new IOException("Banner count");
                        }
                    } finally {
                    }
                } catch (Exception e) {
                    String decrypt = "Audio banner library read failed";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), e);
                    throw new IllegalStateException("Cannot read audio banner library", e);
                }
            }
            a = Collections.unmodifiableList(arrayList);
            return a;
        }
    }

    public static synchronized void a(String str, long j, to toVar) {
        synchronized (so.class) {
            if (uo.a(toVar)) {
                ArrayList arrayList = new ArrayList(a());
                if (arrayList.size() < 32) {
                    arrayList.add(new ro(UUID.randomUUID().toString(), "", str, j, 0L, toVar));
                    a(arrayList, true);
                } else {
                    throw new IllegalStateException("Banner library is full");
                }
            } else {
                throw new IllegalArgumentException("Unusable banner");
            }
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (so.class) {
            List<ro> a2 = a();
            ArrayList arrayList = new ArrayList(a2.size());
            String trim = str2 == null ? "" : str2.trim();
            boolean z = false;
            for (ro roVar : a2) {
                if (roVar.a.equals(str)) {
                    arrayList.add(new ro(roVar.a, trim, roVar.c, roVar.d, roVar.f, roVar.g));
                    z = true;
                } else {
                    arrayList.add(roVar);
                }
            }
            if (z) {
                a(arrayList, false);
            }
        }
    }

    public static synchronized void a(final String str) {
        synchronized (so.class) {
            ArrayList arrayList = new ArrayList(a());
            arrayList.removeIf(new Predicate() {
                @Override
                public final boolean test(Object obj) {
                    boolean equals;
                    equals = ((ro) obj).a.equals(str);
                    return equals;
                }
            });
            a(arrayList, true);
            try {
                new AtomicFile(new File(new File(Main.getApplicationContext().getFilesDir(), "audio_banner_thumbs"), str + ".jpg")).delete();
            } catch (Throwable th) {
            }
        }
    }

    public static void a(ArrayList arrayList, boolean z) {
        AtomicFile atomicFile = new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_v1.bin"));
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(startWrite);
            dataOutputStream.writeInt(1094992434);
            dataOutputStream.writeInt(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ro roVar = (ro) obj;
                dataOutputStream.writeUTF(roVar.a);
                dataOutputStream.writeUTF(roVar.b);
                dataOutputStream.writeUTF(roVar.c);
                dataOutputStream.writeLong(roVar.d);
                dataOutputStream.writeLong(roVar.g.b);
                dataOutputStream.writeLong(roVar.f);
                dataOutputStream.writeInt(roVar.g.a.length);
                for (short s : roVar.g.a) {
                    dataOutputStream.writeShort(s);
                }
            }
            dataOutputStream.flush();
            atomicFile.finishWrite(startWrite);
            a = Collections.unmodifiableList(new ArrayList(arrayList));
            if (z) {
                b++;
            }
        } catch (Exception e) {
            atomicFile.failWrite(startWrite);
            throw e;
        }
    }
}
