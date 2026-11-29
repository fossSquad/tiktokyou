package Z;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class a9 extends View.AccessibilityDelegate {
    public final  fn a;

    public a9(fn fnVar) {
        this.a = fnVar;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        fn fnVar = this.a;
        if (fnVar.M > fnVar.L) {
            if (fnVar.N) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE;
            } else {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND;
            }
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    @Override
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i == 262144) {
            fn fnVar = this.a;
            int i2 = fnVar.M;
            if (i2 == fnVar.L || fnVar.N) {
                return false;
            }
            fnVar.O = false;
            fnVar.N = true;
            fnVar.a(i2);
            return true;
        }
        if (i != 524288) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        fn fnVar2 = this.a;
        int i3 = fnVar2.M;
        int i4 = fnVar2.L;
        if (i3 == i4 || !fnVar2.N) {
            return false;
        }
        fnVar2.O = false;
        fnVar2.N = false;
        fnVar2.a(i4);
        return true;
    }
}
