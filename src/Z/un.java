package Z;
import java.io.IOException;
import java.util.ArrayList;
import ni.shikatu.kotlin.ExceptionsKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;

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
            ExceptionsKt.addSuppressed(this, ((vn) obj).b);
        }
    }

    public static final CharSequence a(vn vnVar) {
        return vnVar.a + ": " + vnVar.b.getClass().getSimpleName() + ": " + vnVar.b.getMessage();
    }
}
