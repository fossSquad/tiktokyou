package Z;

import ni.shikatu.kotlin.enums.EnumEntries;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ym {
    d("profile_tab_public_post", "profile_cleanup_posts", "profile_cleanup_delete"),
    e("profile_tab_like", "profile_cleanup_likes", "profile_cleanup_unlike");

    public static final ym[] f = values();
    public static final EnumEntries g = EnumEntriesKt.enumEntries(f);
    public final String a;
    public final String b;
    public final String c;

    ym(String first, String second, String third) {
        this.a = first;
        this.b = second;
        this.c = third;
    }
}
