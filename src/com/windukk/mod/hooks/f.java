package com.windukk.mod.hooks;

import Z.m;
import Z.n;

public final class f implements Runnable {
    public final  m a;

    public f(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void run() {
        m mVar = this.a;
        mVar.f = false;
        n.b(mVar, false);
    }
}
