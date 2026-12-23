package Z;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public abstract class b3 {
    public static volatile HashMap a;
    public static final ConcurrentHashMap b;
    public static final String[] c;
    public static final ConcurrentHashMap d;
    public static final ConcurrentHashMap e;
    public static final ConcurrentHashMap f;
    public static final ConcurrentHashMap g;
    public static volatile HashMap h;

    static {
        Object obj;
        a = new HashMap();
        b = new ConcurrentHashMap();
        d = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
        g = new ConcurrentHashMap();
        c = wb.a;
        h = new HashMap();
        HashMap hashMap = h;
        String decrypt = "enable_normal_splash_ad";
        Boolean bool = Boolean.FALSE;
        hashMap.put(decrypt, bool);
        h.put("enable_normal_splash_ad_ab", bool);
        h.put("splash_ad_enable", bool);
        h.put("enable_live_splash", bool);
        h.put("aweme_splash_first_launch_enabled", bool);
        h.put("enable_splash_show_count_for_empty", bool);
        h.put("is_enable_splash_first_show_retrieval", bool);
        h.put("splash_show", bool);
        h.put("enable_splash_valid_time_check", bool);
        h.put("enable_feed_ad", bool);
        h.put("feed_ad_enable", bool);
        h.put("aweme_ad_enable", bool);
        h.put("enable_aweme_ad", bool);
        h.put("enable_video_ad", bool);
        h.put("enable_post_roll_ad", bool);
        h.put("enable_mid_roll_ad", bool);
        h.put("enable_pre_roll_ad", bool);
        h.put("enable_ad_banner", bool);
        h.put("ad_banner_enable", bool);
        h.put("enable_in_feed_ad", bool);
        h.put("enable_ecommerce_card", bool);
        h.put("enable_commerce_anchor", bool);
        h.put("enable_shopping_anchor", bool);
        h.put("enable_product_anchor", bool);
        h.put("enable_live_commerce", bool);
        h.put("commerce_enable", bool);
        h.put("background_play_enable", 1);
        h.put("fyp_auto_scroll", 1);
        HashMap hashMap2 = h;
        String decrypt2 = "ec_fyp_register_no_limit";
        Boolean bool2 = Boolean.TRUE;
        hashMap2.put(decrypt2, bool2);
        h.put("ec_live_check_region_when_provide_slot", bool);
        h.put("dm_customize_message_bubble", 1);
        h.put("add_comments_to_favorites", 3);
        h.put("audio_comment_publish", 1);
        h.put("comment_sort_opt_style", 2);
        h.put("anchor_with_new_sort", 1);
        h.put("tux_profile_icon_update", 1);
        h.put("enable_inbox_activity_classification", 0);
        h.put("inbox_request_filter_icon_exp", 0);
        h.put("inbox_filter_unread_count_opt", 0);
        h.put("inbox_bb_archive_enable", 1);
        h.put("inbox_bb_archive_rollback", 1);
        h.put("creator_inbox_follower_activity_merge", 0);
        h.put("inbox_follower_activity_merge_version", 0);
        h.put("new_bottom_tab_icon2", 2);
        h.put("long_press_profile_aweme_gesture_exp", 3);
        h.put("tux_dialog_style_upgrade", 1);
        h.put("comment_hate_opt", 1);
        h.put("tt_comment_hate_animation_opt", 2);
        h.put("enable_favorite_long_click", 2);
        h.put("creator_inbox_dm_tab", 1);
        h.put("creator_inbox_dm_tab_name", 1);
        h.put("creator_inbox_experiment", 1);
        h.put("professional_creator_inbox", 1);
        h.put("long_press_speed_up_lock", 120);
        h.put("long_press_speed_up_enable", bool2);
        h.put("small_tablet_landscape_support", 1);
        h.put("tablets_tux_sheet_modal_style", bool2);
        h.put("tablets_bottom_nav_icons_v2", 2);
        h.put("tablet_fyp_auto_scroll", 0);
        h.put("tablet_enable_landscape_profile", bool2);
        h.put("repost_text_max_length", 99999);
        h.put("long_press_quick_comment", 1);
        h.put("feed_right_use_large_icon_exp", 0);
        h.put("feed_title_timestamp_trial", "v3");
        h.put("pugc_template_create_options", 1);
        h.put("my_music_ui_style_version", 1);
        h.put("repost_guide_button_opt_group", 1);
        h.put("tt_repost_element_bg_opt", 2);
        h.put("repost_support_reply", 1);
        h.put("repost_support_digg", 1);
        h.put("tt_comment_repost_interaction", 1);
        h.put("photo_comment_new_anim", 0);
        h.put("comment_enable_live_photo", 1);
        h.put("comment_by_shooting", 1);
        h.put("long_comment_show_all_enable", bool);
        h.put("im_contacts_multi_select_limit", 999);
        h.put("feed_long_press_panel_support_all_type", bool2);
        h.put("long_press_panel_config", bool);
        h.put("share_panel_config", bool);
        h.put("comment_new_long_press_panel", 1);
        h.put("comment_share_expose_revamp", 3);
        h.put("comment_sticker_consumption_spec", 1);
        h.put("feed_progress_extend_ohr_exp", 0);
        h.put("feed_right_area_extend_ohr_exp", 0);
        h.put("feed_right_area_extend_ohr_small_screen_exp", 0);
        h.put("feed_right_area_extend_long_hand_exp", bool);
        h.put("profile_bg_in_allow_list", 1);
        h.put("profile_left_align", 1);
        h.put("profile_left_align_ab_group", 11);
        h.put("profile_left_align_avatar_opt", bool2);
        h.put("profile_left_align_avatar_at_right_opt", bool2);
        h.put("profile_left_align_avatar_and_info_merge", 1);
        h.put("profile_left_align_right_avatar_nickname_opt_v2", bool2);
        h.put("enable_profile_left_align_second_line_two_lines_show", bool2);
        h.put("profile_left_align_relation_info_font_size_opt", bool2);
        h.put("profile_left_align_right_avatar_large_font_opt", bool2);
        h.put("profile_left_align_small_avatar", 0);
        h.put("profile_left_align_bio_style_opt", bool2);
        h.put("profile_left_align_cta_style_opt", bool2);
        h.put("profile_left_align_advance_feature_style_opt", bool2);
        h.put("profile_left_align_right_avatar_nickname_wordbreak_opt", bool2);
        h.put("profile_left_align_pronouns", 1);
        h.put("profile_left_align_recommend_card", 1);
        h.put("profile_left_align_show_avatar_frame_opt", bool2);
        h.put("profile_bg_enable_consumption_group", 3);
        try {
            Class<?> cls = Class.forName("com.ss.android.ugc.gamora.recorder.frontflash.config.StudioSelfieFillLightConfig");
            Class<?> cls2 = Boolean.TYPE;
            obj = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, Integer.TYPE).newInstance(bool2, bool2, bool2, bool2, bool, bool, 0);
        } catch (Throwable th) {
            String decrypt3 = "Failed to construct StudioSelfieFillLightConfig";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt3), th);
            obj = null;
        }
        if (obj != null) {
            h.put("studio_selfie_fill_light_config", obj);
        }
        HashMap hashMap3 = h;
        String decrypt4 = "feed_support_3x_speed";
        Boolean bool3 = Boolean.TRUE;
        hashMap3.put(decrypt4, bool3);
        h.put("enable_self_repost", 1);
        h.put("switch_account_gesture", 1);
        h.put("enable_pip_feed", 1);
        h.put("profile_bind_lemon8_exp", 1);
        h.put("offline_mode_enable", 1);
        h.put("pro_inbox_enable_read_all_in_multiselect_mode", 1);
        h.put("feed_alpha_overlapping_rendering_opt", 0);
        h.put("tt_im_new_emoji", 2);
        h.put("tt_cmt_new_emoji", 2);
        h.put("tt_repost_new_emoji", 3);
        HashMap hashMap4 = h;
        String decrypt5 = "studio_publish_limit_hashtag_switch";
        Boolean bool4 = Boolean.FALSE;
        hashMap4.put(decrypt5, bool4);
        h.put("studio_publish_hashtag_max_limit", 999);
        h.put("camera_teleprompter_mode", 1);
        h.put("comment_multi_photo_group", 2);
        h.put("tt_repost_comment_tag_opt", bool3);
        h.put("enable_non_personalized_search", 1);
        h.put("feed_component_corner_radius_style", 1);
        h.put("search_card_add_time_to_cover", 1);
        h.put("show_suggest_search_words", 1);
        h.put("search_middle_page_font_style", 1);
        h.put("studio_album_navigation_button_style", 3);
        h.put("studio_ai_alive_shoot_entrance", bool3);
        h.put("studio_main_camera_ai_alive", 1);
        h.put("studio_location_text_change", bool3);
        h.put("studio_change_shoot_btn_icon", bool3);
        h.put("studio_editor_pro_add_anim_sub_menu_in_effect", bool3);
        h.put("nearby_tab_rename_enable", bool3);
        h.put("video_capture_green_screen_standalone", bool4);
        h.put("ct_ai_caption", 1);
        h.put("show_filter_anchor", 1);
        h.put("tiktok_live_inbox_2_following_guide_type", 1);
        h.put("favorite_new_feature_reverse_202606", bool3);
        h.put("danmaku_exp", 1);
        h.put("comment_close_button_new_style", 1);
        h.put("comment_close_button_move_up", 1);
        h.put("comment_cell_spacing_align", 1);
        h.put("multi_tab_comment_title_resize", 1);
        h.put("feed_component_layout_optimize_desc_font", bool3);
        h.put("feed_component_layout_optimize_component_font", bool3);
        h.put("tt_im_plus_panel", 0);
    }

    public static Class a(String str, Object[] objArr, Object obj, Class cls) {
        if (objArr != null) {
            for (Object obj2 : objArr) {
                if (obj2 instanceof Class) {
                    return (Class) obj2;
                }
            }
        }
        if (obj != null) {
            return obj.getClass();
        }
        Object a2 = a(objArr, cls);
        if (a2 != null) {
            return a2.getClass();
        }
        return (cls == null || cls == Object.class) ? (Class) e.get(str) : cls;
    }

    public static HashMap b() {
        HashMap hashMap;
        HashMap hashMap2 = h;
        pp ppVar = qs.a;
        pp ppVar2 = qs.a;
        ppVar2.getClass();
        sp a2 = ppVar2.a();
        op opVar = ppVar2.c;
        if (opVar != null && opVar.a == a2 && opVar.b == hashMap2) {
            return opVar.c;
        }
        synchronized (ppVar2) {
            sp a3 = ppVar2.a();
            op opVar2 = ppVar2.c;
            if (opVar2 != null && opVar2.a == a3 && opVar2.b == hashMap2) {
                hashMap = opVar2.c;
            } else {
                op opVar3 = new op(a3, hashMap2);
                ppVar2.c = opVar3;
                hashMap = opVar3.c;
            }
        }
        return hashMap;
    }

    public static Object a(Object[] objArr, Class cls) {
        Class<?> cls2;
        if (objArr != null && cls != null) {
            for (int length = objArr.length - 1; length >= 0; length--) {
                Object obj = objArr[length];
                if (obj != null && (cls2 = obj.getClass()) != String.class && cls2 != Class.class && cls2 != Boolean.class && !Number.class.isAssignableFrom(cls2) && (cls == Object.class || cls.isInstance(obj))) {
                    return obj;
                }
            }
        }
        return null;
    }

    public static void a() {
        int i;
        synchronized (b3.class) {
        }
        HashMap hashMap = new HashMap(b());
        hashMap.putAll(a);
        int i2 = 0;
        for (String str : c) {
            try {
                i = 0;
                for (Method method : Class.forName(str).getDeclaredMethods()) {
                    try {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= parameterTypes.length) {
                                i3 = -1;
                                break;
                            } else if (parameterTypes[i3] == String.class) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (i3 >= 0) {
                            HookBridge.hookMethod(method, new a3(i3, method));
                            i++;
                        }
                    } catch (ClassNotFoundException e2) {
                        String a2 = ks.a("zhPkbZinrj4pqTAJEqaQGOctHwwRGLx70xIwWtwSliI=", "3Wc0S8yCQ18YXNVy", "aes", qp.a("b4hOjINd/lVIX3GDwU4+OX0NlrtrkU1Xbt7IwjuYnCXomUeD6iuK//n/WU3rqloy", "Menw7RJcCbUksoJo", "aes", new StringBuilder(), str));
                        Object obj = g7.a;
                        g7.a(6, String.valueOf(a2), null);
                        i2 += i;
                    } catch (Exception e3) {
                        e = e3;
                        String a3 = dm.a("D2AQnZu70eNXlUkcfvRkQDilzNaqq10NMiXXH1OgG9k=", "BJLy4ctncG73Xefz", "aes", new StringBuilder(), str);
                        Object obj2 = g7.a;
                        g7.a(6, String.valueOf(a3), e);
                        i2 += i;
                    }
                }
                String str2 = "Hooked " + i + " methods in " + str;
                Object obj3 = g7.a;
                g7.a(4, String.valueOf(str2), null);
            } catch (ClassNotFoundException e4) {
                i = 0;
            } catch (Exception e5) {
                e = e5;
                i = 0;
            }
            i2 += i;
        }
        String a4 = ks.a("iL8mK2NVikmaEPRXFJg8vO4Xh2/QroOUWrmQQ9Vf4DI=", "lFd44QR5SWCsJxob", "aes", new StringBuilder().append("Initialized: ").append(i2).append(" methods hooked, ").append(hashMap.size()));
        Object obj4 = g7.a;
        g7.a(4, String.valueOf(a4), null);
    }
}
