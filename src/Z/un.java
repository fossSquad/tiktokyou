package Z;
import java.io.IOException;
import java.util.ArrayList;
import ni.shikatu.kotlin.ExceptionsKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class un extends IOException {
    public final ArrayList a;

    public un(ArrayList arrayList) {
        super(CollectionsKt.joinToString$default(arrayList, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
            public final Object invoke(Object obj) {
                return un.a((vn) obj);
            }
        }, 30, (Object) null));
        this.a = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ExceptionsKt.addSuppressed(this, ((vn) obj).b);
            } catch (ReflectiveOperationException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
        }
    }

    public static final CharSequence a(vn vnVar) {
        return vnVar.a + ": " + vnVar.b.getClass().getSimpleName() + ": " + vnVar.b.getMessage();
    }
}
