package Z;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class wk {
    public static final Pattern d = Pattern.compile("((?:\\d+:)?\\d{1,2}:\\d{2}[.,]\\d{1,3})\\s*-->\\s*((?:\\d+:)?\\d{1,2}:\\d{2}[.,]\\d{1,3})");
    public static final Pattern e = Pattern.compile("<[^>]*>");
    public static final Pattern f = Pattern.compile("[\\p{L}\\p{N}]+");
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();

    public static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace((char) 1105, (char) 1077);
    }

    public static wk b(String str) {
        wk wkVar;
        String[] strArr;
        int i;
        wk wkVar2 = new wk();
        String[] split = str.replace("\r", "").split("\n");
        int i2 = 0;
        while (i2 < split.length) {
            Matcher matcher = d.matcher(split[i2]);
            boolean z = true;
            if (matcher.find()) {
                long c = c(matcher.group(1));
                long c2 = c(matcher.group(2));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 >= split.length || split[i3].trim().isEmpty()) {
                        break;
                    }
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(split[i3]);
                    i2 = i3;
                }
                String replaceAll = e.matcher(sb).replaceAll(" ");
                if (c2 <= c) {
                    wkVar = wkVar2;
                    strArr = split;
                    i = i2;
                } else if (replaceAll.isEmpty()) {
                    wkVar = wkVar2;
                    strArr = split;
                    i = i2;
                } else {
                    String trim = replaceAll.replaceAll("\\s+", " ").trim();
                    if (trim.isEmpty()) {
                        wkVar = wkVar2;
                        strArr = split;
                        i = i2;
                    } else {
                        wkVar2.c.add(new vk(c, c2, trim));
                        int length = replaceAll.length();
                        Matcher matcher2 = f.matcher(replaceAll);
                        while (matcher2.find()) {
                            wkVar2.a.add(a(matcher2.group()));
                            ArrayList arrayList = wkVar2.b;
                            long j = c2 - c;
                            long start = matcher2.start() * j;
                            boolean z2 = z;
                            long j2 = length;
                            String[] strArr2 = split;
                            long[] jArr = new long[2];
                            jArr[0] = (start / j2) + c;
                            jArr[z2 ? 1 : 0] = ((j * matcher2.end()) / j2) + c;
                            arrayList.add(jArr);
                            i2 = i2;
                            z = z2 ? 1 : 0;
                            wkVar2 = wkVar2;
                            split = strArr2;
                        }
                        wkVar = wkVar2;
                        strArr = split;
                        i = i2;
                    }
                }
                i2 = i;
            } else {
                wkVar = wkVar2;
                strArr = split;
            }
            i2++;
            wkVar2 = wkVar;
            split = strArr;
        }
        return wkVar2;
    }

    public static long c(String str) {
        String[] split = str.replace(',', '.').split(":");
        long round = Math.round(Double.parseDouble(split[split.length - 1]) * 1000.0d);
        long j = 60000;
        for (int length = split.length - 2; length >= 0; length--) {
            round += Long.parseLong(split[length]) * j;
            j *= 60;
        }
        return round;
    }
}
