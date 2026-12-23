package Z;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class mp extends FrameLayout {
    public final RecyclerView a;
    public final View b;
    public final Rect c;
    public boolean d;
    public boolean e;

    public mp(Context context, RecyclerView recyclerView, LinearLayout linearLayout) {
        super(context);
        this.c = new Rect();
        this.a = recyclerView;
        this.b = linearLayout;
        setTag("TTModCommentSelectionGuard");
        setFocusableInTouchMode(true);
        setOnKeyListener(new View.OnKeyListener() {
            @Override
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return mp.a(view, i, keyEvent);
            }
        });
    }

    public static  boolean a(View view, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            View view = this.b;
            boolean z2 = view != null && view.isShown() && view.getGlobalVisibleRect(this.c) && this.c.contains(Math.round(x), Math.round(y));
            this.d = z2;
            if (z2) {
                this.e = false;
                return super.dispatchTouchEvent(motionEvent);
            }
            RecyclerView recyclerView = this.a;
            if (recyclerView != null && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(this.c) && this.c.contains(Math.round(x), Math.round(y))) {
                z = true;
            }
            this.e = z;
            return !z;
        }
        if (this.d) {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.d = false;
            return dispatchTouchEvent;
        }
        if (!this.e) {
            return true;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.e = false;
        }
        return false;
    }
}
