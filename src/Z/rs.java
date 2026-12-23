package Z;
import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.enums.EnumEntries;
import ni.shikatu.kotlin.jvm.functions.Function1;

public final class rs {
    public static List a(Function1 function1) {
        ss ssVar = ss.d;
        if (!((Boolean) function1.invoke(ssVar.a)).booleanValue()) {
            return CollectionsKt.listOf(ssVar);
        }
        EnumEntries enumEntries = ss.o;
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumEntries) {
            ss ssVar2 = (ss) obj;
            if (ssVar2 != ss.d && !((Boolean) function1.invoke(ssVar2.a)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
