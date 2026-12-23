package Z;

import com.windukk.mod.Main;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public abstract class l7 {

    public static String a(Locale locale, String str, String str2) {
        String lowerCase;
        char c;
        String a;
        te teVar;
        if (str != null) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            String language = locale.getLanguage();
            te[] teVarArr = ue.a;
            int i = 0;
            if (language == null) {
                lowerCase = "";
            } else {
                lowerCase = language.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                switch (lowerCase.hashCode()) {
                    case 3365:
                        if (lowerCase.equals("in")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3374:
                        if (lowerCase.equals("iw")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3391:
                        if (lowerCase.equals("ji")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        lowerCase = "id";
                        break;
                    case 1:
                        lowerCase = "he";
                        break;
                    case 2:
                        lowerCase = "yi";
                        break;
                }
            }
            String country = locale.getCountry();
            if ((country == null || country.isEmpty() || (a = a(lowerCase + "-" + country.toLowerCase(Locale.ROOT), str)) == null) && (lowerCase.isEmpty() || "en".equals(lowerCase) || (a = a(lowerCase, str)) == null)) {
                a = a("en", str);
            }
            if (a != null) {
                return !"mod_version".equals(str) ? a : a.replace("{mod_version}", Main.MOD_VERSION).replace("{version_code}", String.valueOf(Main.versionCode));
            }
            if (str.startsWith("region_")) {
                te[] teVarArr2 = ue.a;
                int length = teVarArr2.length;
                while (true) {
                    if (i < length) {
                        teVar = teVarArr2[i];
                        if (!teVar.b.equals(str)) {
                            i++;
                        }
                    } else {
                        teVar = null;
                    }
                }
                if (teVar != null) {
                    return teVar.a(locale);
                }
            }
        }
        return str2;
    }

    public static String a(String str, String str2) {
        Map map;
        if (!is.a.contains(str)) {
            return null;
        }
        if (str == null) {
            map = null;
        } else {
            HashMap hashMap = is.b;
            synchronized (hashMap) {
                map = (Map) hashMap.get(str);
                if (map == null) {
                    map = is.a(str);
                    if (map != null) {
                        hashMap.put(str, map);
                    }
                }
            }
        }
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }
}
