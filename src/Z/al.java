package Z;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class al extends View {
    public static final float[] c0 = {17.0f, 17.0f, 17.0f, 17.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public final Bitmap A;
    public final Bitmap B;
    public final Bitmap C;
    public final Bitmap D;
    public final Bitmap E;
    public final Bitmap F;
    public final int G;
    public final boolean H;
    public final int I;
    public final int J;
    public final int K;
    public final ColorMatrixColorFilter L;
    public final ColorMatrixColorFilter M;
    public PorterDuffColorFilter N;
    public ColorMatrixColorFilter O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public float T;
    public ValueAnimator U;
    public float V;
    public float W;
    public final float a;
    public boolean a0;
    public final Paint b;
    public final yk b0;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public final Path f;
    public final Typeface g;
    public final Typeface h;
    public final Handler i;
    public final Bitmap j;
    public final Bitmap k;
    public final Bitmap l;
    public final Bitmap m;
    public final Bitmap n;
    public final Bitmap o;
    public final Bitmap p;
    public final Bitmap q;
    public final Bitmap r;
    public final Bitmap s;
    public final Bitmap t;
    public final Bitmap u;
    public final Bitmap v;
    public final Bitmap w;
    public final Bitmap x;
    public final Bitmap y;
    public final Bitmap z;

    public al(u uVar, int i, int i2, boolean z) {
        super(uVar);
        this.b = new Paint(3);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new RectF();
        new RectF();
        this.f = new Path();
        this.g = Typeface.create("sans-serif", 1);
        this.h = Typeface.create("sans-serif", 0);
        this.i = new Handler(Looper.getMainLooper());
        this.R = -1;
        this.S = 1;
        this.T = 1.0f;
        this.b0 = new yk(this);
        this.G = i2;
        this.H = z;
        this.I = z ? -16777216 : -1;
        int i3 = z ? -1 : -16777216;
        this.J = i3;
        this.K = z ? hi.e : -921102;
        this.L = z ? a(1.0f, i3) : null;
        this.M = z ? a(3.0f, -5658199) : null;
        this.a = uVar.getResources().getDisplayMetrics().density;
        this.P = i;
        this.N = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.O = z ? a(1.0f, i) : null;
        invalidate();
        this.j = hi.a((Context) uVar, "color_preview_phone");
        this.k = hi.a((Context) uVar, "color_preview_avatar");
        this.l = hi.a((Context) uVar, "ic_cp_badge");
        this.m = hi.a((Context) uVar, "ic_cp_arrow_left");
        this.n = hi.a((Context) uVar, "ic_cp_notifications");
        this.o = hi.a((Context) uVar, "ic_cp_share");
        this.p = hi.a((Context) uVar, "ic_cp_signal");
        this.q = hi.a((Context) uVar, "ic_cp_wifi");
        this.r = hi.a((Context) uVar, "ic_cp_battery");
        this.s = hi.a((Context) uVar, "ic_cp_person_plus");
        this.t = hi.a((Context) uVar, "cp_inbox_add");
        this.u = hi.a((Context) uVar, "cp_inbox_search");
        this.v = hi.a((Context) uVar, "cp_inbox_more");
        this.w = hi.a((Context) uVar, "cp_inbox_status");
        this.x = hi.a((Context) uVar, "cp_inbox_filter");
        this.y = hi.a((Context) uVar, "cp_inbox_star");
        this.z = hi.a((Context) uVar, "cp_inbox_fire");
        this.A = hi.a((Context) uVar, "cp_inbox_pin");
        this.B = hi.b(uVar, "developer.png");
        this.C = hi.a((Context) uVar, "cp_inbox_avatar1");
        this.D = hi.a((Context) uVar, "cp_inbox_avatar2");
        this.E = hi.a((Context) uVar, "cp_inbox_avatar3");
        this.F = hi.a((Context) uVar, "cp_inbox_avatar4");
        setClickable(true);
    }

    public final void a(int i) {
        if (i == this.Q) {
            return;
        }
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.Q;
        this.R = i2;
        this.S = i > i2 ? 1 : -1;
        this.Q = i;
        this.T = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.U = ofFloat;
        ofFloat.setDuration(320L);
        this.U.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                al.this.a(valueAnimator2);
            }
        });
        this.U.addListener(new zk(this));
        this.U.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i.removeCallbacks(this.b0);
        this.i.postDelayed(this.b0, 6000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        this.i.removeCallbacks(this.b0);
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 380.0f;
        canvas.save();
        canvas.scale(width, width);
        this.d.setColor(this.G);
        canvas.drawRoundRect(0.0f, 0.0f, 380.0f, 362.0f, 16.0f, 16.0f, this.d);
        canvas.save();
        this.f.reset();
        this.f.addRoundRect(39.94f, 39.93f, 337.207f, 362.0f, c0, Path.Direction.CW);
        canvas.clipPath(this.f);
        canvas.translate(39.94f, 39.93f);
        if (this.R >= 0 && this.T < 1.0f) {
            canvas.save();
            canvas.translate(this.T * (-297.267f) * this.S, 0.0f);
            a(canvas, this.R);
            canvas.restore();
            canvas.save();
            canvas.translate((1.0f - this.T) * 297.267f * this.S, 0.0f);
            a(canvas, this.Q);
            canvas.restore();
        } else {
            a(canvas, this.Q);
        }
        canvas.restore();
        this.b.setColorFilter(null);
        this.b.setAlpha(255);
        this.e.set(26.0f, 26.0f, 353.0f, 362.0f);
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.e, this.b);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == 0) {
            size = Math.round(this.a * 380.0f);
        }
        setMeasuredDimension(size, Math.round((size * 362.0f) / 380.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.V = motionEvent.getX();
                this.W = motionEvent.getY();
                this.a0 = false;
                return true;
            case 1:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                float x = motionEvent.getX() - this.V;
                if (Math.abs(x) > this.a * 32.0f && Math.abs(x) > Math.abs(motionEvent.getY() - this.W)) {
                    a(x < 0.0f ? 1 : 0);
                    this.i.removeCallbacks(this.b0);
                    this.i.postDelayed(this.b0, 6000L);
                }
                return true;
            case 2:
                float abs = Math.abs(motionEvent.getX() - this.V);
                float abs2 = Math.abs(motionEvent.getY() - this.W);
                if (!this.a0 && abs > abs2 && abs > this.a * 8.0f) {
                    this.a0 = true;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                return true;
            case 3:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public final  void a(ValueAnimator valueAnimator) {
        this.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public final void a(Canvas canvas, int i) {
        al alVar;
        Canvas canvas2;
        int i2;
        if (i == 1) {
            this.d.setColor(this.I);
            canvas.drawRect(0.0f, 0.0f, 297.267f, 322.07f, this.d);
            int i3 = this.J;
            String decrypt = "08:55";
            this.c.setTypeface(this.g);
            this.c.setTextSize(10.509f);
            this.c.setColor(i3);
            Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
            canvas.drawText(decrypt, 24.022f, 24.021f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.c);
            a(canvas, this.r, 252.97699f, 18.767f, 20.268f, 10.509f, i3);
            a(canvas, this.q, 237.21298f, 18.767f, 12.761f, 10.509f, i3);
            a(canvas, this.p, 220.69798f, 18.767f, 13.512f, 10.509f, i3);
            a(canvas, this.t, 11.06f, 57.603f, 19.457f, 19.457f, this.L);
            String a = k7.a("color_preview_inbox");
            float a2 = a(a, 12.011f, true);
            float f = ((297.267f - ((a2 + 4.504f) + 18.392f)) / 2.0f) + 0.37f;
            a(canvas, a, f, 59.073f, 12.011f, this.J, true);
            float f2 = f + a2 + 4.504f;
            if (!this.H) {
                canvas2 = canvas;
                a(canvas2, this.w, f2, 61.325f, 18.392f, 12.011f, 0);
                alVar = this;
            } else {
                alVar = this;
                alVar.d.setColor(alVar.K);
                canvas.drawRoundRect(f2, 62.325f, f2 + 17.0f, 72.325f, 4.0f, 4.0f, alVar.d);
                canvas2 = canvas;
                alVar.d.setColor(alVar.P);
                canvas2.drawCircle(5.0f + f2, 67.325f, 2.5f, alVar.d);
                alVar.d.setColor(-8026747);
                alVar.f.reset();
                alVar.f.moveTo(10.0f + f2, 66.325f);
                alVar.f.lineTo(14.0f + f2, 66.325f);
                alVar.f.lineTo(12.0f + f2, 68.825f);
                alVar.f.close();
                canvas2.drawPath(alVar.f, alVar.d);
            }
            al alVar2 = alVar;
            alVar2.a(canvas2, alVar.u, 234.13f, 58.243f, 18.705f, 18.705f, alVar.L);
            alVar2.a(canvas, alVar2.v, 266.8f, 57.893f, 19.117f, 19.117f, alVar2.L);
            String[] strArr = {k7.a("color_preview_primary"), k7.a("color_preview_requests"), k7.a("color_preview_unread")};
            float f3 = 12.011f;
            int i4 = 0;
            while (i4 < 3) {
                String str = strArr[i4];
                float a3 = alVar.a(str, 9.759f, true) + 16.514f;
                Paint paint = alVar.d;
                if (i4 == 0) {
                    i2 = cl.a(alVar.I, alVar.P, 0.16f);
                } else {
                    i2 = alVar.K;
                }
                paint.setColor(i2);
                canvas.drawRoundRect(f3, 91.582f, f3 + a3, 115.604004f, 6.005f, 6.005f, alVar.d);
                float f4 = f3;
                alVar.a(canvas, str, (a3 / 2.0f) + f4, 103.593f, 9.759f, i4 == 0 ? alVar.P : alVar.J);
                f3 = a3 + 6.005f + f4;
                i4++;
            }
            al alVar3 = alVar;
            alVar3.a(canvas, alVar3.x, 268.742f, 94.585f, 18.016f, 18.016f, alVar3.L);
            alVar3.a(canvas, 121.609f, alVar3.C, k7.a("color_preview_new_followers"), k7.a("color_preview_new_followers_sub"), true, true, "99+", null);
            alVar3.a(canvas, 175.658f, alVar3.D, k7.a("color_preview_activity"), k7.a("color_preview_activity_sub"), true, true, "4", null);
            alVar3.a(canvas, 229.707f, alVar3.E, "the8055u", k7.a("color_preview_sent_3h"), true, false, "4", "streak");
            alVar3.a(canvas, 283.756f, alVar3.F, "fork3kx", k7.a("color_preview_viewed_post"), false, false, "4", "badge");
            return;
        }
        this.d.setColor(this.I);
        canvas.drawRect(0.0f, 0.0f, 297.267f, 322.07f, this.d);
        this.d.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 130.617f, this.P, this.I, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 297.267f, 130.617f, this.d);
        this.d.setShader(null);
        int i5 = this.H ? this.J : 0;
        a(canvas, this.m, 9.008f, 94.221f, 18.016f, 18.016f, i5);
        a(canvas, this.n, 240.216f, 94.221f, 18.016f, 18.016f, i5);
        a(canvas, this.o, 270.243f, 94.221f, 18.016f, 18.016f, i5);
        canvas.save();
        this.f.reset();
        this.f.addCircle(250.72101f, 177.91101f, 34.531f, Path.Direction.CW);
        canvas.clipPath(this.f);
        a(canvas, this.k, 216.19f, 143.38f, 69.062f, 69.062f, 0);
        canvas.restore();
        String a4 = k7.a("color_preview_nickname");
        a(canvas, a4, 12.011f, 138.117f, 21.019f, this.J, true);
        a(canvas, this.l, 3.003f + a(a4, 21.019f, true) + 12.011f, 137.4f, 27.024f, 27.024f, this.N);
        al alVar4 = this;
        alVar4.a(canvas, k7.a("color_preview_handle"), 12.011f, 166.647f, 9.008f, -6710887, false);
        String[][] strArr2 = {new String[]{k7.a("color_preview_counter_following"), k7.a("color_preview_following")}, new String[]{k7.a("color_preview_counter_followers"), k7.a("color_preview_followers")}, new String[]{k7.a("color_preview_counter_likes"), k7.a("color_preview_likes")}};
        int i6 = 0;
        float f5 = 12.011f;
        while (i6 < 3) {
            String[] strArr3 = strArr2[i6];
            alVar4.a(canvas, strArr3[0], f5, 188.411f, 12.011f, alVar4.J, true);
            alVar4 = this;
            alVar4.a(canvas, strArr3[1], f5, 203.424f, 9.008f, -7697519, false);
            f5 += Math.max(alVar4.a(strArr3[0], 12.011f, true), alVar4.a(strArr3[1], 9.008f, false)) + 18.016f;
            i6++;
            strArr2 = strArr2;
        }
        alVar4.a(canvas, k7.a("color_preview_bio"), 12.011f, 238.714f, 9.759f, alVar4.H ? alVar4.J : -16645630, false);
        al alVar5 = alVar4;
        alVar5.d.setColor(alVar5.P);
        canvas.drawRoundRect(12.011f, 261.984f, 127.615f, 292.01102f, 15.0135f, 15.0135f, alVar5.d);
        alVar5.a(canvas, k7.a("color_preview_follow"), 69.812996f, 276.9975f, 10.509f, -1);
        alVar5.d.setColor(alVar5.K);
        canvas.drawRoundRect(133.62f, 261.984f, 249.224f, 292.01102f, 15.0135f, 15.0135f, alVar5.d);
        alVar5.a(canvas, k7.a("color_preview_message"), 191.422f, 276.9975f, 10.509f, alVar5.J);
        canvas.drawRoundRect(255.229f, 261.984f, 285.256f, 292.01102f, 15.0135f, 15.0135f, alVar5.d);
        alVar5.a(canvas, alVar5.s, 262.736f, 269.491f, 15.013f, 15.013f, i5);
        String decrypt2 = "08:55";
        alVar5.c.setTypeface(alVar5.g);
        alVar5.c.setTextSize(10.509f);
        alVar5.c.setColor(-1);
        Paint.FontMetrics fontMetrics2 = alVar5.c.getFontMetrics();
        canvas.drawText(decrypt2, 24.022f, 24.021f - ((fontMetrics2.ascent + fontMetrics2.descent) / 2.0f), alVar5.c);
        alVar5.a(canvas, alVar5.r, 252.97699f, 18.767f, 20.268f, 10.509f, -1);
        alVar5.a(canvas, alVar5.q, 237.21298f, 18.767f, 12.761f, 10.509f, -1);
        alVar5.a(canvas, alVar5.p, 220.69798f, 18.767f, 13.512f, 10.509f, -1);
    }

    public final void a(Canvas canvas, float f, Bitmap bitmap, String str, String str2, boolean z, boolean z2, String str3, String str4) {
        float f2;
        Object r10;
        String str5;
        float f3;
        float f4;
        String str6;
        float f5 = f + 6.005f;
        if (this.H) {
            canvas.save();
            this.f.reset();
            this.f.addCircle(33.03f, f5 + 21.019f, 21.019f, Path.Direction.CW);
            canvas.clipPath(this.f);
        }
        a(canvas, bitmap, 12.011f, f5, 42.038f, 42.038f, 0);
        if (this.H) {
            canvas.restore();
        }
        float f6 = f + 11.26f;
        a(canvas, str, 62.306f, f6, 10.885f, this.J, z);
        float a = a(str, 10.885f, z) + 62.306f + 3.753f;
        this.c.setTypeface(z ? this.g : this.h);
        this.c.setTextSize(10.885f);
        float f7 = f6 - this.c.getFontMetrics().top;
        this.c.getTextBounds(str, 0, str.length(), new Rect());
        float f8 = ((r1.top + r1.bottom) / 2.0f) + f7;
        if (str4 == null) {
            f2 = 6.005f;
            r10 = 0;
        } else {
            f2 = 6.005f;
            r10 = 0;
            a(canvas, this.B, a + 0.50649977f, (f8 + 0.8f) - 7.0f, 14.0f, 14.0f, this.N);
        }
        if (!"streak".equals(str4)) {
            str5 = "aes";
            f3 = 21.019f;
            f4 = 10.134f;
        } else {
            float f9 = a + 18.765999f;
            str5 = "aes";
            f3 = 21.019f;
            f4 = 10.134f;
            a(canvas, this.z, f9 + 2.1079998f, (f8 + 0.8f) - 6.0f, 9.25f, 12.0f, this.M);
            float f10 = f9 + 14.967f;
            String decrypt = "634";
            this.c.setTypeface(this.h);
            this.c.setTextSize(10.134f);
            this.c.setColor(-5658199);
            Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
            canvas.drawText(decrypt, f10, (f8 + 0.25f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.c);
            a(canvas, this.A, a("634", 10.134f, r10) + 3.753f + f10 + 0.98500013f, (f8 + 0.5f) - 3.875f, 7.75f, 7.75f, this.M);
        }
        int i = z ? this.J : -8026747;
        this.c.setTypeface(z2 ? this.g : this.h);
        this.c.setTextSize(f4);
        if (this.c.measureText(str2) <= 187.669f) {
            str6 = str2;
        } else {
            int length = str2.length();
            while (length > 0 && this.c.measureText(str2.substring(r10, length) + "…") > 187.669f) {
                length--;
            }
            str6 = str2.substring(r10, length) + "…";
        }
        a(canvas, str6, 62.306f, f6 + 18.016f, 10.134f, i, z2);
        float f11 = f + f3;
        float max = Math.max(12.011f, a(str3, 8.257f, true) + 6.006f);
        this.d.setColor(this.P);
        float f12 = max / 2.0f;
        canvas.drawRoundRect(275.497f - f12, f11, 275.497f + f12, 12.011f + f11, 6.005f, 6.005f, this.d);
        a(canvas, str3, 275.497f, f11 + f2, 8.257f, -1);
        if ("streak".equals(str4)) {
            a(canvas, this.y, 1.47f, f + 24.11f, 7.261f, 7.261f, this.O);
        }
    }

    public static ColorMatrixColorFilter a(float f, int i) {
        return new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(i), -f, 0.0f, 0.0f, 0.0f, f * 255.0f});
    }

    public final void a(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, int i) {
        a(canvas, bitmap, f, f2, f3, f4, i == 0 ? null : new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public final void a(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, ColorFilter colorFilter) {
        if (bitmap == null) {
            return;
        }
        this.b.setColorFilter(colorFilter);
        this.e.set(f, f2, f3 + f, f4 + f2);
        canvas.drawBitmap(bitmap, (Rect) null, this.e, this.b);
        this.b.setColorFilter(null);
    }

    public final void a(Canvas canvas, String str, float f, float f2, float f3, int i, boolean z) {
        this.c.setTypeface(z ? this.g : this.h);
        this.c.setTextSize(f3);
        this.c.setColor(i);
        canvas.drawText(str, f, f2 - this.c.getFontMetrics().top, this.c);
    }

    public final void a(Canvas canvas, String str, float f, float f2, float f3, int i) {
        this.c.setTypeface(this.g);
        this.c.setTextSize(f3);
        this.c.setColor(i);
        Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
        canvas.drawText(str, f - (this.c.measureText(str) / 2.0f), f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.c);
    }

    public final float a(String str, float f, boolean z) {
        this.c.setTypeface(z ? this.g : this.h);
        this.c.setTextSize(f);
        return this.c.measureText(str);
    }
}
