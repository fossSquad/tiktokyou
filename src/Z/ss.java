package Z;
import ni.shikatu.kotlin.enums.EnumEntries;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class ss {
    public static final rs c;
    public static final ss d;
    public static final ss e;
    public static final ss f;
    public static final ss g;
    public static final ss h;
    public static final ss i;
    public static final ss j;
    public static final ss k;
    public static final ss l;
    public static final ss m;
    public static final  ss[] n;
    public static final  EnumEntries o;
    public static final ss p;
    public final String a;
    public final String b;

    static {
        ss ssVar = new ss("HOOKS", 0, "hooks", "remote_all_hooks");
        d = ssVar;
        ss ssVar2 = new ss("REGION", 1, "region_spoof", "region_spoof");
        e = ssVar2;
        ss ssVar3 = new ss("FEED", 2, "feed", "remote_feed");
        f = ssVar3;
        ss ssVar4 = new ss("CAPTIONS", 3, "caption_ad_skip", "remote_captions");
        g = ssVar4;
        ss ssVar5 = new ss("AUDIO", 4, "audio_banner_skip", "remote_audio");
        h = ssVar5;
        ss ssVar6 = new ss("ADS", 5, "hide_ads", "hide_ads");
        ss ssVar7 = new ss("SEARCH", 6, "search_cleanup", "remote_search");
        ss ssVar8 = new ss("DOWNLOADS", 7, "downloads", "remote_downloads");
        i = ssVar8;
        ss ssVar9 = new ss("PHOTOS", 8, "save_photo", "remote_photos");
        ss ssVar10 = new ss("STICKERS", 9, "comment_sticker_download", "remote_stickers");
        ss ssVar11 = new ss("HIDE_UI", 10, "ui_hide", "ui_hide_section");
        j = ssVar11;
        ss ssVar12 = new ss("STREAK", 11, "auto_streak", "settings_streak");
        k = ssVar12;
        ss ssVar13 = new ss("GHOST", 12, "ghost_mode", "ghost_mode");
        l = ssVar13;
        ss ssVar14 = new ss("DELETED", 13, "unsent_messages", "deleted_messages");
        m = ssVar14;
        ss ssVar15 = new ss("DM_FEED", 14, "dm_feed", "dm_feed_tab");
        p = ssVar15;
        ss[] ssVarArr = {ssVar, ssVar2, ssVar3, ssVar4, ssVar5, ssVar6, ssVar7, ssVar8, ssVar9, ssVar10, ssVar11, ssVar12, ssVar13, ssVar14, ssVar15, new ss("PROFILE", 15, "profile_cleanup", "remote_profile"), new ss("BLOCK", 16, "profile_block_bypass", "remote_profile_block"), new ss("BADGES", 17, "badges", "remote_badges"), new ss("CONFIG", 18, "config_hooks", "remote_config_hooks")};
        n = ssVarArr;
        o = EnumEntriesKt.enumEntries(ssVarArr);
        c = new rs();
    }

    public ss(String str, int i2, String str2, String str3) {
        this.a = str2;
        this.b = str3;
    }

    public static ss valueOf(String str) {
        return (ss) Enum.valueOf(ss.class, str);
    }

    public static ss[] values() {
        return (ss[]) n.clone();
    }
}
