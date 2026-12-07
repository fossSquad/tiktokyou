package Z;
import java.util.concurrent.ConcurrentHashMap;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

import android.net.Uri;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class hm {
    public static final hm a;
    public static final ConcurrentHashMap b;
    public static final ConcurrentHashMap c;

    static {
        a = new hm();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    public static im a(String str) {
        String string;
        Integer numValueOf = null;
        Integer numValueOf2;
        Integer numValueOf3;
        Long longOrNull;
        Object obj;
        JsonPrimitive jsonPrimitive;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        Long longOrNull2;
        Object obj3;
        JsonPrimitive jsonPrimitive3;
        Long longOrNull3;
        Object obj4;
        JsonPrimitive jsonPrimitive4;
        Long longOrNull4;
        int iIndexOf$default;
        int iIndexOf;
        String str2 = "aes";
        String strA = t.a(dm.a("DaGpmJBuKcOigmiQW7KHOqRn+VVMsgwn3bKT1m1DeMG9ar4KJGGfrOiU/Kx2vjTx", "9gKHkGRK39R0Cp3T", "aes", new StringBuilder(), Uri.encode(str)), "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.0.0 Safari/537.36", null, 4194304, MapsKt.mapOf(TuplesKt.to("Accept-Language", "en-US,en;q=0.9"))).a();
        if (strA == null) {
            return null;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default(strA, "__UNIVERSAL_DATA_FOR_REHYDRATION__", 0, false, 6, (Object) null);
        if (iIndexOf$default2 >= 0 && (iIndexOf$default = StringsKt.indexOf$default(strA, '>', iIndexOf$default2, false, 4, (Object) null)) >= 0 && (iIndexOf = StringsKt.indexOf(strA, "</script>", iIndexOf$default, true)) >= 0) {
            String strSubstring = strA.substring(iIndexOf$default + 1, iIndexOf);
            string = StringsKt.trim(strSubstring).toString();
            if (string.length() <= 0) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string == null) {
            return null;
        }
        JsonElement jsonObjectB = e7.b(string);
        JsonObject jsonObject = jsonObjectB instanceof JsonObject ? (JsonObject) jsonObjectB : null;
        if (jsonObject == null) {
            return null;
        }
        Object obj5 = jsonObject.get("__DEFAULT_SCOPE__");
        JsonObject jsonObject2 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        if (jsonObject2 == null) {
            return null;
        }
        Object obj6 = jsonObject2.get("webapp.user-detail");
        JsonObject jsonObject3 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
        if (jsonObject3 == null) {
            return null;
        }
        Object obj7 = jsonObject3.get("userInfo");
        JsonObject jsonObject4 = obj7 instanceof JsonObject ? (JsonObject) obj7 : null;
        if (jsonObject4 == null) {
            return null;
        }
        Object obj8 = jsonObject4.get("user");
        JsonObject jsonObject5 = obj8 instanceof JsonObject ? (JsonObject) obj8 : null;
        if (jsonObject5 == null) {
            return null;
        }
        Object obj9 = jsonObject4.get("stats");
        JsonObject jsonObject6 = obj9 instanceof JsonObject ? (JsonObject) obj9 : null;
        String strA2 = a(jsonObject5, "uniqueId");
        if (strA2 != null && !StringsKt.isBlank(strA2) && !StringsKt.equals(strA2, str, true)) {
            return null;
        }
        String strA3 = a(jsonObject5, "nickname");
        String strA4 = a(jsonObject5, "signature");
        String strA5 = a(jsonObject5, "id");
        String strA6 = a(jsonObject5, "secUid");
        String strA7 = a(jsonObject5, "shortId");
        String strA8 = a(jsonObject5, "region");
        String strA9 = a(jsonObject5, "avatarThumb");
        String strA10 = a(jsonObject5, "avatarMedium");
        String strA11 = a(jsonObject5, "avatarLarger");
        Object obj10 = jsonObject5.get("privateAccount");
        JsonPrimitive jsonPrimitive5 = obj10 instanceof JsonPrimitive ? (JsonPrimitive) obj10 : null;
        Boolean booleanOrNull = jsonPrimitive5 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive5) : null;
        Object obj11 = jsonObject5.get("secret");
        JsonPrimitive jsonPrimitive6 = obj11 instanceof JsonPrimitive ? (JsonPrimitive) obj11 : null;
        Boolean booleanOrNull2 = jsonPrimitive6 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive6) : null;
        if (jsonObject6 != null) {
            Object obj12 = jsonObject6.get("followerCount");
            JsonPrimitive jsonPrimitive7 = obj12 instanceof JsonPrimitive ? (JsonPrimitive) obj12 : null;
            Long longOrNull5 = jsonPrimitive7 != null ? JsonElementKt.getLongOrNull(jsonPrimitive7) : null;
            if (longOrNull5 != null) {
                long jLongValue = longOrNull5.longValue();
                str2 = "aes";
                numValueOf = Integer.valueOf((int) RangesKt.coerceIn(jLongValue, -2147483648L, 2147483647L));
            }
            if (jsonObject6 != null) {
                obj4 = jsonObject6.get("followingCount");
                if (obj4 instanceof JsonPrimitive) {
                    jsonPrimitive4 = (JsonPrimitive) obj4;
                } else {
                    jsonPrimitive4 = null;
                }
                if (jsonPrimitive4 != null) {
                    longOrNull4 = JsonElementKt.getLongOrNull(jsonPrimitive4);
                } else {
                    longOrNull4 = null;
                }
                if (longOrNull4 != null) {
                    numValueOf2 = Integer.valueOf((int) RangesKt.coerceIn(longOrNull4.longValue(), -2147483648L, 2147483647L));
                } else {
                    numValueOf2 = null;
                }
            } else {
                numValueOf2 = null;
            }
            if (jsonObject6 != null) {
                obj3 = jsonObject6.get("videoCount");
                if (obj3 instanceof JsonPrimitive) {
                    jsonPrimitive3 = (JsonPrimitive) obj3;
                } else {
                    jsonPrimitive3 = null;
                }
                if (jsonPrimitive3 != null) {
                    longOrNull3 = JsonElementKt.getLongOrNull(jsonPrimitive3);
                } else {
                    longOrNull3 = null;
                }
                if (longOrNull3 != null) {
                    numValueOf3 = Integer.valueOf((int) RangesKt.coerceIn(longOrNull3.longValue(), -2147483648L, 2147483647L));
                } else {
                    numValueOf3 = null;
                }
            } else {
                numValueOf3 = null;
            }
            if (jsonObject6 != null) {
                obj2 = jsonObject6.get("heartCount");
                if (obj2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) obj2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    longOrNull2 = JsonElementKt.getLongOrNull(jsonPrimitive2);
                } else {
                    longOrNull2 = null;
                }
                if (longOrNull2 == null) {
                    longOrNull = longOrNull2;
                } else if (jsonObject6 != null) {
                    obj = jsonObject6.get("heart");
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
                    } else {
                        longOrNull = null;
                    }
                } else {
                    longOrNull = null;
                }
            } else if (jsonObject6 != null) {
                obj = jsonObject6.get("heart");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
                } else {
                    longOrNull = null;
                }
            } else {
                longOrNull = null;
            }
            return new im(strA2, strA3, strA4, strA5, strA6, strA7, strA8, strA9, strA10, strA11, booleanOrNull, booleanOrNull2, numValueOf, numValueOf2, numValueOf3, longOrNull);
        }
        numValueOf = null;
        if (jsonObject6 != null) {
            obj4 = jsonObject6.get("followingCount");
            if (obj4 instanceof JsonPrimitive) {
                jsonPrimitive4 = (JsonPrimitive) obj4;
            } else {
                jsonPrimitive4 = null;
            }
            if (jsonPrimitive4 != null) {
                longOrNull4 = JsonElementKt.getLongOrNull(jsonPrimitive4);
            } else {
                longOrNull4 = null;
            }
            if (longOrNull4 != null) {
                numValueOf2 = Integer.valueOf((int) RangesKt.coerceIn(longOrNull4.longValue(), -2147483648L, 2147483647L));
            } else {
                numValueOf2 = null;
            }
        } else {
            numValueOf2 = null;
        }
        if (jsonObject6 != null) {
            obj3 = jsonObject6.get("videoCount");
            if (obj3 instanceof JsonPrimitive) {
                jsonPrimitive3 = (JsonPrimitive) obj3;
            } else {
                jsonPrimitive3 = null;
            }
            if (jsonPrimitive3 != null) {
                longOrNull3 = JsonElementKt.getLongOrNull(jsonPrimitive3);
            } else {
                longOrNull3 = null;
            }
            if (longOrNull3 != null) {
                numValueOf3 = Integer.valueOf((int) RangesKt.coerceIn(longOrNull3.longValue(), -2147483648L, 2147483647L));
            } else {
                numValueOf3 = null;
            }
        } else {
            numValueOf3 = null;
        }
        if (jsonObject6 != null) {
            obj2 = jsonObject6.get("heartCount");
            if (obj2 instanceof JsonPrimitive) {
                jsonPrimitive2 = (JsonPrimitive) obj2;
            } else {
                jsonPrimitive2 = null;
            }
            if (jsonPrimitive2 != null) {
                longOrNull2 = JsonElementKt.getLongOrNull(jsonPrimitive2);
            } else {
                longOrNull2 = null;
            }
            if (longOrNull2 == null) {
                longOrNull = longOrNull2;
            } else if (jsonObject6 != null) {
                obj = jsonObject6.get("heart");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
                } else {
                    longOrNull = null;
                }
            } else {
                longOrNull = null;
            }
        } else if (jsonObject6 != null) {
            obj = jsonObject6.get("heart");
            if (obj instanceof JsonPrimitive) {
                jsonPrimitive = (JsonPrimitive) obj;
            } else {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
            } else {
                longOrNull = null;
            }
        } else {
            longOrNull = null;
        }
        return new im(strA2, strA3, strA4, strA5, strA6, strA7, strA8, strA9, strA10, strA11, booleanOrNull, booleanOrNull2, numValueOf, numValueOf2, numValueOf3, longOrNull);
    }

    public static String a(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.isString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
        }
        return null;
    }
}
