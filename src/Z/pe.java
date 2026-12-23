package Z;

import android.graphics.PorterDuff;
import android.widget.ImageView;

public final class pe implements Runnable {
    public final  ImageView a;

    public pe(ImageView imageView) {
        this.a = imageView;
    }

    @Override
    public final void run() {
        if (re.c() && re.a(this.a)) {
            ImageView imageView = this.a;
            float currentTimeMillis = ((float) (System.currentTimeMillis() % 1800)) / 1800.0f;
            int[] iArr = re.a;
            float f = currentTimeMillis * 5;
            int min = Math.min(4, (int) f);
            float f2 = f - min;
            int i = iArr[min];
            int i2 = iArr[min + 1];
            int round = Math.round(((((i2 >>> 24) & 255) - r3) * f2) + ((i >>> 24) & 255));
            int round2 = Math.round(((((i2 >>> 16) & 255) - r5) * f2) + ((i >>> 16) & 255));
            int round3 = Math.round(((((i2 >>> 8) & 255) - r6) * f2) + ((i >>> 8) & 255));
            imageView.setColorFilter(Math.round((((i2 & 255) - r4) * f2) + (i & 255)) | (round << 24) | (round2 << 16) | (round3 << 8), PorterDuff.Mode.SRC_IN);
            this.a.invalidate();
            this.a.postDelayed(this, 40L);
            return;
        }
        this.a.clearColorFilter();
        re.c.remove(this.a);
    }
}
