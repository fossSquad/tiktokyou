package Z;

import com.ss.android.ugc.gamora.recorder.frontflash.config.StudioSelfieFillLightConfig;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class b3 {
    public static final HashMap a;
    public static final ConcurrentHashMap b;
    public static final String[] c;
    public static final ConcurrentHashMap d;
    public static final ConcurrentHashMap e;
    public static final ConcurrentHashMap f;
    public static final ConcurrentHashMap g;
    public static final HashMap h;

    static {
        a = new HashMap();
        b = new ConcurrentHashMap();
        d = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
        g = new ConcurrentHashMap();
        c = wb.a;
        HashMap hashMap = new HashMap();
        h = hashMap;
        String decrypt = "enable_normal_splash_ad";
        Boolean bool = Boolean.FALSE;
        hashMap.put(decrypt, bool);
        hashMap.put("enable_normal_splash_ad_ab", bool);
        hashMap.put("splash_ad_enable", bool);
        hashMap.put("enable_live_splash", bool);
        hashMap.put("aweme_splash_first_launch_enabled", bool);
        hashMap.put("enable_splash_show_count_for_empty", bool);
        hashMap.put("is_enable_splash_first_show_retrieval", bool);
        hashMap.put("splash_show", bool);
        hashMap.put("enable_splash_valid_time_check", bool);
        hashMap.put("enable_feed_ad", bool);
        hashMap.put("feed_ad_enable", bool);
        hashMap.put("aweme_ad_enable", bool);
        hashMap.put("enable_aweme_ad", bool);
        hashMap.put("enable_video_ad", bool);
        hashMap.put("enable_post_roll_ad", bool);
        hashMap.put("enable_mid_roll_ad", bool);
        hashMap.put("enable_pre_roll_ad", bool);
        hashMap.put("enable_ad_banner", bool);
        hashMap.put("ad_banner_enable", bool);
        hashMap.put("enable_in_feed_ad", bool);
        hashMap.put("enable_ecommerce_card", bool);
        hashMap.put("enable_commerce_anchor", bool);
        hashMap.put("enable_shopping_anchor", bool);
        hashMap.put("enable_product_anchor", bool);
        hashMap.put("enable_live_commerce", bool);
        hashMap.put("commerce_enable", bool);
        hashMap.put("background_play_enable", 1);
        hashMap.put("fyp_auto_scroll", 1);
        String decrypt2 = "ec_fyp_register_no_limit";
        Boolean bool2 = Boolean.TRUE;
        hashMap.put(decrypt2, bool2);
        hashMap.put("ec_live_check_region_when_provide_slot", bool);
        hashMap.put("dm_customize_message_bubble", 1);
        hashMap.put("add_comments_to_favorites", 3);
        hashMap.put("audio_comment_publish", 1);
        hashMap.put("comment_sort_opt_style", 2);
        hashMap.put("anchor_with_new_sort", 1);
        hashMap.put("tux_profile_icon_update", 1);
        hashMap.put("enable_inbox_activity_classification", 0);
        hashMap.put("inbox_request_filter_icon_exp", 0);
        hashMap.put("inbox_filter_unread_count_opt", 0);
        hashMap.put("inbox_bb_archive_enable", 1);
        hashMap.put("inbox_bb_archive_rollback", 1);
        hashMap.put("creator_inbox_follower_activity_merge", 0);
        hashMap.put("inbox_follower_activity_merge_version", 0);
        hashMap.put("new_bottom_tab_icon2", 2);
        hashMap.put("long_press_profile_aweme_gesture_exp", 3);
        hashMap.put("tux_dialog_style_upgrade", 1);
        hashMap.put("comment_hate_opt", 1);
        hashMap.put("tt_comment_hate_animation_opt", 2);
        hashMap.put("enable_favorite_long_click", 2);
        hashMap.put("creator_inbox_dm_tab", 1);
        hashMap.put("creator_inbox_dm_tab_name", 1);
        hashMap.put("creator_inbox_experiment", 1);
        hashMap.put("professional_creator_inbox", 1);
        hashMap.put("long_press_speed_up_lock", 120);
        hashMap.put("long_press_speed_up_enable", bool2);
        hashMap.put("small_tablet_landscape_support", 1);
        hashMap.put("tablets_tux_sheet_modal_style", bool2);
        hashMap.put("tablets_bottom_nav_icons_v2", 2);
        hashMap.put("tablet_fyp_auto_scroll", 0);
        hashMap.put("tablet_enable_landscape_profile", bool2);
        hashMap.put("repost_text_max_length", 99999);
        hashMap.put("long_press_quick_comment", 1);
        hashMap.put("feed_right_use_large_icon_exp", 0);
        hashMap.put("feed_title_timestamp_trial", "v3");
        hashMap.put("pugc_template_create_options", 1);
        hashMap.put("my_music_ui_style_version", 1);
        hashMap.put("repost_guide_button_opt_group", 1);
        hashMap.put("tt_repost_element_bg_opt", 2);
        hashMap.put("repost_support_reply", 1);
        hashMap.put("repost_support_digg", 1);
        hashMap.put("tt_comment_repost_interaction", 1);
        hashMap.put("photo_comment_new_anim", 0);
        hashMap.put("comment_enable_live_photo", 1);
        hashMap.put("comment_by_shooting", 1);
        hashMap.put("long_comment_show_all_enable", bool);
        hashMap.put("im_contacts_multi_select_limit", 999);
        hashMap.put("feed_long_press_panel_support_all_type", bool2);
        hashMap.put("long_press_panel_config", bool);
        hashMap.put("share_panel_config", bool);
        hashMap.put("comment_new_long_press_panel", 1);
        hashMap.put("comment_share_expose_revamp", 3);
        hashMap.put("comment_sticker_consumption_spec", 1);
        hashMap.put("feed_progress_extend_ohr_exp", 0);
        hashMap.put("feed_right_area_extend_ohr_exp", 0);
        hashMap.put("feed_right_area_extend_ohr_small_screen_exp", 0);
        hashMap.put("feed_right_area_extend_long_hand_exp", bool);
        hashMap.put("profile_bg_in_allow_list", 1);
        hashMap.put("profile_left_align", 1);
        hashMap.put("profile_left_align_ab_group", 11);
        hashMap.put("profile_left_align_avatar_opt", bool2);
        hashMap.put("profile_left_align_avatar_at_right_opt", bool2);
        hashMap.put("profile_left_align_avatar_and_info_merge", 1);
        hashMap.put("profile_left_align_right_avatar_nickname_opt_v2", bool2);
        hashMap.put("enable_profile_left_align_second_line_two_lines_show", bool2);
        hashMap.put("profile_left_align_relation_info_font_size_opt", bool2);
        hashMap.put("profile_left_align_right_avatar_large_font_opt", bool2);
        hashMap.put("profile_left_align_small_avatar", 0);
        hashMap.put("profile_left_align_bio_style_opt", bool2);
        hashMap.put("profile_left_align_cta_style_opt", bool2);
        hashMap.put("profile_left_align_advance_feature_style_opt", bool2);
        hashMap.put("profile_left_align_right_avatar_nickname_wordbreak_opt", bool2);
        hashMap.put("profile_left_align_pronouns", 1);
        hashMap.put("profile_left_align_recommend_card", 1);
        hashMap.put("profile_left_align_show_avatar_frame_opt", bool2);
        hashMap.put("profile_bg_enable_consumption_group", 3);
        hashMap.put("studio_selfie_fill_light_config", new StudioSelfieFillLightConfig(true, true, true, true, false, false));
        hashMap.put("feed_support_3x_speed", bool2);
        hashMap.put("enable_self_repost", 1);
        hashMap.put("switch_account_gesture", 1);
        hashMap.put("enable_pip_feed", 1);
        hashMap.put("profile_bind_lemon8_exp", 1);
        hashMap.put("offline_mode_enable", 1);
        hashMap.put("pro_inbox_enable_read_all_in_multiselect_mode", 1);
        hashMap.put("feed_alpha_overlapping_rendering_opt", 0);
        hashMap.put("tt_im_new_emoji", 2);
        hashMap.put("tt_cmt_new_emoji", 2);
        hashMap.put("tt_repost_new_emoji", 3);
        hashMap.put("studio_publish_limit_hashtag_switch", bool);
        hashMap.put("studio_publish_hashtag_max_limit", 999);
        hashMap.put("camera_teleprompter_mode", 1);
        hashMap.put("comment_multi_photo_group", 2);
        hashMap.put("tt_repost_comment_tag_opt", bool2);
        hashMap.put("enable_non_personalized_search", 1);
        hashMap.put("feed_component_corner_radius_style", 1);
        hashMap.put("search_card_add_time_to_cover", 1);
        hashMap.put("show_suggest_search_words", 1);
        hashMap.put("search_middle_page_font_style", 1);
        hashMap.put("studio_album_navigation_button_style", 3);
        hashMap.put("studio_ai_alive_shoot_entrance", bool2);
        hashMap.put("studio_main_camera_ai_alive", 1);
        hashMap.put("studio_location_text_change", bool2);
        hashMap.put("studio_change_shoot_btn_icon", bool2);
        hashMap.put("studio_editor_pro_add_anim_sub_menu_in_effect", bool2);
        hashMap.put("nearby_tab_rename_enable", bool2);
        hashMap.put("video_capture_green_screen_standalone", bool);
        hashMap.put("ct_ai_caption", 1);
        hashMap.put("show_filter_anchor", 1);
        hashMap.put("tiktok_live_inbox_2_following_guide_type", 1);
        hashMap.put("favorite_new_feature_reverse_202606", bool2);
        hashMap.put("danmaku_exp", 1);
        hashMap.put("comment_close_button_new_style", 1);
        hashMap.put("comment_close_button_move_up", 1);
        hashMap.put("comment_cell_spacing_align", 1);
        hashMap.put("multi_tab_comment_title_resize", 1);
        hashMap.put("feed_component_layout_optimize_desc_font", bool2);
        hashMap.put("feed_component_layout_optimize_component_font", bool2);
        hashMap.put("tt_im_plus_panel", 0);
    }

    public static void a() {
        int i;
        char c2;
        try {
            for (Map.Entry entry : h.entrySet()) {
                HashMap hashMap = a;
                if (!hashMap.containsKey(entry.getKey())) {
                    hashMap.put((String) entry.getKey(), entry.getValue());
                    Objects.toString(entry.getValue());
                }
            }
        } catch (Exception e2) {
            String str = "Failed to add auto overrides: " + e2;
            Object obj = g7.a;
            g7.a(6, String.valueOf(str), null);
        }
        HashMap hashMap2 = a;
        if (hashMap2.isEmpty() && b.isEmpty()) {
            return;
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            Objects.toString(entry2.getValue());
            if (entry2.getValue() != null) {
                entry2.getValue().getClass();
            } else {
            }
        }
        int i2 = 0;
        for (String str2 : c) {
            try {
                Class<?> cls = Class.forName(str2);
                i = 0;
                for (Method method : cls.getDeclaredMethods()) {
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
                            HookBridge.hookMethod(method, new a3(i3, method, str2.substring(str2.lastIndexOf(46) + 1)));
                            i++;
                        }
                    } catch (ClassNotFoundException e3) {
                        String a2 = d3.a("PIr5MuHGOufFemktZAOV3EttFiMVZBjriNzY+GaBHLY=", "XGOPeCjuTKofPMP6", "aes", io.a("SGF7Hcr2o11Dr5Qerbtq7QdZqIw2mpXaNCqjcVRcb6xrKU5uwZwvWAtY6ROwDnls", "qbNAH9tBqXNZRCrM", "aes", new StringBuilder(), str2));
                        Object obj2 = g7.a;
                        c2 = 6;
                        g7.a(6, String.valueOf(a2), null);
                        i2 += i;
                    } catch (Exception e4) {
                        e = e4;
                        String a3 = dm.a("pwCru3+n3EPhl/Y9L3fz8gBgj5mu7y5d9ovyhhLrhl8=", "kvOXEGo9wtVZvh0H", "aes", new StringBuilder(), str2);
                        Object obj3 = g7.a;
                        c2 = 6;
                        g7.a(6, String.valueOf(a3), e);
                        i2 += i;
                    }
                }
                String str3 = "Hooked " + i + " methods in " + str2;
                Object obj4 = g7.a;
                g7.a(4, String.valueOf(str3), null);
                c2 = 6;
            } catch (ClassNotFoundException e5) {
                i = 0;
            } catch (Exception e6) {
                e = e6;
                i = 0;
            }
            i2 += i;
        }
        String a4 = d3.a("mR8Zf8PmYpw9ARR58UvsohcB+RG30kreYhDyjh19L04=", "VkQxidocZORZZ18p", "aes", new StringBuilder().append("Initialized: ").append(i2).append(" methods hooked, ").append(a.size()));
        Object obj5 = g7.a;
        g7.a(4, String.valueOf(a4), null);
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
}
