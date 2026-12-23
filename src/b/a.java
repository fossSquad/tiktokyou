package b;
public abstract class a {
    public static boolean a(String str, String str2) {
        if (str != null && str.length() == str2.length()) {
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                i |= Character.toLowerCase(str.charAt(i2)) ^ Character.toLowerCase(str2.charAt(i2));
            }
            if (i == 0) {
                return true;
            }
        }
        return false;
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        char[] charArray = "0123456789abcdef".toCharArray();
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            byte b2 = bArr[i];
            cArr[i2] = charArray[(b2 >>> 4) & 15];
            cArr[i2 + 1] = charArray[b2 & 15];
        }
        return new String(cArr);
    }
}
