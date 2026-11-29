package Z;

import android.app.DatePickerDialog;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.function.LongConsumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class w5 {
    public final t5 a;
    public final Runnable b;

    public w5(t5 t5Var, Runnable runnable) {
        this.a = t5Var;
        this.b = runnable;
    }

    public final void a(long j) {
        ac.a().getClass();
        ac.e().a(j);
        this.b.run();
    }

    public final void b() {
        a(k7.a("filter_likes_sheet_title"), k7.a("filter_likes_sheet_desc"), y5.a().B, new LongConsumer() {
            @Override
            public final void accept(long j) {
                w5.this.a(j);
            }
        });
    }

    public final void c() {
        a(k7.a("filter_views_sheet_title"), k7.a("filter_views_sheet_desc"), y5.a().C, new LongConsumer() {
            @Override
            public final void accept(long j) {
                w5.this.b(j);
            }
        });
    }

    public final void a() {
        String str;
        fc a = new fc(this.a).b((CharSequence) k7.a("filter_date_sheet_title")).a((CharSequence) k7.a("filter_date_sheet_desc"));
        final long[] jArr = {y5.a().D};
        ec ecVar = new ec(a);
        String a2 = k7.a("filter_input_from");
        if (ecVar.c == null) {
            TextView a3 = a.a(14.0f, false, a.i);
            ecVar.c = a3;
            ecVar.a.addView(a3, 0);
        }
        ecVar.c.setText(a2);
        final EditText editText = ecVar.b;
        editText.setFocusable(false);
        editText.setCursorVisible(false);
        editText.setInputType(0);
        long j = jArr[0];
        if (j > 0) {
            str = new SimpleDateFormat("dd.MM.yyyy", Locale.US).format(new Date(j * 1000));
        } else {
            str = "";
        }
        editText.setText(str);
        editText.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                w5.this.a(jArr, editText, view);
            }
        });
        ecVar.a.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                w5.this.b(jArr, editText, view);
            }
        });
        ecVar.a("ic_restart", new Runnable() {
            @Override
            public final void run() {
                w5.this.a(jArr, editText);
            }
        });
        a.a().addView(ecVar.b());
        a.b(k7.a("filter_save"), new Runnable() {
            @Override
            public final void run() {
                w5.this.a(jArr);
            }
        });
        a.d(k7.a("filter_cancel"), null);
        a.g();
    }

    public final void b(long j) {
        ac.a().getClass();
        ac.e().c(j);
        this.b.run();
    }

    public final  void b(long[] jArr, EditText editText, View view) {
        b(jArr, editText);
    }

    public final void b(final long[] jArr, final EditText editText) {
        Calendar calendar = Calendar.getInstance();
        long j = jArr[0];
        if (j > 0) {
            calendar.setTimeInMillis(j * 1000);
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(this.a, new DatePickerDialog.OnDateSetListener() {
            @Override
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                w5.a(jArr, editText, datePicker, i, i2, i3);
            }
        }, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    public final  void a(long[] jArr, EditText editText, View view) {
        b(jArr, editText);
    }

    public final void a(long[] jArr, EditText editText) {
        jArr[0] = 0;
        editText.setText("");
        ac.a().getClass();
        ac.e().b(0L);
        this.b.run();
    }

    public final void a(long[] jArr) {
        ac a = ac.a();
        long max = Math.max(0L, jArr[0]);
        a.getClass();
        ac.e().b(max);
        this.b.run();
    }

    public static void a(long[] jArr, TextView textView, DatePicker datePicker, int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3, 0, 0, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        jArr[0] = timeInMillis;
        textView.setText(new SimpleDateFormat("dd.MM.yyyy", Locale.US).format(new Date(timeInMillis * 1000)));
    }

    public final void a(String str, String str2, long j, final LongConsumer longConsumer) {
        final fc a = new fc(this.a).b((CharSequence) str).a((CharSequence) str2);
        a.w = true;
        final ec ecVar = new ec(a);
        String a2 = k7.a("filter_input_from");
        if (ecVar.c == null) {
            TextView a3 = a.a(14.0f, false, a.i);
            ecVar.c = a3;
            ecVar.a.addView(a3, 0);
        }
        ecVar.c.setText(a2);
        final EditText editText = ecVar.b;
        editText.setInputType(2);
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        if (j > 0) {
            editText.setText(String.valueOf(j));
        }
        editText.setSelection(editText.getText().length());
        a.a().addView(ecVar.b());
        final TextView a4 = a.a(k7.a("filter_save"), (Runnable) null);
        a.d(k7.a("filter_cancel"), null);
        final boolean[] zArr = {false};
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                w5.a(editText, zArr, ecVar, a4, longConsumer);
            }
        };
        editText.addTextChangedListener(new v5(runnable));
        runnable.run();
        a4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                w5.a(editText, longConsumer, a, view);
            }
        });
        a.B.add(new Runnable() {
            @Override
            public final void run() {
                ecVar.a();
            }
        });
        a.g();
    }

    public static void a(final EditText editText, final boolean[] zArr, ec ecVar, TextView textView, final LongConsumer longConsumer) {
        long j;
        String str;
        String str2;
        String trim = editText.getText().toString().trim();
        if (trim.isEmpty()) {
            j = 0;
        } else {
            j = -1;
            try {
                long parseLong = Long.parseLong(trim);
                if (parseLong <= 100000000000L) {
                    j = parseLong;
                }
            } catch (NumberFormatException e) {
            }
        }
        boolean z = j < 0;
        zArr[0] = z;
        String a = z ? k7.a("filter_error_too_big") : null;
        ecVar.b();
        boolean isEmpty = TextUtils.isEmpty(a);
        if (!isEmpty) {
            ecVar.e.setText(a);
        }
        ecVar.e.setVisibility(!isEmpty ? 0 : 4);
        ecVar.b.setTextColor(!isEmpty ? ecVar.g.e : ecVar.g.h);
        fc.a(textView, !zArr[0]);
        ecVar.a((zArr[0] ? "ic_close" : "ic_restart"), new Runnable() {
            @Override
            public final void run() {
                w5.a(editText, zArr, longConsumer);
            }
        });
    }

    public static  void a(EditText editText, boolean[] zArr, LongConsumer longConsumer) {
        editText.setText("");
        if (zArr[0]) {
            return;
        }
        longConsumer.accept(0L);
    }

    public static void a(EditText editText, LongConsumer longConsumer, fc fcVar, View view) {
        long j;
        String trim = editText.getText().toString().trim();
        if (trim.isEmpty()) {
            j = 0;
        } else {
            j = -1;
            try {
                long parseLong = Long.parseLong(trim);
                if (parseLong <= 100000000000L) {
                    j = parseLong;
                }
            } catch (NumberFormatException e) {
            }
        }
        if (j < 0) {
            return;
        }
        longConsumer.accept(j);
        fcVar.c((Runnable) null);
    }
}
