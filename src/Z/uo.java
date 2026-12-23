package Z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CancellationException;

public abstract class uo {
    public static final int[] a;
    public static final int[][] b;
    public static final int c;
    public static final int d;

    static {
        int[] iArr = {18, 40, 75, 130, 220, 340, 465};
        a = iArr;
        int i = (iArr[6] + 2) / 3;
        c = i;
        d = i * i;
        b = new int[][]{new int[]{0, 1, 2}, new int[]{1, 2, 3}, new int[]{2, 3, 4}, new int[]{3, 4, 5}, new int[]{0, 2, 4}, new int[]{1, 3, 5}};
    }

    public static boolean a(to toVar) {
        if (toVar.a.length / 6 != 0) {
            long j = toVar.b;
            if (j >= 500 && j <= 60000) {
                HashMap hashMap = new HashMap();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i >= toVar.a.length / 6) {
                        break;
                    }
                    int i3 = 0;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (toVar.a[(i * 6) + i4] >= 0) {
                            i3++;
                        }
                    }
                    if (i3 >= 4) {
                        i2++;
                        for (int i5 = 0; i5 < 6; i5++) {
                            int a2 = a(toVar, i, i5, 0);
                            if (a2 >= 0) {
                                hashMap.put(Integer.valueOf(a2), Boolean.TRUE);
                            }
                        }
                    }
                    i++;
                }
                if (i2 >= (r5.length / 6) * 0.35d && hashMap.size() >= Math.min(30, toVar.a.length / 6)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int b(to toVar, int i, int i2, int i3) {
        int i4 = (i * 6) + i2;
        short[] sArr = toVar.a;
        short s = sArr[i4];
        short s2 = sArr[i4 + (i2 == 0 ? 3 : 2)];
        if (s >= 0 && s2 >= 0) {
            int i5 = i3 / 2;
            int i6 = ((s * 1000) + i5) / i3;
            int i7 = ((s2 * 1000) + i5) / i3;
            int i8 = a[6];
            if (i6 < i8 && i7 < i8) {
                return (i7 / 3) + ((i6 / 3) * c);
            }
        }
        return -1;
    }

    public static to a(short[] sArr, int i, int i2) {
        int i3;
        short[] sArr2 = sArr;
        int i4 = i;
        if (i4 >= 0 && i2 <= sArr2.length && i2 >= i4) {
            int i5 = i2 - i4;
            int i6 = 0;
            int max = Math.max(0, ((i5 - 1024) / 256) + 1);
            int i7 = 1024;
            if (i5 < 1024) {
                max = 0;
            }
            short[] sArr3 = new short[max * 6];
            Arrays.fill(sArr3, (short) -1);
            double[] dArr = new double[1024];
            double[] dArr2 = new double[1024];
            double[] dArr3 = new double[1024];
            for (int i8 = 0; i8 < 1024; i8++) {
                dArr3[i8] = 0.5d - (Math.cos((i8 * 6.283185307179586d) / 1023.0d) * 0.5d);
            }
            int i9 = 0;
            while (i9 < max) {
                if ((i9 & 127) == 0 && Thread.currentThread().isInterrupted()) {
                    throw new CancellationException();
                }
                double d2 = 0.0d;
                int i10 = i6;
                double d3 = 0.0d;
                while (i10 < i7) {
                    double[] dArr4 = dArr;
                    double d4 = sArr2[((i9 * 256) + i4) + i10] / 32768.0d;
                    d3 = (d4 * d4) + d3;
                    dArr4[i10] = d4 * dArr3[i10];
                    dArr2[i10] = 0.0d;
                    i10++;
                    dArr = dArr4;
                }
                double[] dArr5 = dArr;
                if (d3 / 1024.0d >= 4.0E-6d) {
                    int i11 = i6;
                    for (int i12 = 1; i12 < i7; i12++) {
                        int i13 = 512;
                        while (true) {
                            int i14 = i11 & i13;
                            i11 ^= i13;
                            if (i14 == 0) {
                                break;
                            }
                            i13 >>= 1;
                        }
                        if (i12 < i11) {
                            double d5 = dArr5[i12];
                            dArr5[i12] = dArr5[i11];
                            dArr5[i11] = d5;
                            double d6 = dArr2[i12];
                            dArr2[i12] = dArr2[i11];
                            dArr2[i11] = d6;
                        }
                    }
                    int i15 = 2;
                    while (i15 <= i7) {
                        double d7 = (-6.283185307179586d) / i15;
                        double cos = Math.cos(d7);
                        double sin = Math.sin(d7);
                        while (i6 < i7) {
                            double d8 = 1.0d;
                            double d9 = d2;
                            int i16 = 0;
                            while (true) {
                                int i17 = i15 / 2;
                                if (i16 < i17) {
                                    int i18 = i6 + i16;
                                    int i19 = i17 + i18;
                                    double d10 = dArr5[i19];
                                    double d11 = dArr2[i19];
                                    double d12 = (d8 * d10) - (d9 * d11);
                                    double d13 = (d10 * d9) + (d11 * d8);
                                    dArr5[i19] = dArr5[i18] - d12;
                                    dArr2[i19] = dArr2[i18] - d13;
                                    dArr5[i18] = dArr5[i18] + d12;
                                    dArr2[i18] = dArr2[i18] + d13;
                                    double d14 = (d8 * cos) - (d9 * sin);
                                    d9 = (d9 * cos) + (d8 * sin);
                                    i16++;
                                    d8 = d14;
                                }
                            }
                            i6 += i15;
                            i7 = 1024;
                            d2 = 0.0d;
                        }
                        i15 <<= 1;
                        i6 = 0;
                        i7 = 1024;
                        d2 = 0.0d;
                    }
                    int i20 = 0;
                    while (i20 < 6) {
                        int i21 = a[i20];
                        int i22 = -1;
                        double d15 = 0.0d;
                        double d16 = 0.0d;
                        while (true) {
                            i3 = i20 + 1;
                            if (i21 >= a[i3]) {
                                break;
                            }
                            double d17 = dArr5[i21];
                            double d18 = dArr2[i21];
                            double d19 = (d18 * d18) + (d17 * d17);
                            d16 += d19;
                            if (d19 > d15) {
                                i22 = i21;
                                d15 = d19;
                            }
                            i21++;
                        }
                        if (d15 > 0.001d && d15 > (d16 / (r0 - r15[i20])) * 2.5d) {
                            sArr3[(i9 * 6) + i20] = (short) i22;
                        }
                        i20 = i3;
                    }
                }
                i9++;
                sArr2 = sArr;
                i4 = i;
                dArr = dArr5;
                i6 = 0;
                i7 = 1024;
            }
            return new to(sArr3, Math.round((i5 * 1000.0d) / 11025.0d));
        }
        throw new IllegalArgumentException("PCM range");
    }

    public static int a(to toVar, to toVar2, int i, int i2, boolean z) {
        double d2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int[] iArr2;
        int i7;
        int i8;
        int i9;
        int i10;
        to toVar3 = toVar2;
        double d3 = z ? 0.18d : 0.25d;
        int i11 = 4;
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            short[] sArr = toVar3.a;
            if (i12 >= sArr.length / 6) {
                double d4 = d3;
                int[] iArr5 = iArr3;
                boolean z2 = i13 < 40;
                if (i13 != 0) {
                    double d5 = i13;
                    if (i14 >= (z ? 0.54d : 0.65d) * d5) {
                        double d6 = z ? 0.32d : 0.5d;
                        double d7 = z ? 0.09d : 0.25d;
                        double d8 = i16;
                        if (z2) {
                            d6 = 0.6d;
                        }
                        if (d8 >= d6 * d5) {
                            if (i17 >= d5 * (z2 ? 0.5d : d7)) {
                                for (int i18 = 0; i18 < 4; i18++) {
                                    int i19 = iArr4[i18];
                                    if (i19 >= 4) {
                                        if (iArr5[i18] < i19 * (z2 ? 0.4d : d4)) {
                                            return 0;
                                        }
                                    }
                                }
                                return (i15 * 1000) / i13;
                            }
                        }
                    }
                }
                return 0;
            }
            if (i12 != ((sArr.length / 6) + 3) / i11 || (i10 = iArr4[0]) < i11) {
                d2 = d3;
                i3 = 1;
            } else {
                i3 = 1;
                d2 = d3;
                if (iArr3[0] < i10 * d2) {
                    return 0;
                }
            }
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 6; i20 < i22; i22 = 6) {
                if (toVar3.a[(i12 * 6) + i20] >= 0) {
                    i21++;
                }
                i20++;
            }
            if (i21 < 4) {
                iArr = iArr3;
            } else {
                int min = Math.min(3, (i12 * 4) / (toVar3.a.length / 6));
                i13++;
                iArr4[min] = iArr4[min] + 1;
                int i23 = ((((i2 / 2) + ((i12 + 2) * 1000)) / i2) - 2) + i;
                int i24 = 0;
                int i25 = 0;
                int i26 = -1;
                while (i26 <= i3) {
                    int i27 = i23 + i26;
                    if (i27 < 0) {
                        i4 = min;
                        i5 = i23;
                        i6 = i26;
                        iArr2 = iArr3;
                    } else {
                        i4 = min;
                        int i28 = 6;
                        if (i27 >= toVar.a.length / 6) {
                            i5 = i23;
                            i6 = i26;
                            iArr2 = iArr3;
                        } else {
                            i5 = i23;
                            i6 = i26;
                            int i29 = 0;
                            int i30 = 0;
                            int i31 = 0;
                            int i32 = 0;
                            int i33 = -1;
                            while (true) {
                                iArr2 = iArr3;
                                if (i29 >= i28) {
                                    break;
                                }
                                short s = toVar3.a[(i12 * 6) + i29];
                                if (s < 0) {
                                    i7 = i29;
                                } else {
                                    if (z) {
                                        int i34 = ((s * i2) + 500) / 1000;
                                        int[] iArr6 = a;
                                        if (i34 < iArr6[i29]) {
                                            i8 = i29 - 1;
                                        } else {
                                            int i35 = i29 + 1;
                                            i8 = i34 >= iArr6[i35] ? i35 : i29;
                                        }
                                        if (i8 >= 0) {
                                            i7 = i29;
                                            i9 = i34;
                                            if (i8 < 6) {
                                                if (i8 == i33) {
                                                }
                                            }
                                        } else {
                                            i7 = i29;
                                        }
                                    } else {
                                        i7 = i29;
                                        i8 = i7;
                                        i9 = s;
                                    }
                                    short s2 = toVar.a[(i27 * 6) + i8];
                                    if (s2 >= 0) {
                                        int abs = Math.abs(i9 - s2);
                                        if (abs <= 1) {
                                            i32++;
                                        }
                                        if (abs <= 2) {
                                            i31 += 3 - abs;
                                            i30++;
                                            i33 = i8;
                                        }
                                    }
                                }
                                i29 = i7 + 1;
                                toVar3 = toVar2;
                                iArr3 = iArr2;
                                i28 = 6;
                            }
                            i25 = Math.max(i25, i31);
                            if (i30 < 4) {
                                i30 = i32;
                            }
                            i24 = Math.max(i24, i30);
                        }
                    }
                    i26 = i6 + 1;
                    toVar3 = toVar2;
                    min = i4;
                    i23 = i5;
                    iArr3 = iArr2;
                    i3 = 1;
                }
                int i36 = min;
                iArr = iArr3;
                i15 += i25;
                if (i24 >= 2) {
                    i14++;
                }
                if (i24 >= 3) {
                    i16++;
                    iArr[i36] = iArr[i36] + 1;
                }
                if (i24 >= 4) {
                    i17++;
                }
            }
            i12++;
            toVar3 = toVar2;
            d3 = d2;
            iArr3 = iArr;
            i11 = 4;
        }
    }

    public static int a(to toVar, int i, int i2, int i3) {
        int i4 = ((i2 * 2) + i3) << 24;
        for (int i5 : b[i2]) {
            short s = toVar.a[(i * 6) + i5];
            if (s < 0) {
                return -1;
            }
            i4 = ((i4 & 16777215) << 8) | ((s + i3) / 2) | ((-16777216) & i4);
        }
        return i4;
    }
}
