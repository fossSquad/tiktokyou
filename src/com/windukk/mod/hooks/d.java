package com.windukk.mod.hooks;

import Z.ac;
import Z.m;
import Z.n;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public final class d implements View.OnLongClickListener {
    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        ViewGroup viewGroup;
        ArrayList arrayList = new ArrayList(n.b.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m mVar = (m) obj;
            if (ac.a() != null && ac.e().f) {
                if ((mVar == null || !mVar.i) ? false : n.a((Activity) mVar.d.get(), mVar)) {
                    z = true;
                    if (z && (viewGroup = (ViewGroup) mVar.a.get()) != null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        mVar.e = true;
                        mVar.k = uptimeMillis + 2600;
                        n.a(mVar, true);
                        viewGroup.postDelayed(new e(mVar, mVar.k), 2640L);
                    }
                }
            }
            z = false;
            if (z) {
                long uptimeMillis2 = SystemClock.uptimeMillis();
                mVar.e = true;
                mVar.k = uptimeMillis2 + 2600;
                n.a(mVar, true);
                viewGroup.postDelayed(new e(mVar, mVar.k), 2640L);
            }
        }
        return true;
    }
}
