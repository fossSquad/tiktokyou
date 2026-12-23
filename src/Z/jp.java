package Z;

import java.util.Comparator;

public final class jp implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        hp hpVar = (hp) obj;
        hp hpVar2 = (hp) obj2;
        int compare = Integer.compare(hpVar.c, hpVar2.c);
        return compare != 0 ? compare : Integer.compare(hpVar.b, hpVar2.b);
    }
}
