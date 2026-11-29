package Z;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class go extends View.AccessibilityDelegate {
    public final  ik a;

    public go(ik ikVar) {
        this.a = ikVar;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        ik ikVar = this.a;
        if (ikVar.n > ikVar.m) {
            if (ikVar.o) {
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
            ik ikVar = this.a;
            int i2 = ikVar.n;
            if (i2 == ikVar.m || ikVar.o) {
                return false;
            }
            ikVar.p = false;
            ikVar.o = true;
            ikVar.a(i2);
            return true;
        }
        if (i != 524288) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ik ikVar2 = this.a;
        int i3 = ikVar2.n;
        int i4 = ikVar2.m;
        if (i3 == i4 || !ikVar2.o) {
            return false;
        }
        ikVar2.p = false;
        ikVar2.o = false;
        ikVar2.a(i4);
        return true;
    }
}
