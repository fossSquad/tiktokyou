package Z;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.MandatoryLoginHooks;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntConsumer;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class x {
    public static final int[] k = {-12165909, -1424314, -12726936, -5616918, -1142217, -1226807, -12342807, -7763575};
    public final u a;
    public final hi b;
    public LinearLayout c;
    public ViewGroup d;
    public String e;
    public TextView f;
    public LinearLayout g;
    public LinearLayout h;
    public LinearLayout i;
    public TextView j;
    public final ArrayList l = new ArrayList();

    public x(u uVar, hi hiVar) {
        this.a = uVar;
        this.b = hiVar;
    }

    public static void f() {
        ac.a().getClass();
        ac.e().f(false);
    }

    public final void a(View view) {
        boolean z = y5.a().m;
        boolean z2 = !z;
        if (!z && !y5.a().l) {
            ac.a().getClass();
            ac.e();
            b(2);
        }
        pj.b(z2);
        if (!z) {
            yi.a(this.a);
        }
        j();
    }

    public final void b(int i) {
        boolean z = i == 1;
        boolean z2 = i == 2;
        if (y5.a().k != z) {
            pj pjVar = pj.a;
            ac.a().getClass();
            bc e = ac.e();
            e.k = z;
            cm.a("PulPrulbyH4yGf0S8jkw6gtAYEfeU+ccYJxAd/4wiys=", "iuOCZSgsUp1Iud1i", "aes", e.a.edit(), z);
            pj.i();
        }
        if (y5.a().l != z2) {
            pj pjVar2 = pj.a;
            ac.a().getClass();
            bc e2 = ac.e();
            e2.l = z2;
            cm.a("Qvdci3bxF5yYBTpB3Cv2DP9YUvTJoQIygamcgchuDnU=", "ADQhy5Ai8mSh42Ph", "aes", e2.a.edit(), z2);
            pj.i();
        }
        if (!z2 && y5.a().m) {
            pj.b(false);
            j();
        }
        l();
    }

    public final FrameLayout c() {
        int a = this.b.a(44.0f);
        FrameLayout frameLayout = new FrameLayout(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a, a);
        layoutParams.leftMargin = this.b.a(2.0f);
        layoutParams.rightMargin = this.b.a(2.0f);
        frameLayout.setLayoutParams(layoutParams);
        View view = new View(this.a);
        view.setVisibility(4);
        frameLayout.addView(view, new FrameLayout.LayoutParams(a, a));
        ImageView imageView = new ImageView(this.a);
        imageView.setImageDrawable(this.b.b("ic_color_picker"));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.b.a(36.0f), this.b.a(36.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(imageView, layoutParams2);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x.this.c(view2);
            }
        });
        this.l.add(new com.windukk.mod.ui.a(frameLayout, 0, 3));
        return frameLayout;
    }

    public final LinearLayout d() {
        LinearLayout c = this.b.c();
        RadioGroup radioGroup = new RadioGroup(this.a);
        radioGroup.setOrientation(1);
        ac.a().getClass();
        String f = ac.f();
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"default", k7.a("font_default"), "ic_font"});
        arrayList.add(new String[]{"system", k7.a("font_system"), "ic_system_font"});
        int i = -1;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String[] strArr = (String[]) arrayList.get(i2);
            RadioButton a = this.b.a(i2, strArr[1], strArr[2]);
            a.setMinHeight(this.b.a(52.0f));
            a.setPadding(this.b.a(20.0f), 0, this.b.a(20.0f), 0);
            radioGroup.addView(a);
            if (strArr[0].equals(f)) {
                i = i2;
            }
        }
        c.addView(radioGroup);
        c.addView(e());
        if (f != null && f.startsWith("file:")) {
            radioGroup.clearCheck();
        } else if (i >= 0) {
            radioGroup.check(i);
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: Z.x$$ExternalSyntheticLambda9
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                x.this.a(arrayList, radioGroup2, i3);
            }
        });
        return c;
    }

    public final LinearLayout e() {
        this.f = new TextView(this.a);
        LinearLayout a = this.b.a("ic_font_file", k7.a("font_pick_file"), this.f, new Runnable() { // from class: Z.x$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                x.this.i();
            }
        });
        a.setMinimumHeight(this.b.a(52.0f));
        a.setPadding(this.b.a(20.0f), 0, this.b.a(20.0f), 0);
        k();
        return a;
    }

    public final void g() {
        ac.a().getClass();
        ac.e().f(true);
        ac.a().getClass();
        ac.e().a(0);
    }

    public final LinearLayout h() {
        LinearLayout c = this.b.c();
        c.setPadding(0, this.b.a(16.0f), 0, this.b.a(16.0f));
        c.setClipToPadding(false);
        c.setClipChildren(false);
        final GridLayout gridLayout = new GridLayout(this.a);
        gridLayout.setColumnCount(4);
        gridLayout.setClipToPadding(false);
        gridLayout.setClipChildren(false);
        this.d = gridLayout;
        this.e = j7.a();
        ArrayList a = j7.a((Context) this.a);
        int size = a.size();
        i7 i7Var = null;
        int i = 0;
        while (i < size) {
            Object obj = a.get(i);
            i++;
            i7 i7Var2 = (i7) obj;
            if ("md".equals(i7Var2.a)) {
                i7Var = i7Var2;
            } else {
                LinearLayout a2 = a(i7Var2, i7Var2.a.equals(this.e));
                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                layoutParams.width = 0;
                layoutParams.height = -2;
                layoutParams.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                layoutParams.setGravity(55);
                layoutParams.topMargin = gridLayout.getChildCount() >= gridLayout.getColumnCount() ? this.b.a(12.0f) : 0;
                gridLayout.addView(a2, layoutParams);
            }
        }
        if (i7Var != null) {
            LinearLayout a3 = a(i7Var, "md".equals(this.e));
            GridLayout.LayoutParams layoutParams2 = new GridLayout.LayoutParams();
            layoutParams2.width = 0;
            layoutParams2.height = -2;
            layoutParams2.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
            layoutParams2.setGravity(55);
            layoutParams2.topMargin = gridLayout.getChildCount() >= gridLayout.getColumnCount() ? this.b.a(12.0f) : 0;
            gridLayout.addView(a3, layoutParams2);
        }
        final LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        c.addView(gridLayout, layoutParams3);
        c.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: Z.x$$ExternalSyntheticLambda7
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                x.this.a(gridLayout, layoutParams3, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        return c;
    }

    public final /* synthetic */ void i() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"font/ttf", "font/otf", "font/sfnt", "application/x-font-ttf", "application/x-font-otf", "application/octet-stream"});
        this.a.startActivityForResult(intent, 1001);
    }

    public final void j() {
        String str;
        String str2;
        int a;
        if (this.j == null) {
            return;
        }
        boolean z = y5.a().m;
        TextView textView = this.j;
        textView.setText(k7.a((z ? "ui_hide_edit_mode_done" : "ui_hide_edit_mode")));
        this.j.setTextColor(z ? this.b.e() : -1);
        TextView textView2 = this.j;
        hi hiVar = this.b;
        if (z) {
            a = hiVar.b ? -13882322 : Color.parseColor("#F1F1F2");
        } else {
            hiVar.getClass();
            a = hi.a();
        }
        float a2 = this.b.a(26.0f);
        hiVar.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(a);
        gradientDrawable.setCornerRadius(a2);
        textView2.setBackground(gradientDrawable);
    }

    public final void k() {
        String str;
        if (this.f == null) {
            return;
        }
        ac.a().getClass();
        String f = ac.f();
        if (f != null && f.startsWith("file:")) {
            Typeface typeface = MandatoryLoginHooks.a;
            if ("default".equals(f) || "system".equals(f)) {
                str = null;
            } else {
                if (f.startsWith("file:")) {
                    f = f.substring("file:".length());
                } else if (f.startsWith("asset:")) {
                    f = f.substring("asset:".length());
                }
                str = f.replaceAll("(?i)\\.(ttf|otf)$", "");
            }
            this.f.setText(str != null ? str : "");
            this.f.setVisibility(0);
            return;
        }
        this.f.setText("");
        this.f.setVisibility(8);
    }

    public final void l() {
        char c;
        if (y5.a().l) {
            c = 2;
        } else {
            c = y5.a().k ? (char) 1 : (char) 0;
        }
        a(this.g, c == 0);
        a(this.h, c == 1);
        a(this.i, c == 2);
    }

    public final void m() {
        int i;
        if (ac.a().g()) {
            i = ac.e().r;
            if (i == 0) {
                Context a = Main.getApplicationContext();
                i = a == null ? -16524603 : zh.a(a);
            }
        } else {
            i = -119980;
        }
        cl.a(this.a, this.b, i, new IntConsumer() { // from class: Z.x$$ExternalSyntheticLambda0
            @Override // java.util.function.IntConsumer
            public final void accept(int i2) {
                x.this.c(i2);
            }
        });
    }

    public final LinearLayout n() {
        int i;
        LinearLayout c = this.b.c();
        c.setPadding(this.b.a(20.0f), this.b.a(16.0f), this.b.a(20.0f), this.b.a(16.0f));
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(0);
        this.g = a(0, "ui_hide_mode_default");
        this.h = a(1, "ui_hide_mode_simple");
        LinearLayout a = a(2, "ui_hide_mode_selected");
        this.i = a;
        LinearLayout[] linearLayoutArr = {this.g, this.h, a};
        for (int i2 = 0; i2 < 3; i2++) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i2 <= 0) {
                i = 0;
            } else {
                i = this.b.a(16.0f);
            }
            layoutParams.leftMargin = i;
            linearLayout.addView(linearLayoutArr[i2], layoutParams);
        }
        c.addView(linearLayout);
        l();
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = this.b.a(16.0f);
        c.addView(linearLayout2, layoutParams2);
        TextView textView = new TextView(this.a);
        this.j = textView;
        textView.setGravity(17);
        this.j.setTextSize(2, 16.0f);
        this.j.setTypeface(hi.f());
        this.j.setSingleLine(true);
        this.j.setEllipsize(TextUtils.TruncateAt.END);
        this.j.setPadding(this.b.a(16.0f), 0, this.b.a(16.0f), 0);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.this.a(view);
            }
        });
        linearLayout2.addView(this.j, new LinearLayout.LayoutParams(0, this.b.a(52.0f), 1.0f));
        j();
        ImageView imageView = new ImageView(this.a);
        imageView.setImageDrawable(new w(this.b.e(), this.b.a(1.0f)));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int parseColor = this.b.b ? -13882322 : Color.parseColor("#F1F1F2");
        float a2 = this.b.a(26.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(parseColor);
        gradientDrawable.setCornerRadius(a2);
        imageView.setBackground(gradientDrawable);
        imageView.setContentDescription(k7.a("ui_hide_section"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.this.b(view);
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(this.b.a(52.0f), this.b.a(52.0f));
        layoutParams3.leftMargin = this.b.a(12.0f);
        linearLayout2.addView(imageView, layoutParams3);
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r1 == r6.b) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004d, code lost:
    
        if (r1 == 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        boolean enabled = ac.a().g();
        int color = y5.a().r;
        ArrayList items = this.l;
        int size = items.size();
        for (int idx = 0; idx < size; idx++) {
            com.windukk.mod.ui.a item = (com.windukk.mod.ui.a) items.get(idx);
            boolean selected;
            switch (item.c) {
                case 1:
                    selected = !enabled;
                    break;
                case 2:
                    selected = enabled && color == 0;
                    break;
                case 3:
                    selected = false;
                    if (enabled && color != 0 && color != -119980) {
                        selected = true;
                        int[] presets = k;
                        for (int p = 0; p < 8; p++) {
                            if (presets[p] == color) {
                                selected = false;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    selected = enabled && color == item.b;
                    break;
            }
            if (item.c == 3) {
                View swatch = item.a.getChildAt(0);
                GradientDrawable ring = new GradientDrawable();
                ring.setColor(0);
                ring.setCornerRadius(this.b.a(13.0f));
                ring.setStroke(this.b.a(2.0f), color);
                swatch.setBackground(ring);
                swatch.setVisibility(selected ? 0 : 4);
            } else {
                FrameLayout frame = item.a;
                View check = frame.getChildAt(0);
                ((GradientDrawable) frame.getChildAt(1).getBackground()).setCornerRadius(selected ? this.b.a(10.0f) : this.b.a(36.0f) / 2.0f);
                check.setVisibility(selected ? 0 : 4);
            }
        }
    }

    public final void a(int i, View view) {
        int i2;
        if (y5.a().l) {
            i2 = 2;
        } else {
            i2 = y5.a().k ? 1 : 0;
        }
        if (i2 != i) {
            b(i);
        }
    }

    public final /* synthetic */ void c(View view) {
        m();
    }

    public final void c(int i) {
        ac.a().getClass();
        ac.e().f(true);
        ac.a().getClass();
        ac.e().a(i);
        zh.a = 0;
        zh.b = 0;
        o();
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void a(i7 i7Var, View view) {
        int i;
        if (i7Var.a.equals(this.e)) {
            return;
        }
        String str = i7Var.a;
        this.e = str;
        j7.a((Context) this.a, str);
        if (this.d != null) {
            for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                View childAt = this.d.getChildAt(i2);
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (viewGroup.getChildCount() >= 2) {
                        String str2 = this.e;
                        boolean z = str2 != null && str2.equals(viewGroup.getTag());
                        View childAt2 = viewGroup.getChildAt(0);
                        if (childAt2 instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) childAt2;
                            if (viewGroup2.getChildCount() > 0) {
                                viewGroup2.getChildAt(0).setVisibility(z ? 0 : 4);
                            }
                        }
                        View childAt3 = viewGroup.getChildAt(1);
                        if (childAt3 instanceof TextView) {
                            TextView textView = (TextView) childAt3;
                            if (z) {
                                this.b.getClass();
                                i = hi.a();
                            } else {
                                i = hi.f;
                            }
                            textView.setTextColor(i);
                        }
                    }
                }
            }
        }
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final /* synthetic */ void b(View view) {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) qj.class));
    }

    public final View b() {
        View view = new View(this.a);
        hi hiVar = this.b;
        int i = hiVar.b ? -12961220 : -3289651;
        float a = hiVar.a(1.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b.a(2.0f), this.b.a(12.0f));
        layoutParams.leftMargin = this.b.a(6.0f);
        layoutParams.rightMargin = this.b.a(6.0f);
        view.setLayoutParams(layoutParams);
        return view;
    }

    public final void a(LinearLayout linearLayout) {
        linearLayout.addView(n());
        linearLayout.addView(a(k7.a("app_icon")));
        linearLayout.addView(h());
        linearLayout.addView(a(k7.a("section_colors")));
        linearLayout.addView(a());
        linearLayout.addView(a(k7.a("section_font")));
        linearLayout.addView(d());
    }

    public final TextView a(String str) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(hi.f);
        textView.setTypeface(hi.f());
        textView.setPadding(this.b.a(20.0f), this.b.a(20.0f), this.b.a(20.0f), this.b.a(12.0f));
        return textView;
    }

    public final LinearLayout a(final int i, String str) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        sj sjVar = new sj(this.a, i, this.b.b);
        if (i == 2) {
            sjVar.setCenterIcon(this.b.b("ic_pencil"));
        }
        linearLayout.addView(sjVar, new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(this.a);
        textView.setText(k7.a(str));
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(hi.f());
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.b.a(8.0f);
        linearLayout.addView(textView, layoutParams);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.this.a(i, view);
            }
        });
        return linearLayout;
    }

    public final void a(LinearLayout linearLayout, boolean z) {
        int i;
        if (linearLayout == null) {
            return;
        }
        sj sjVar = (sj) linearLayout.getChildAt(0);
        this.b.getClass();
        int a = hi.a();
        sjVar.n = z;
        sjVar.m = a;
        sjVar.invalidate();
        TextView textView = (TextView) linearLayout.getChildAt(1);
        if (z) {
            this.b.getClass();
            i = hi.a();
        } else {
            i = hi.f;
        }
        textView.setTextColor(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4 A[Catch: all -> 0x0118, TRY_LEAVE, TryCatch #4 {all -> 0x0118, blocks: (B:29:0x00ad, B:31:0x00b4, B:43:0x00ce, B:60:0x0117, B:59:0x0114, B:54:0x010e, B:38:0x00c1, B:39:0x00c3, B:41:0x00c9), top: B:28:0x00ad, outer: #3, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int requestCode, int resultCode, Intent intent) {
        if (requestCode != 1001 || resultCode != -1 || intent == null) {
            return;
        }
        Uri uri = intent.getData();
        if (uri == null) {
            return;
        }
        String name;
        try {
            Cursor cursor = this.a.getContentResolver().query(uri, null, null, null, null);
            name = null;
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        int column = cursor.getColumnIndex("_display_name");
                        if (column >= 0) {
                            name = cursor.getString(column);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        cursor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                try {
                    cursor.close();
                } catch (Exception ignored) {
                }
            }
        } catch (Exception e) {
            name = null;
        }
        if (name == null) {
            name = "custom_font.ttf";
        }
        String lower = name.toLowerCase();
        if (!lower.endsWith(".ttf") && !lower.endsWith(".otf")) {
            return;
        }
        File dir = new File(this.a.getFilesDir(), "fonts");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File target = new File(dir, name);
        try (InputStream input = this.a.getContentResolver().openInputStream(uri);
             FileOutputStream output = new FileOutputStream(target)) {
            if (input == null) {
                return;
            }
            byte[] buffer = new byte[8192];
            int read;
            while ((read = input.read(buffer)) > 0) {
                output.write(buffer, 0, read);
            }
        } catch (IOException e) {
            g7.a(6, "Failed to copy font: %s", e);
            return;
        }
        ac settings = ac.a();
        String value = dm.a("F7HGdq/ApP0FZNF9OPcZXENraJrOyvJAE6scpts9wbs=", "R0eHmQaQTTKfB2RN", "aes", new StringBuilder(), name);
        settings.getClass();
        ac.e().c(value);
        MandatoryLoginHooks.a = null;
        MandatoryLoginHooks.b = null;
        MandatoryLoginHooks.c.clear();
        k();
        Runnable onChanged = this.b.c;
        if (onChanged != null) {
            onChanged.run();
        }
    }

    public final /* synthetic */ void a(final GridLayout gridLayout, final LinearLayout.LayoutParams layoutParams, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final int i9 = i3 - i;
        if (i9 == i7 - i5) {
            return;
        }
        final int columnCount = gridLayout.getColumnCount();
        final int a = this.b.a(20.0f);
        float f = i9;
        float f2 = columnCount;
        final int round = Math.round(((((this.b.a(48.0f) / 2.0f) + a) - (f / (f2 * 2.0f))) * f2) / (f2 - 1.0f));
        final float f3 = (f - (round * 2.0f)) / f2;
        gridLayout.post(new Runnable() { // from class: Z.x$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                x.a(layoutParams, round, gridLayout, f3, columnCount, a, i9);
            }
        });
    }

    public static /* synthetic */ void a(LinearLayout.LayoutParams layoutParams, int i, GridLayout gridLayout, float f, int i2, int i3, int i4) {
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        for (int i5 = 0; i5 < gridLayout.getChildCount(); i5++) {
            View childAt = gridLayout.getChildAt(i5);
            if (childAt instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) childAt;
                if (viewGroup.getChildCount() >= 2) {
                    float f2 = (((i5 % i2) + 0.5f) * f) + i;
                    ((TextView) viewGroup.getChildAt(1)).setMaxWidth(Math.round(Math.min(f, Math.min(f2 - i3, (i4 - i3) - f2) * 2.0f)));
                }
            }
        }
        gridLayout.requestLayout();
    }

    public final LinearLayout a(final i7 i7Var, boolean z) {
        int i;
        int a = this.b.a(48.0f);
        int a5 = this.b.a(4.0f);
        int a2 = (a5 * 2) + a;
        int a3 = this.b.a(12.0f);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setTag(i7Var.a);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(a2, a2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(a5 + a3);
        int a4 = this.b.a(2.0f);
        this.b.getClass();
        gradientDrawable.setStroke(a4, hi.a());
        View view = new View(this.a);
        view.setBackground(gradientDrawable);
        view.setVisibility(z ? 0 : 4);
        frameLayout.addView(view, new FrameLayout.LayoutParams(a2, a2));
        ImageView imageView = new ImageView(this.a);
        Drawable a5 = j7.a(this.a, i7Var);
        if (a5 instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) a5;
            Drawable background = adaptiveIconDrawable.getBackground();
            Drawable foreground = adaptiveIconDrawable.getForeground();
            if (background == null) {
                background = new ColorDrawable(0);
            }
            if (foreground == null) {
                foreground = new ColorDrawable(0);
            }
            a5 = new LayerDrawable(new Drawable[]{background, foreground});
        }
        if (a5 != null) {
            imageView.setImageDrawable(a5);
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new v(a3));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a, a);
        layoutParams.gravity = 17;
        frameLayout.addView(imageView, layoutParams);
        linearLayout.addView(frameLayout);
        TextView textView = new TextView(this.a);
        textView.setText(i7Var.a());
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(hi.f());
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        if (z) {
            this.b.getClass();
            i = hi.a();
        } else {
            i = hi.f;
        }
        textView.setTextColor(i);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = this.b.a(8.0f);
        linearLayout.addView(textView, layoutParams2);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x.this.a(i7Var, view2);
            }
        });
        return linearLayout;
    }

    public final LinearLayout a() {
        LinearLayout c = this.b.c();
        c.setPadding(0, this.b.a(16.0f), 0, this.b.a(16.0f));
        c.setClipToPadding(false);
        c.setClipChildren(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.a);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.setPadding(this.b.a(14.0f), 0, this.b.a(14.0f), 0);
        LinearLayout linearLayout = new LinearLayout(this.a);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        this.c.setGravity(16);
        this.l.clear();
        boolean g = ac.a().g();
        int i = y5.a().r;
        zh.d = false;
        this.c.addView(a(-119980, "ic_tiktok", 1, !g, new Runnable() { // from class: Z.x$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                x.f();
            }
        }));
        this.c.addView(b());
        if (Build.VERSION.SDK_INT >= 31) {
            LinearLayout linearLayout2 = this.c;
            Context a = Main.getApplicationContext();
            linearLayout2.addView(a(a == null ? -16524603 : zh.a(a), "ic_android", 2, g && i == 0, new Runnable() { // from class: Z.x$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    x.this.g();
                }
            }));
            this.c.addView(b());
        }
        int[] iArr = k;
        for (int i2 = 0; i2 < 8; i2++) {
            final int i3 = iArr[i2];
            this.c.addView(a(i3, null, 0, g && i3 == i, new Runnable() { // from class: Z.x$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    x.this.a(i3);
                }
            }));
        }
        this.c.addView(c());
        o();
        zh.d = true;
        horizontalScrollView.addView(this.c);
        c.addView(horizontalScrollView);
        return c;
    }

    public final void a(int i) {
        ac.a().getClass();
        ac.e().f(true);
        ac.a().getClass();
        ac.e().a(i);
    }

    public final FrameLayout a(int i, String str, int i2, boolean z, final Runnable runnable) {
        int a = this.b.a(36.0f);
        int a2 = this.b.a(44.0f);
        FrameLayout frameLayout = new FrameLayout(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a2, a2);
        layoutParams.leftMargin = this.b.a(2.0f);
        layoutParams.rightMargin = this.b.a(2.0f);
        frameLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(this.b.a(13.0f));
        gradientDrawable.setStroke(this.b.a(2.0f), i);
        View view = new View(this.a);
        view.setBackground(gradientDrawable);
        view.setVisibility(z ? 0 : 4);
        frameLayout.addView(view, new FrameLayout.LayoutParams(a2, a2));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(z ? this.b.a(10.0f) : a / 2.0f);
        View view2 = new View(this.a);
        view2.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a, a);
        layoutParams2.gravity = 17;
        frameLayout.addView(view2, layoutParams2);
        if (str != null) {
            ImageView imageView = new ImageView(this.a);
            imageView.setImageDrawable(this.b.a(-1, str));
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.b.a(20.0f), this.b.a(20.0f));
            layoutParams3.gravity = 17;
            frameLayout.addView(imageView, layoutParams3);
        }
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: Z.x$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                x.this.a(runnable, view3);
            }
        });
        this.l.add(new com.windukk.mod.ui.a(frameLayout, i, i2));
        return frameLayout;
    }

    public final void a(Runnable runnable, View view) {
        runnable.run();
        zh.a = 0;
        zh.b = 0;
        zh.d = false;
        o();
        zh.d = true;
        Runnable runnable2 = this.b.c;
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public final void a(List list, RadioGroup radioGroup, int i) {
        if (i < 0 || i >= list.size()) {
            return;
        }
        ac a = ac.a();
        String str = ((String[]) list.get(i))[0];
        a.getClass();
        ac.e().c(str);
        MandatoryLoginHooks.a = null;
        MandatoryLoginHooks.b = null;
        MandatoryLoginHooks.c.clear();
        k();
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }
}
