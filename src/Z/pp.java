package Z;
public final class pp {
    public final ps a;
    public volatile sp b;
    public volatile op c;

    public pp(ps psVar) {
        this.a = psVar;
        this.b = new sp(null);
    }

    public final sp a() {
        sp spVar;
        sp spVar2 = this.b;
        if (spVar2.a == this.a.invoke()) {
            return spVar2;
        }
        synchronized (this) {
            String str = (String) this.a.invoke();
            if (this.b.a != str) {
                this.b = new sp(str);
            }
            spVar = this.b;
        }
        return spVar;
    }
}
