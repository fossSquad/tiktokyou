package Z;

import android.content.SharedPreferences;
import android.util.AtomicFile;
import com.windukk.mod.Main;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

public abstract class ns {
    public static volatile List a;
    public static volatile long b;
    public static volatile long c;

    public static synchronized void a(boolean z) {
        synchronized (ns.class) {
            b().edit().putBoolean("remote_enabled", z).remove("remote_checked_at").apply();
            if (!z) {
                new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_remote.bin")).delete();
                a = Collections.EMPTY_LIST;
                b = 0L;
                c++;
            }
        }
    }

    public static SharedPreferences b() {
        return Main.getApplicationContext().getSharedPreferences("audio_banners", 0);
    }

    public static synchronized long c() {
        long j;
        synchronized (ns.class) {
            a();
            j = b;
        }
        return j;
    }

    public static String d() {
        return b().getString("volunteer_key", "");
    }

    public static void a(String str) {
        SharedPreferences.Editor remove = b().edit().remove("reported");
        if (str == null || str.isEmpty()) {
            remove.remove("volunteer_key");
        } else {
            remove.putString("volunteer_key", str);
        }
        remove.apply();
    }

    public static synchronized List a() {
        synchronized (ns.class) {
            if (a != null) {
                return a;
            }
            ArrayList arrayList = new ArrayList();
            AtomicFile atomicFile = new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_remote.bin"));
            long j = 0;
            if (atomicFile.getBaseFile().exists()) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(atomicFile.openRead());
                    try {
                        if (dataInputStream.readInt() == 1414808134 && dataInputStream.readInt() == 1) {
                            long readLong = dataInputStream.readLong();
                            int readInt = dataInputStream.readInt();
                            if (readInt >= 0 && readInt <= 30000) {
                                for (int i = 0; i < readInt; i++) {
                                    arrayList.add(a(dataInputStream, dataInputStream.readLong()));
                                }
                                dataInputStream.close();
                                j = readLong;
                            } else {
                                throw new IOException("Remote banner count");
                            }
                        } else {
                            throw new IOException("Remote banner format");
                        }
                    } catch (Throwable th) {
                        try {
                            dataInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    String decrypt = "Remote audio banners read failed";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), e);
                    arrayList.clear();
                    atomicFile.delete();
                }
            }
            b = j;
            a = Collections.unmodifiableList(arrayList);
            return a;
        }
    }

    public static synchronized int a(byte[] bArr) throws IOException {
        synchronized (ns.class) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            if (dataInputStream.readInt() == 1414807874 && dataInputStream.readInt() == 1) {
                int readInt = dataInputStream.readInt();
                long readLong = dataInputStream.readLong();
                int i = 0;
                boolean z = dataInputStream.readByte() == 1;
                int readInt2 = dataInputStream.readInt();
                if (readInt2 >= 0 && readInt2 <= 30000) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (!z) {
                        for (ms msVar : a()) {
                            linkedHashMap.put(Long.valueOf(msVar.a), msVar);
                        }
                    }
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        long readLong2 = dataInputStream.readLong();
                        byte readByte = dataInputStream.readByte();
                        if (readByte == 1) {
                            linkedHashMap.put(Long.valueOf(readLong2), a(dataInputStream, readLong2));
                        } else if (readByte == 2) {
                            linkedHashMap.remove(Long.valueOf(readLong2));
                        } else {
                            throw new IOException("Banner pack op");
                        }
                    }
                    if (dataInputStream.available() != 0) {
                        throw new IOException("Banner pack trailing data");
                    }
                    if (readInt != 1) {
                        new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_remote.bin")).delete();
                        a = Collections.EMPTY_LIST;
                        b = 0L;
                        c++;
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    AtomicFile atomicFile = new AtomicFile(new File(Main.getApplicationContext().getFilesDir(), "audio_banners_remote.bin"));
                    FileOutputStream startWrite = atomicFile.startWrite();
                    try {
                        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(startWrite));
                        dataOutputStream.writeInt(1414808134);
                        dataOutputStream.writeInt(1);
                        dataOutputStream.writeLong(readLong);
                        dataOutputStream.writeInt(arrayList.size());
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            ms msVar2 = (ms) obj;
                            dataOutputStream.writeLong(msVar2.a);
                            dataOutputStream.writeLong(msVar2.b.b);
                            dataOutputStream.writeInt(msVar2.b.a.length);
                            short[] sArr = msVar2.b.a;
                            int length = sArr.length;
                            for (int i4 = i; i4 < length; i4++) {
                                dataOutputStream.writeShort(sArr[i4]);
                            }
                            i = 0;
                        }
                        dataOutputStream.flush();
                        atomicFile.finishWrite(startWrite);
                        a = Collections.unmodifiableList(arrayList);
                        b = readLong;
                        c++;
                        return readInt2;
                    } catch (IOException e) {
                        atomicFile.failWrite(startWrite);
                        throw e;
                    }
                }
                throw new IOException("Banner pack count");
            }
            throw new IOException("Banner pack format");
        }
    }

    public static ms a(DataInputStream dataInputStream, long j) throws IOException {
        long readLong = dataInputStream.readLong();
        int readInt = dataInputStream.readInt();
        if (readInt > 0 && readInt <= 16000 && readInt % 6 == 0) {
            short[] sArr = new short[readInt];
            for (int i = 0; i < readInt; i++) {
                sArr[i] = dataInputStream.readShort();
            }
            return new ms(j, new to(sArr, readLong));
        }
        throw new IOException("Remote banner bounds");
    }
}
