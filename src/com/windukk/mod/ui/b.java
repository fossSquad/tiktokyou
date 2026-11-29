package com.windukk.mod.ui;

import Z.wf;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class b extends ClickableSpan {
    public final  int a;
    public final  wf b;

    public b(wf wfVar, int i) {
        this.b = wfVar;
        this.a = i;
    }

    @Override
    public final void onClick(View view) {
        try {
            this.b.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://ttyou.app/legal.html")));
        } catch (Throwable th) {
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.a);
    }
}
