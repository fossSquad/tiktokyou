package Z;

public final class pn {
    public final  jo a;

    public pn(jo joVar) {
        this.a = joVar;
    }

    public final void a(int i, int i2, int i3) {
        this.a.s();
        jo joVar = this.a;
        if (joVar.l.getVisibility() == 0) {
            joVar.l.setVisibility(8);
            joVar.l.setText("");
        }
        jo joVar2 = this.a;
        joVar2.C = i;
        joVar2.D = i2;
        joVar2.F = i3;
        if (i3 == 1) {
            joVar2.E = i;
        } else if (i3 == 2) {
            joVar2.E = i2;
        } else {
            joVar2.E = Math.max(i, Math.min(i2, joVar2.E));
        }
        this.a.v();
    }

    public final void a(int i) {
        this.a.s();
        jo joVar = this.a;
        joVar.F = i;
        if (i == 1) {
            joVar.E = joVar.C;
        } else if (i == 2) {
            joVar.E = joVar.D;
        }
        joVar.v();
    }
}
