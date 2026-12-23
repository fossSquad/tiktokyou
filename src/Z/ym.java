package Z;
import ni.shikatu.kotlin.enums.EnumEntries;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class ym {
    public static final ym d;
    public static final ym e;
    public static final  ym[] f;
    public static final  EnumEntries g;
    public final String a;
    public final String b;
    public final String c;

    static {
        ym ymVar = new ym("POSTS", 0, "profile_tab_public_post", "profile_cleanup_posts", "profile_cleanup_delete");
        d = ymVar;
        ym ymVar2 = new ym("LIKES", 1, "profile_tab_like", "profile_cleanup_likes", "profile_cleanup_unlike");
        ym ymVar3 = new ym("REPOSTS", 2, "profile_tab_repost", "profile_cleanup_reposts", "profile_cleanup_unrepost");
        ym ymVar4 = new ym("FAVORITES", 3, "profile_tab_favorite", "profile_cleanup_favorites", "profile_cleanup_unfavorite");
        e = ymVar4;
        ym[] ymVarArr = {ymVar, ymVar2, ymVar3, ymVar4};
        f = ymVarArr;
        g = EnumEntriesKt.enumEntries(ymVarArr);
    }

    public ym(String str, int i, String str2, String str3, String str4) {
        this.a = str2;
        this.b = str3;
        this.c = str4;
    }

    public static ym valueOf(String str) {
        return (ym) Enum.valueOf(ym.class, str);
    }

    public static ym[] values() {
        return (ym[]) f.clone();
    }
}
