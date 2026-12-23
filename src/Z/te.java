package Z;

import java.util.Collections;
import java.util.Locale;
import java.util.Map;

public final class te {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Map g;

    public te(int i, String str, String str2, String str3, String str4, String str5, Map map) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = map == null ? Collections.EMPTY_MAP : map;
    }

    public final String a(Locale locale) {
        String lowerCase;
        char c;
        String displayCountry;
        String str;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String language = locale.getLanguage();
        te[] teVarArr = ue.a;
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
        if (country != null && !country.isEmpty()) {
            String str2 = (String) this.g.get(lowerCase + "-" + country.toLowerCase(Locale.ROOT));
            if (str2 != null && !str2.isEmpty()) {
                return str2;
            }
        }
        if (!lowerCase.isEmpty() && (str = (String) this.g.get(lowerCase)) != null && !str.isEmpty()) {
            return str;
        }
        if (!this.d.isEmpty() && (displayCountry = new Locale("", this.d.toUpperCase(Locale.ROOT)).getDisplayCountry(locale)) != null && !displayCountry.isEmpty() && !displayCountry.equalsIgnoreCase(this.d)) {
            return displayCountry;
        }
        String str3 = (String) this.g.get("en");
        return (str3 == null || str3.isEmpty()) ? this.c : str3;
    }
}
