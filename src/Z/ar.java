package Z;

import java.util.Iterator;
import ni.shikatu.kotlin.collections.Grouping;
import ni.shikatu.kotlin.sequences.Sequence;

public final class ar implements Grouping {
    public final  Sequence a;

    public ar(Sequence sequence) {
        this.a = sequence;
    }

    public final Object keyOf(Object obj) {
        return ((vr) obj).b();
    }

    public final Iterator sourceIterator() {
        return this.a.iterator();
    }
}
