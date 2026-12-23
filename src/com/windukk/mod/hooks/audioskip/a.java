package com.windukk.mod.hooks.audioskip;

import java.util.Arrays;

public final class a {
    public int[] a = new int[32];
    public int b;

    public final void a(int i, int i2) {
        int i3 = this.b;
        if (i3 >= 32768) {
            return;
        }
        int[] iArr = this.a;
        if (i3 == iArr.length) {
            this.a = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        iArr2[i4] = (i << 16) | i2;
    }
}
