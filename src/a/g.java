package a;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f11a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12b;

    /* renamed from: c, reason: collision with root package name */
    public final File f13c;
    public final boolean d;
    public final String e;

    public g(String str, List list, File file, boolean z, String str2) {
        this.f11a = str;
        this.f12b = Collections.unmodifiableList(new ArrayList(list));
        this.f13c = file;
        this.d = z;
        this.e = str2;
    }
}
