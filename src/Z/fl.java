package Z;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.io.IOException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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

    public static void b(final Context context, final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public final void run() {
                Toast.makeText(context, str, 0).show();
            }
        });
    }

    public static void a(Context context, Bitmap bitmap, Comment comment) {
        try {
            a(context, bitmap, a(comment));
            b(context, k7.a("comment_image_saved", "Комментарий сохранён в галерею"));
        } catch (Throwable th) {
            try {
                String decrypt = "Comment image save failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
            } finally {
                bitmap.recycle();
            }
        }
    }

    public static void a(final Context context, List list, final Comment comment) {
        View view;
        try {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    view = null;
                    break;
                } else {
                    view = a((View) it.next(), comment);
                    if (view != null) {
                        break;
                    }
                }
            }
            if (view != null) {
                final Bitmap a2 = a(view);
                a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        fl.a(context, a2, comment);
                    }
                });
                return;
            }
            throw new IllegalStateException("Comment view not found");
        } catch (Throwable th) {
            String decrypt = "Comment image capture failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
        }
    }

    public static View a(View view, Comment comment) {
        if (view != null && view.isAttachedToWindow()) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                for (int i = 0; i < recyclerView.getChildCount(); i++) {
                    RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                    if (childViewHolder != null) {
                        Object obj = null;
                        try {
                            String decrypt = "item";
                            Field field = null;
                            for (Class<?> cls = childViewHolder.getClass(); cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                                try {
                                    Field declaredField = cls.getDeclaredField(decrypt);
                                    declaredField.setAccessible(true);
                                    field = declaredField;
                                    break;
                                } catch (NoSuchFieldException e) {
                                }
                            }
                            Object obj2;
                            if (field != null && (obj2 = field.get(childViewHolder)) != null) {
                                v9 v9Var = y7.a;
                                Class<?> cls2 = obj2.getClass();
                                Class[] clsArr = new Class[0];
                                v9Var.getClass();
                                Method method;
                                try {
                                    method = v9Var.a(cls2, clsArr);
                                } catch (NoSuchMethodException e2) {
                                    method = null;
                                }
                                Object invoke = null;
                                if (method != null && method.getParameterCount() == 0) {
                                    invoke = method.invoke(obj2, (Object[]) null);
                                }
                                if (invoke instanceof Comment) {
                                    obj = invoke;
                                } else {
                                    loop2:
                                    for (Class<?> cls3 = obj2.getClass(); cls3 != null && cls3 != Object.class; cls3 = cls3.getSuperclass()) {
                                        for (Field field2 : cls3.getDeclaredFields()) {
                                            if (field2.getType() == Comment.class) {
                                                field2.setAccessible(true);
                                                obj = field2.get(obj2);
                                                break loop2;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            obj = null;
                        }
                        if (obj instanceof Comment) {
                            if (obj == comment) {
                                return childViewHolder.itemView;
                            }
                            String cid = comment.getCid();
                            if (cid != null && !cid.isEmpty() && cid.equals(((Comment) obj).getCid())) {
                                return childViewHolder.itemView;
                            }
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View a2 = a(viewGroup.getChildAt(i2), comment);
                    if (a2 != null) {
                        return a2;
                    }
                }
            }
        }
        return null;
    }

    public static Bitmap a(View view) {
        int i;
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            if ((view.getResources().getConfiguration().uiMode & 48) == 32) {
                View view2 = view;
                while (true) {
                    if (view2 == null) {
                        i = -15592942;
                        break;
                    }
                    Drawable background = view2.getBackground();
                    if (background instanceof ColorDrawable) {
                        i = ((ColorDrawable) background).getColor();
                        if (Color.alpha(i) == 255) {
                            break;
                        }
                    }
                    Object parent = view2.getParent();
                    view2 = parent instanceof View ? (View) parent : null;
                }
            } else {
                i = -1;
            }
            canvas.drawColor(i);
            view.draw(canvas);
            return createBitmap;
        }
        throw new IllegalStateException("Comment view is not laid out");
    }

    public static String a(Comment comment) {
        String cid = comment.getCid();
        if (cid == null || !cid.matches("\\d+")) {
            cid = String.valueOf(System.currentTimeMillis());
        }
        return d3.a("pqeRYxyv/n1KERSLcRgUoDWOCALCH7NJgxVzBQE2q48=", "0rZNOeMTA7hd9Osu", "aes", io.a("EfNtwEIykT8bEEh7bfPlI/edmWNK8qg/BtQF58gc95U=", "tTha8KOTqgkQNbnK", "aes", new StringBuilder(), cid));
    }

    public static void a(Context context, Bitmap bitmap, String str) throws IOException {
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
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), dm.a("IkqrhxU9Cl/Mv29cPTbMVdbhbvbYfXvjjFVlllIkSxI=", "S1gnLtWjSYGKAfWv", "aes", new StringBuilder(), decrypt));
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
