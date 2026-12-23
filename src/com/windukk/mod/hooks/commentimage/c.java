package com.windukk.mod.hooks.commentimage;

import android.graphics.Bitmap;

public final class c {
    public final Bitmap a;
    public final int b;

    public c(Bitmap bitmap, int i) {
        this.a = bitmap;
        this.b = i;
    }

    public final void a() {
        if (this.a.isRecycled()) {
            return;
        }
        this.a.recycle();
    }
}
