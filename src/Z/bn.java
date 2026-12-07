package Z;

import android.view.View;
import android.widget.BaseAdapter;
import ni.shikatu.kotlin.collections.CollectionsKt;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class bn extends BaseAdapter {
    public final  fn a;

    public bn(fn fnVar) {
        this.a = fnVar;
    }

    public static final void a(fn fnVar, View view) {
        fnVar.a(true);
    }

    @Override
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override
    public final int getCount() {
        fn fnVar = this.a;
        if (!fnVar.y.isEmpty() && (fnVar.E || fnVar.F != null)) {
            fn fnVar2 = this.a;
            int size = fnVar2.y.size();
            int i = fnVar2.l;
            return ((((size + i) - 1) / i) * this.a.l) + 1;
        }
        return this.a.y.size();
    }

    @Override
    public final Object getItem(int i) {
        return (tm) CollectionsKt.getOrNull(this.a.y, i);
    }

    @Override
    public final long getItemId(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            return (-i) - 1;
        }
        if (itemViewType != 2) {
            return i;
        }
        return Long.MAX_VALUE;
    }

    @Override
    public final int getItemViewType(int i) {
        if (i < this.a.y.size()) {
            return 0;
        }
        fn fnVar = this.a;
        int size = fnVar.y.size();
        int i2 = fnVar.l;
        return i == (((size + i2) - 1) / i2) * this.a.l ? 2 : 1;
    }

    @Override
    public final View getView(int position, View convertView, ViewGroup parent) {
        int type = getItemViewType(position);
        if (type == 1) {
            if (convertView != null) {
                return convertView;
            }
            sg header = new sg(this.a, this.a.a);
            header.setImportantForAccessibility(2);
            return header;
        }
        if (type == 2) {
            TextView footer = convertView instanceof TextView ? (TextView) convertView : null;
            if (footer == null) {
                footer = this.a.e();
            }
            final fn owner = this.a;
            footer.setLayoutParams(new AbsListView.LayoutParams((parent.getWidth() - parent.getPaddingLeft()) - parent.getPaddingRight(), -2));
            footer.setText(owner.f());
            boolean clickable = owner.F != null;
            footer.setOnClickListener(clickable ? new View.OnClickListener() {
                @Override
                public final void onClick(View clicked) {
                    bn.a(owner, clicked);
                }
            } : null);
            footer.setClickable(clickable);
            footer.setFocusable(clickable);
            return footer;
        }
        an row = convertView instanceof an ? (an) convertView : null;
        if (row == null) {
            row = new an(this.a);
        }
        row.f = position;
        tm item = (tm) row.i.y.get(position);
        if (row.g != item) {
            row.g = item;
            String date = fn.a(item);
            if (date == null) {
                fn owner = row.i;
                long seconds = item.d;
                Long timestamp = seconds > 0 ? Long.valueOf(seconds) : null;
                date = timestamp != null ? owner.h.format(new Date(timestamp.longValue() * 1000)) : null;
            }
            String caption = null;
            if (item.b != null) {
                String trimmed = StringsKt.trim((CharSequence) item.b).toString();
                if (trimmed.length() > 0) {
                    caption = trimmed;
                }
            }
            if (caption == null) {
                caption = fn.a("profile_cleanup_no_caption", new Object[0]);
            }
            row.d.setText(caption);
            String privateLabel = fn.a("profile_cleanup_private_short", new Object[0]);
            String[] metaParts = new String[2];
            metaParts[0] = item.e ? privateLabel : null;
            metaParts[1] = date;
            row.e.setText(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(metaParts), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            TextView meta = row.e;
            meta.setVisibility(meta.getText().length() == 0 ? 8 : 0);
            List texts = CollectionsKt.listOf(new CharSequence[]{row.d.getText(), row.e.getText()});
            ArrayList described = new ArrayList();
            for (Object text : texts) {
                if (((CharSequence) text).length() > 0) {
                    described.add(text);
                }
            }
            row.setContentDescription(CollectionsKt.joinToString$default(described, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            gn thumbnail = row.a;
            UrlModel cover = item.g;
            if (thumbnail.b != cover) {
                thumbnail.b = cover;
                try {
                    thumbnail.e();
                } catch (ReflectiveOperationException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            }
        }
        fn owner = row.i;
        boolean inverted = owner.C;
        row.a(owner.B.contains(item.a) ^ inverted);
        return row;
    }

    @Override
    public final int getViewTypeCount() {
        return 3;
    }

    @Override
    public final boolean hasStableIds() {
        return true;
    }

    @Override
    public final boolean isEnabled(int i) {
        if (i >= this.a.y.size()) {
            fn fnVar = this.a;
            int size = fnVar.y.size();
            int i2 = fnVar.l;
            int i3 = ((size + i2) - 1) / i2;
            fn fnVar2 = this.a;
            if (i != i3 * fnVar2.l || fnVar2.F == null) {
                return false;
            }
        }
        return true;
    }
}
