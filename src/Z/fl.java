package Z;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public abstract class fl {
    public static final ExecutorService a;

    static {
        a = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return fl.a(runnable);
            }
        });
    }

    public static  Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TikTokYou-CommentImage");
        thread.setDaemon(true);
        return thread;
    }

    public static int b(View view) {
        Drawable background = view.getBackground();
        if (background == null) {
            return 0;
        }
        int a2 = a(background, view.getDrawableState());
        if (a2 != 0) {
            return a2;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(createBitmap);
                canvas.translate(-(width / 2.0f), -(height / 2.0f));
                Rect copyBounds = background.copyBounds();
                boolean isEmpty = copyBounds.isEmpty();
                if (isEmpty) {
                    background.setBounds(0, 0, width, height);
                }
                background.draw(canvas);
                if (isEmpty) {
                    background.setBounds(copyBounds);
                }
                int pixel = createBitmap.getPixel(0, 0);
                int i = Color.alpha(pixel) >= 240 ? pixel | (-16777216) : 0;
                createBitmap.recycle();
                return i;
            } catch (Throwable th) {
                createBitmap.recycle();
            }
        }
        return 0;
    }

    public static void a(final Context context, List list, String str) {
        final String a2;
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList(list);
            final int size = arrayList.size();
            if (str == null || !str.matches("\\d+")) {
                str = String.valueOf(System.currentTimeMillis());
            }
            if (size > 1) {
                a2 = ks.a("tlTRPlN1izpZWtFkaOz4TUc/vmUL4aPtX96v+yeWWG8=", "aPXJJWknqu0P9efn", "aes", qp.a("+2JkXDAB0iNU3bxIaTxA0re7sSJVasxPxGdHIo8bZtEy7vltg3PdDOYah3AE8bIw", "GpdMgK0hwqS8zWGB", "aes", new StringBuilder(), str).append("_").append(size));
            } else {
                a2 = ks.a("/99SxAEpmsF/lTLQwEjHzLq4Vcyg1tvBp20Z2qtRRqY=", "pyQakiALhIw75i4V", "aes", qp.a("NSk5T23cYysIvd5KxLhQr7QrmCfN+PBzaFWwbTmMIhw=", "2AW6EXEGibmEgI7h", "aes", new StringBuilder(), str));
            }
            a.execute(new Runnable() {
                @Override
                public final void run() {
                    fl.a(arrayList, context, a2, size);
                }
            });
            return;
        }
        b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
    }

    public static void b(final Context context, final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public final void run() {
                Toast.makeText(context, str, 0).show();
            }
        });
    }

    public static void a(List list, Context context, String str, int i) {
        Bitmap bitmap;
        try {
            bitmap = a(list);
            try {
                a(context, bitmap, str);
                if (i == 1) {
                    b(context, k7.a("comment_image_saved", "Комментарий сохранён в галерею"));
                } else {
                    b(context, String.format(Locale.getDefault(), k7.a("comment_images_saved", "Сохранено комментариев: %d"), Integer.valueOf(i)));
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((com.windukk.mod.hooks.commentimage.c) it.next()).a();
                }
            } catch (Throwable th) {
                th = th;
                try {
                    String decrypt = "Comment image save failed";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                    b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
                } finally {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((com.windukk.mod.hooks.commentimage.c) it2.next()).a();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
    }

    public static com.windukk.mod.hooks.commentimage.a a(View view, Comment comment) {
        String cid;
        if (view != null && view.isAttachedToWindow()) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                for (int i = 0; i < recyclerView.getChildCount(); i++) {
                    RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                    if (childViewHolder != null) {
                        Comment a2 = a(childViewHolder);
                        if ((a2 instanceof Comment) && (a2 == comment || ((cid = comment.getCid()) != null && !cid.isEmpty() && cid.equals(a2.getCid())))) {
                            return new com.windukk.mod.hooks.commentimage.a(recyclerView, childViewHolder);
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    com.windukk.mod.hooks.commentimage.a a3 = a(viewGroup.getChildAt(i2), comment);
                    if (a3 != null) {
                        return a3;
                    }
                }
            }
        }
        return null;
    }

    public static Comment a(RecyclerView.ViewHolder viewHolder) {
        Field field;
        Object obj;
        Method method;
        if (viewHolder == null) {
            return null;
        }
        try {
            String decrypt = "item";
            for (Class<?> cls = viewHolder.getClass(); cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                try {
                    field = cls.getDeclaredField(decrypt);
                    field.setAccessible(true);
                    break;
                } catch (NoSuchFieldException e) {
                }
            }
            field = null;
        } catch (Throwable th) {
        }
        if (field == null || (obj = field.get(viewHolder)) == null) {
            return null;
        }
        v9 v9Var = y7.a;
        Class<?> cls2 = obj.getClass();
        Class[] clsArr = new Class[0];
        v9Var.getClass();
        try {
            method = v9Var.a(cls2, clsArr);
        } catch (NoSuchMethodException e2) {
            method = null;
        }
        if (method != null && method.getParameterCount() == 0) {
            Object invoke = method.invoke(obj, null);
            if (invoke instanceof Comment) {
                return (Comment) invoke;
            }
        }
        for (Class<?> cls3 = obj.getClass(); cls3 != null && cls3 != Object.class; cls3 = cls3.getSuperclass()) {
            for (Field field2 : cls3.getDeclaredFields()) {
                if (field2.getType() == Comment.class) {
                    field2.setAccessible(true);
                    Object obj2 = field2.get(obj);
                    if (obj2 instanceof Comment) {
                        return (Comment) obj2;
                    }
                }
            }
        }
        return null;
    }

    public static String a(Comment comment) {
        String cid = comment.getCid();
        if (cid != null && !cid.isEmpty()) {
            return dm.a("UizY0Q+DYO5A3gGOv2bNkSfsfGY4Z5FUChIlj8+Clbw=", "ixmZqHd0Hzx3thJx", "aes", new StringBuilder(), cid);
        }
        return "obj:" + System.identityHashCode(comment);
    }

    public static com.windukk.mod.hooks.commentimage.c a(int i, View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            a(view);
            ArrayList arrayList = new ArrayList(4);
            a(view, view, width, height, arrayList);
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(i);
                view.draw(canvas);
                return new com.windukk.mod.hooks.commentimage.c(createBitmap, i);
            } catch (Throwable th) {
                try {
                    createBitmap.recycle();
                    throw th;
                } finally {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.windukk.mod.hooks.commentimage.b bVar = (com.windukk.mod.hooks.commentimage.b) arrayList.get(size);
                        Drawable drawable = bVar.b;
                        if (drawable != null) {
                            bVar.a.setBackground(drawable);
                        }
                        Drawable drawable2 = bVar.c;
                        if (drawable2 != null) {
                            bVar.a.setForeground(drawable2);
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("Comment view is not laid out");
    }

    public static void a(View view) {
        if (view == null) {
            return;
        }
        if (view.isPressed()) {
            view.setPressed(false);
        }
        if (view.isHovered()) {
            view.setHovered(false);
        }
        view.jumpDrawablesToCurrentState();
        a(view.getBackground());
        a(view.getForeground());
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a(viewGroup.getChildAt(i));
            }
        }
    }

    public static void a(Drawable drawable) {
        if (drawable instanceof RippleDrawable) {
            drawable.setVisible(false, false);
            drawable.setVisible(true, false);
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
                    a(layerDrawable.getDrawable(i));
                }
                return;
            }
            if (drawable instanceof DrawableWrapper) {
                a(((DrawableWrapper) drawable).getDrawable());
            }
        }
    }

    public static void a(View view, View view2, int i, int i2, ArrayList arrayList) {
        if (view2 == view || ((view2 instanceof ViewGroup) && view2.getWidth() >= i * 0.9f && view2.getHeight() >= i2 * 0.45f)) {
            Drawable background = view2.getBackground();
            Drawable foreground = view2.getForeground();
            if (background != null || foreground != null) {
                arrayList.add(new com.windukk.mod.hooks.commentimage.b(view2, background, foreground));
                if (background != null) {
                    view2.setBackground(null);
                }
                if (foreground != null) {
                    view2.setForeground(null);
                }
            }
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    a(view, viewGroup.getChildAt(i3), i, i2, arrayList);
                }
            }
        }
    }

    public static Bitmap a(List list) {
        int i = 0;
        if (list.size() == 1) {
            return ((com.windukk.mod.hooks.commentimage.c) list.get(0)).a.copy(Bitmap.Config.ARGB_8888, false);
        }
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            com.windukk.mod.hooks.commentimage.c cVar = (com.windukk.mod.hooks.commentimage.c) it.next();
            if (!cVar.a.isRecycled()) {
                i2 = Math.max(i2, cVar.a.getWidth());
                i3 += cVar.a.getHeight();
            }
        }
        if (i2 > 0 && i3 > 0) {
            int i4 = ((com.windukk.mod.hooks.commentimage.c) list.get(0)).b;
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(i4);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.windukk.mod.hooks.commentimage.c cVar2 = (com.windukk.mod.hooks.commentimage.c) it2.next();
                if (!cVar2.a.isRecycled()) {
                    canvas.drawBitmap(cVar2.a, 0.0f, i, (Paint) null);
                    i += cVar2.a.getHeight();
                }
            }
            return createBitmap;
        }
        throw new IllegalStateException("No valid comment snapshots to stitch");
    }

    public static int a(RecyclerView recyclerView) {
        View view;
        int i;
        if (recyclerView instanceof RecyclerView) {
            view = recyclerView;
        } else {
            if (recyclerView != null) {
                RecyclerView parent = recyclerView.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
            view = null;
        }
        int i2 = 0;
        if (view != null) {
            View rootView = view.getRootView();
            while (view != null && view != rootView && view.getId() != 16908290) {
                i = b(view);
                if (i != 0 && i != -16777216) {
                    break;
                }
                Object parent2 = view.getParent();
                view = parent2 instanceof View ? (View) parent2 : null;
            }
        }
        i = 0;
        if (i != 0) {
            return i;
        }
        if (recyclerView instanceof ViewGroup) {
            i2 = a((ViewGroup) recyclerView, 0);
        }
        return i2 != 0 ? i2 : (recyclerView.getResources().getConfiguration().uiMode & 48) == 32 ? -14737633 : -1;
    }

    public static int a(ViewGroup viewGroup, int i) {
        int a2;
        if (i > 8) {
            return 0;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.isShown()) {
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    CharSequence text = textView.getText();
                    if (text != null && text.length() > 0) {
                        if (Color.alpha(textView.getCurrentTextColor()) >= 192) {
                            double blue = (Color.blue(r2) * 0.114d) + (Color.green(r2) * 0.587d) + (Color.red(r2) * 0.299d);
                            if (blue < 70.0d) {
                                return -1;
                            }
                            if (blue > 185.0d) {
                                return -14737633;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if ((childAt instanceof ViewGroup) && (a2 = a((ViewGroup) childAt, i + 1)) != 0) {
                    return a2;
                }
            }
        }
        return 0;
    }

    public static int a(ViewGroup viewGroup, View view, int i, int i2, int i3, int i4) {
        View view2;
        int i5;
        int i6;
        int i7;
        int i8;
        int b;
        Rect rect = new Rect();
        int childCount = viewGroup.getChildCount() - 1;
        while (childCount >= 0) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt == view) {
                view2 = view;
                i5 = i;
                i6 = i2;
                i7 = i3;
                i8 = i4;
            } else if (!childAt.isShown()) {
                view2 = view;
                i5 = i;
                i6 = i2;
                i7 = i3;
                i8 = i4;
            } else if (!childAt.getGlobalVisibleRect(rect)) {
                view2 = view;
                i5 = i;
                i6 = i2;
                i7 = i3;
                i8 = i4;
            } else if (rect.bottom < i) {
                view2 = view;
                i5 = i;
                i6 = i2;
                i7 = i3;
                i8 = i4;
            } else {
                if (rect.top >= i && rect.width() >= i2 && rect.height() >= i3 && rect.height() <= i4 && (b = b(childAt)) != 0 && b != -16777216) {
                    return b;
                }
                if (!(childAt instanceof ViewGroup)) {
                    view2 = view;
                    i5 = i;
                    i6 = i2;
                    i7 = i3;
                    i8 = i4;
                } else {
                    view2 = view;
                    i5 = i;
                    i6 = i2;
                    i7 = i3;
                    i8 = i4;
                    int a2 = a((ViewGroup) childAt, view2, i5, i6, i7, i8);
                    if (a2 != 0) {
                        return a2;
                    }
                }
            }
            childCount--;
            view = view2;
            i = i5;
            i2 = i6;
            i3 = i7;
            i4 = i8;
        }
        return 0;
    }

    public static int a(Drawable drawable, int[] iArr) {
        ColorStateList color;
        if (drawable == null) {
            return 0;
        }
        if (drawable instanceof ColorDrawable) {
            int color2 = ((ColorDrawable) drawable).getColor();
            if (Color.alpha(color2) == 255) {
                return color2;
            }
            return 0;
        }
        if ((drawable instanceof GradientDrawable) && (color = ((GradientDrawable) drawable).getColor()) != null) {
            int colorForState = iArr != null ? color.getColorForState(iArr, color.getDefaultColor()) : color.getDefaultColor();
            if (Color.alpha(colorForState) == 255) {
                return colorForState;
            }
            return 0;
        }
        if (drawable instanceof DrawableWrapper) {
            return a(((DrawableWrapper) drawable).getDrawable(), iArr);
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            for (int numberOfLayers = layerDrawable.getNumberOfLayers() - 1; numberOfLayers >= 0; numberOfLayers--) {
                int a2 = a(layerDrawable.getDrawable(numberOfLayers), iArr);
                if (a2 != 0) {
                    return a2;
                }
            }
            return 0;
        }
        if (drawable instanceof StateListDrawable) {
            return a(drawable.getCurrent(), iArr);
        }
        if (drawable instanceof ShapeDrawable) {
            int color3 = ((ShapeDrawable) drawable).getPaint().getColor();
            if (Color.alpha(color3) == 255) {
                return color3;
            }
        }
        return 0;
    }

    public static void a(Context context, Bitmap bitmap, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "image/png");
            contentValues.put("relative_path", w3.b());
            contentValues.put("is_pending", (Integer) 1);
            Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (insert != null) {
                try {
                    OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                    try {
                        if (openOutputStream != null) {
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, openOutputStream)) {
                                openOutputStream.close();
                                contentValues.clear();
                                contentValues.put("is_pending", (Integer) 0);
                                contentResolver.update(insert, contentValues, null, null);
                                return;
                            }
                            throw new IllegalStateException("PNG encoding failed");
                        }
                        throw new IllegalStateException("MediaStore output stream unavailable");
                    } finally {
                    }
                } catch (Throwable th) {
                    contentResolver.delete(insert, null, null);
                    throw th;
                }
            }
            throw new IllegalStateException("MediaStore insert returned null");
        }
        w3 w3Var = w3.a;
        String decrypt = "Photos";
        w3Var.getClass();
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), dm.a("s2ZgHCo7xf8joLjNqoG4lcQWDHWXRZ/0L8I/0zW9WYg=", "btTnjpsSCM72ixx6", "aes", new StringBuilder(), decrypt));
        file.mkdirs();
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("Cannot create " + file);
        }
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                fileOutputStream.close();
                MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, new String[]{"image/png"}, null);
                return;
            }
            throw new IllegalStateException("PNG encoding failed");
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
