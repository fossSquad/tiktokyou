package Z;
import java.util.List;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.sequences.SequencesKt;

public abstract class dt {
    public static et a(Set set, boolean z, Function1 function1) {
        int i;
        List list = SequencesKt.toList(SequencesKt.take(SequencesKt.mapNotNull(CollectionsKt.asSequence(set), function1), z ? 2 : 1));
        int size = set.size() - list.size();
        if (z) {
            i = list.size() < 2 ? 240 : size > 0 ? 96 : 112;
        } else {
            i = 104;
        }
        return new et(list, (size <= 0 || list.isEmpty()) ? "" : " +" + size, i);
    }
}
