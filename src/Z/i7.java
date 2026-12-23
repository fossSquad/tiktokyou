package Z;

import android.content.ComponentName;
import com.android.tools.r8.RecordTag;
import java.util.Objects;

public final class i7 extends RecordTag {
    public final String a;
    public final ComponentName b;
    public final int c;

    private  boolean $record$equals(Object obj) {
        if (!(obj instanceof i7)) {
            return false;
        }
        i7 i7Var = (i7) obj;
        return this.c == i7Var.c && Objects.equals(this.a, i7Var.a) && Objects.equals(this.b, i7Var.b);
    }

    private  Object[] $record$getFieldsAsObjects() {
        return new Object[]{this.a, this.b, Integer.valueOf(this.c)};
    }

    public i7(String str, ComponentName componentName, int i) {
        this.a = str;
        this.b = componentName;
        this.c = i;
    }

    public final String a() {
        String a = k7.a("launcher_icon_" + this.a, null);
        if (a != null) {
            return a;
        }
        if ("default".equals(this.a)) {
            return k7.a("launcher_icon_default", "Default");
        }
        return j7.a(this.a);
    }

    public final boolean equals(Object obj) {
        return $record$equals(obj);
    }

    public final int hashCode() {
        return (((this.c * 31) + Objects.hashCode(this.a)) * 31) + Objects.hashCode(this.b);
    }

    public final String toString() {
        Object[] fields = $record$getFieldsAsObjects();
        String[] names = "a;b;c".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(i7.class.getSimpleName()).append("[");
        for (int i = 0; i < names.length; i++) {
            sb.append(names[i]).append("=").append(fields[i]);
            if (i != names.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
