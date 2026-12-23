package Z;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.GridView;
public final class di extends GridView {
    public di(Activity activity) {
        super(activity);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            stopNestedScroll();
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return dispatchTouchEvent;
        }
        stopNestedScroll();
        return dispatchTouchEvent;
    }
}
