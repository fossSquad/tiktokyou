package Z;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.mod.Main;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.BooleanSupplier;
import ni.shikatu.kotlin.collections.CollectionsKt;

public abstract class wo {
    public static short[] a(Video video, BooleanSupplier booleanSupplier) throws Throwable {
        v4 v4Var = v4.a;
        ArrayList a = v4Var.a((Aweme) null, video);
        ArrayList a2 = v4Var.a(video);
        ArrayList arrayList = new ArrayList();
        int size = a2.size();
        int i = 0;
        while (i < size) {
            Object obj = a2.get(i);
            i++;
            if (((o3) obj).b()) {
                arrayList.add(obj);
            }
        }
        List sortedWith = CollectionsKt.sortedWith(CollectionsKt.plus(a, arrayList), new bs());
        v4 v4Var2 = v4.a;
        List plus = CollectionsKt.plus(v4Var2.b(video), v4Var2.c(video));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : plus) {
            ci ciVar = ((o3) obj2).f;
            if (ciVar == ci.a || ciVar == ci.c) {
                arrayList2.add(obj2);
            }
        }
        List sortedWith2 = CollectionsKt.sortedWith(arrayList2, new cs());
        ArrayList arrayList3 = new ArrayList();
        Iterator it = sortedWith.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList3, v4.d((o3) it.next()));
        }
        List distinct = CollectionsKt.distinct(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = sortedWith2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList4, v4.d((o3) it2.next()));
        }
        List distinct2 = CollectionsKt.distinct(arrayList4);
        List distinct3 = CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.take(distinct, 2), CollectionsKt.take(distinct2, 1)), CollectionsKt.drop(distinct, 2)), CollectionsKt.drop(distinct2, 1)));
        Throwable e = new IOException("No video audio URL");
        File createTempFile = File.createTempFile("banner_audio_", ".media", Main.getApplicationContext().getCacheDir());
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime() + 60000;
            for (int i2 = 0; i2 < Math.min(3, distinct3.size()); i2++) {
                if (Thread.currentThread().isInterrupted() || booleanSupplier.getAsBoolean()) {
                    throw new CancellationException();
                }
                if (SystemClock.elapsedRealtime() <= elapsedRealtime) {
                    try {
                        a((String) distinct3.get(i2), createTempFile, booleanSupplier, elapsedRealtime);
                        return a(createTempFile, booleanSupplier, elapsedRealtime);
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        e = e3;
                    }
                } else {
                    throw new IOException("Audio timeout");
                }
            }
            throw e;
        } finally {
            createTempFile.delete();
        }
    }

    public static void a(java.lang.String r10, java.io.File r11, java.util.function.BooleanSupplier r12, long r13) {

        throw new UnsupportedOperationException("Method not decompiled: Z.wo.a(java.lang.String, java.io.File, java.util.function.BooleanSupplier, long):void");
    }

    public static short[] a(java.io.File r42, java.util.function.BooleanSupplier r43, long r44) {

        throw new UnsupportedOperationException("Method not decompiled: Z.wo.a(java.io.File, java.util.function.BooleanSupplier, long):short[]");
    }
}
