package com.windukk.mod.ui;

import Z.qs;
import Z.wf;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class b extends ClickableSpan {
    public final  int a;
    public final  wf b;

    public b(wf wfVar, int i) {
        this.b = wfVar;
        this.a = i;
    }

    @Override
    public final void onClick(View view) {
        this.b.a(qs.a.a().a("legal", "https://ttyou.app/legal.html"));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.a);
    }
}
