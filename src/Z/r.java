package Z;
import java.io.IOException;

public final class r extends IOException {
    public final int a;

    public r(int i, String str) {
        super(new StringBuilder().append("HTTP ").append(i).append(" for ").append(str).toString());
        this.a = i;
    }
}
