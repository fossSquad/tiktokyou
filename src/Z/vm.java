package Z;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import android.os.SystemClock;
import java.util.ArrayList;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import java.io.IOException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class vm {
    public final ym a;
    public final sm b;
    public final HashSet c;
    public final HashSet d;
    public int e;
    public boolean f;
    public Long g;

    public vm(ym ymVar, sm smVar) {
        this.a = ymVar;
        this.b = smVar;
        this.c = new HashSet();
        this.d = new HashSet();
        this.g = 0L;
    }

    public final List a(List list, Set set, Function0 function0, Function1 function1) {
        vm vmVar = new vm(this.a, this.b);
        vmVar.c.addAll(this.c);
        vmVar.d.addAll(this.d);
        vmVar.e = this.e;
        vmVar.f = this.f;
        vmVar.g = this.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wm wmVar = (wm) it.next();
            linkedHashMap.put(wmVar.a, wmVar);
        }
        while (vmVar.g != null) {
            try {
                for (tm tmVar : (Iterable<tm>) vmVar.a(function0, false)) {
                    if (!set.contains(tmVar.a)) {
                        String str = tmVar.a;
                        linkedHashMap.putIfAbsent(str, new wm(str, tmVar.f));
                    }
                }
            } catch (IOException | InterruptedException | ReflectiveOperationException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            function1.invoke(Integer.valueOf(linkedHashMap.size()));
        }
        function0.invoke();
        Collection values = linkedHashMap.values();
        return CollectionsKt.toList(values);
    }

    public final List a(Function0 onProgress, boolean z) throws InterruptedException, ReflectiveOperationException, IOException {
        while (true) {
            Long cursor = this.g;
            if (cursor == null) {
                return CollectionsKt.emptyList();
            }
            long cursorValue = cursor.longValue();
            if (this.c.contains(cursor)) {
                throw new IllegalStateException("Profile pagination repeated a cursor");
            }
            xm repoInit = xm.a;
            while (true) {
                onProgress.invoke();
                long wait = xm.k - SystemClock.elapsedRealtime();
                if (wait <= 0) {
                    break;
                }
                Thread.sleep(Math.min(wait, 100L));
            }
            um page;
            try {
                switch (this.a.ordinal()) {
                    case 0:
                    case 1:
                        page = xm.a(xm.a, this.a, this.b, cursorValue, this.f, z);
                        break;
                    case 2:
                        page = xm.a(xm.a, this.b, cursorValue, z);
                        break;
                    case 3:
                        page = xm.a(xm.a, cursorValue, z);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } catch (Throwable th) {
                xm.k = SystemClock.elapsedRealtime() + 500;
                throw th;
            }
            xm.k = SystemClock.elapsedRealtime() + 500;
            onProgress.invoke();
            ArrayList items = page.a;
            HashSet seen = new HashSet();
            ArrayList unique = new ArrayList();
            int size = items.size();
            for (int i = 0; i < size; i++) {
                Object item = items.get(i);
                if (seen.add(((tm) item).a)) {
                    unique.add(item);
                }
            }
            ArrayList fresh = new ArrayList();
            int uniqueSize = unique.size();
            for (int i = 0; i < uniqueSize; i++) {
                Object item = unique.get(i);
                if (!this.d.contains(((tm) item).a)) {
                    fresh.add(item);
                }
            }
            int emptyPages = fresh.isEmpty() ? this.e + 1 : 0;
            Long next = page.b;
            if (next != null && emptyPages >= 6) {
                throw new IllegalStateException("Profile pagination stopped returning new items");
            }
            if (next != null && (next.longValue() == cursorValue || this.c.contains(page.b))) {
                throw new IllegalStateException("Profile pagination repeated a cursor");
            }
            this.g = page.b;
            if (page.b == null && this.a == ym.d && !this.f) {
                // Public posts are exhausted: restart once from the beginning with the alternate source.
                this.f = true;
                this.g = Long.valueOf(0L);
                this.c.clear();
                this.d.clear();
                this.e = 0;
            } else {
                this.c.add(cursor);
                int freshSize = fresh.size();
                for (int i = 0; i < freshSize; i++) {
                    this.d.add(((tm) fresh.get(i)).a);
                }
                this.e = emptyPages;
            }
            if (!fresh.isEmpty()) {
                return fresh;
            }
        }
    }
}
