package defpackage;

import android.content.Intent;
import android.os.Build;
import android.window.BackEvent;
import es.uma.seguridad.appbase.MainActivity;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class to1 {
    public static final c81 g;
    public static final c81 h;
    public static final c81 i;
    public static final c81 j;
    public static final c81 k;
    public static final float[] a = new float[91];
    public static final uq b = new uq(127448943, false, new ar(0));
    public static final u90 c = new u90(8);
    public static final wg d = new wg(27);
    public static final l50 e = new l50("NO_OWNER", 1);
    public static final KSerializer[] f = new KSerializer[0];
    public static final sw0 l = new sw0(27);
    public static final Object m = new Object();
    public static final sw0 n = new sw0(28);

    static {
        byte b2 = 8;
        g = new c81(new tq1((byte) 23), new sq1((byte) 28), b2);
        h = new c81(new tq1((byte) 24), new sq1((byte) 29), b2);
        i = new c81(new tq1((byte) 25), new xq1((byte) 0), b2);
        j = new c81(new tq1((byte) 26), new xq1((byte) 1), b2);
        k = new c81(new tq1((byte) 27), new xq1((byte) 2), b2);
    }

    public static final ho B(ef2 ef2Var) {
        ho hoVar;
        ef2Var.getClass();
        synchronized (n) {
            hoVar = (ho) ef2Var.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (hoVar == null) {
                iw iwVar = r50.f;
                try {
                    uy uyVar = l10.a;
                    iwVar = cy0.a.k;
                } catch (d71 | IllegalStateException unused) {
                }
                ho hoVar2 = new ho(iwVar.q(new s12(null)));
                ef2Var.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", hoVar2);
                hoVar = hoVar2;
            }
        }
        return hoVar;
    }

    public static final void C(he0 he0Var, od0 od0Var) {
        od0Var.getClass();
        wa2.f(2, od0Var);
        od0Var.g(he0Var, 1);
    }

    public static final boolean D(float f2) {
        return Float.isNaN(f2) || Math.abs(f2) < 0.5f;
    }

    public static u22 E(zc0 zc0Var) {
        zc0Var.getClass();
        return new u22(zc0Var);
    }

    public static Lazy F(rt0 rt0Var, zc0 zc0Var) {
        v01 v01Var = v01.B;
        int iOrdinal = rt0Var.ordinal();
        if (iOrdinal == 0) {
            return new u22(zc0Var);
        }
        if (iOrdinal == 1) {
            wp1 wp1Var = new wp1();
            wp1Var.f = zc0Var;
            wp1Var.g = v01Var;
            return wp1Var;
        }
        if (iOrdinal != 2) {
            dk.n();
            return null;
        }
        uc2 uc2Var = new uc2();
        uc2Var.f = zc0Var;
        uc2Var.g = v01Var;
        return uc2Var;
    }

    public static final long G(float f2, long j2, long j3) {
        k81 k81Var = fp.x;
        long jA = vo.a(j2, k81Var);
        long jA2 = vo.a(j3, k81Var);
        float fC = vo.c(jA);
        float fG = vo.g(jA);
        float f3 = vo.f(jA);
        float fD = vo.d(jA);
        float fC2 = vo.c(jA2);
        float fG2 = vo.g(jA2);
        float f4 = vo.f(jA2);
        float fD2 = vo.d(jA2);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return vo.a(h(p5.K(fG, fG2, f2), p5.K(f3, f4, f2), p5.K(fD, fD2, f2), p5.K(fC, fC2, f2), k81Var), vo.e(j3));
    }

    public static final p01 H(he0 he0Var, p01 p01Var) {
        if (p01Var.b(u4.t)) {
            return p01Var;
        }
        he0Var.S(1219399079, 0, null, null);
        p01 p01Var2 = (p01) p01Var.a(new u(he0Var, (byte) 4), m01.a);
        he0Var.p(false);
        return p01Var2;
    }

    public static final p01 I(he0 he0Var, p01 p01Var) {
        he0Var.W(439770924);
        p01 p01VarH = H(he0Var, p01Var);
        he0Var.p(false);
        return p01VarH;
    }

    public static final p01 J(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new a90(kd0Var));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0199 A[LOOP:7: B:106:0x0197->B:107:0x0199, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x0221  */
    /* JADX WARN: Code duplicated, block: B:139:0x0225  */
    /* JADX WARN: Code duplicated, block: B:141:0x0229  */
    /* JADX WARN: Code duplicated, block: B:143:0x022d  */
    /* JADX WARN: Code duplicated, block: B:144:0x022f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0232  */
    /* JADX WARN: Code duplicated, block: B:146:0x0235  */
    /* JADX WARN: Code duplicated, block: B:148:0x0238  */
    /* JADX WARN: Code duplicated, block: B:149:0x023a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x024b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0259  */
    /* JADX WARN: Code duplicated, block: B:162:0x026c  */
    /* JADX WARN: Code duplicated, block: B:194:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0213 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0155 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0192 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0145  */
    /* JADX WARN: Code duplicated, block: B:96:0x015c A[LOOP:5: B:95:0x015a->B:96:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    public static long K(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        int i8;
        long j3;
        char cCharAt;
        j40 j40Var;
        char cCharAt2;
        j40 j40Var2;
        long j4;
        int i9;
        int iMin;
        int i10;
        int i11;
        int i12;
        int iMin2;
        int i13;
        int i14;
        int i15;
        int i16;
        double d2;
        long jQ;
        char cCharAt3;
        int i17;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        int i18;
        int i19;
        char cCharAt7;
        if (str.length() == 0) {
            dk.i("The string is empty");
            return 0L;
        }
        char cCharAt8 = str.charAt(0);
        int i20 = 1;
        char c2 = '-';
        char c3 = '+';
        if (cCharAt8 != '+') {
            i3 = cCharAt8 != '-' ? 0 : 1;
            i2 = i3;
        } else {
            i2 = 0;
            i3 = 1;
        }
        if (str.length() <= i3) {
            dk.i("No components");
            return 0L;
        }
        if (str.charAt(i3) != 'P') {
            dk.i("");
            return 0L;
        }
        int i21 = i3 + 1;
        if (i21 == str.length()) {
            dk.i("");
            return 0L;
        }
        int i22 = 0;
        j40 j40Var3 = null;
        long jG = 0;
        long j5 = 0;
        while (i21 < str.length()) {
            char cCharAt9 = str.charAt(i21);
            if (cCharAt9 != 'T') {
                bx0 bx0Var = bx0.c;
                int i23 = i20;
                char cCharAt10 = str.charAt(i21);
                if (cCharAt10 != c3) {
                    if (cCharAt10 != c2) {
                        i4 = i21;
                    } else {
                        i4 = i21 + 1;
                        i5 = -1;
                    }
                    while (i4 < str.length() && str.charAt(i4) == '0') {
                        i4++;
                    }
                    j2 = 0;
                    while (true) {
                        if (i4 < str.length()) {
                            cCharAt6 = str.charAt(i4);
                            i6 = i21;
                            if ('0' > cCharAt6 && cCharAt6 < ':') {
                                i18 = cCharAt6 - '0';
                                i19 = i2;
                                long j6 = bx0Var.a;
                                if (j2 > j6 || (j2 == j6 && i18 > bx0Var.b)) {
                                    i7 = i19;
                                    while (i4 < str.length() && '0' <= (cCharAt7 = str.charAt(i4)) && cCharAt7 < ':') {
                                        i4++;
                                    }
                                    if (i4 != str.length()) {
                                        if (i4 != i6 + ((cCharAt9 == '+' || cCharAt9 == '-') ? i23 : 0)) {
                                            j2 = 4611686018427387903L;
                                        }
                                    }
                                    dk.i("");
                                    return 0L;
                                }
                                j2 = (j2 << 3) + (j2 << i23) + ((long) i18);
                                i4++;
                                i21 = i6;
                                bx0Var = bx0Var;
                                i2 = i19;
                            }
                            j3 = j2;
                            cCharAt = str.charAt(i4);
                            j40Var = j40.SECONDS;
                            if (cCharAt == '.') {
                                i9 = i4 + 1;
                                iMin = Math.min(i4 + 7, str.length());
                                i11 = 0;
                                for (i10 = i9; i10 < iMin; i10++) {
                                    cCharAt5 = str.charAt(i10);
                                    if ('0' <= cCharAt5 || cCharAt5 >= ':') {
                                        for (i12 = 0; i12 < 6 - (i10 - i9); i12++) {
                                            i11 = (i11 << 1) + (i11 << 3);
                                        }
                                        iMin2 = Math.min(i10 + 9, str.length());
                                        i13 = i10;
                                        i14 = 0;
                                        while (true) {
                                            if (i13 < iMin2) {
                                                i17 = iMin2;
                                                cCharAt4 = str.charAt(i13);
                                                i15 = i13;
                                                if ('0' > cCharAt4 && cCharAt4 < ':') {
                                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                                    i13 = i15 + 1;
                                                    iMin2 = i17;
                                                }
                                            } else {
                                                i15 = i13;
                                            }
                                        }
                                        for (i16 = 0; i16 < 9 - (i15 - i10); i16++) {
                                            i14 = (i14 << 1) + (i14 << 3);
                                        }
                                        i4 = i15;
                                        while (i4 < str.length() && '0' <= (cCharAt3 = str.charAt(i4)) && cCharAt3 < ':') {
                                            i4++;
                                        }
                                        if (i4 != i9 || i4 == str.length() || str.charAt(i4) != 'S') {
                                            dk.i("");
                                            return 0L;
                                        }
                                        long j7 = (((long) i11) * 1000000000) + ((long) i14);
                                        long j8 = i5;
                                        double d3 = j7;
                                        switch (j40Var.ordinal()) {
                                            case 0:
                                                d2 = 1.0E-15d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 1:
                                                d2 = 1.0E-12d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 2:
                                                d2 = 1.0E-9d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 3:
                                                d2 = 1.0E-6d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 4:
                                                d2 = 6.0E-5d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 5:
                                                d2 = 0.0036d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            case 6:
                                                d2 = 0.0864d;
                                                jQ = vy0.Q(d3 * d2);
                                                break;
                                            default:
                                                dk.h(j40Var, "Unknown unit: ");
                                                jQ = 0;
                                                break;
                                        }
                                        j5 = jQ * j8;
                                    } else {
                                        i11 = (cCharAt5 - '0') + (i11 << 3) + (i11 << 1);
                                    }
                                }
                                while (i12 < 6 - (i10 - i9)) {
                                    i11 = (i11 << 1) + (i11 << 3);
                                }
                                iMin2 = Math.min(i10 + 9, str.length());
                                i13 = i10;
                                i14 = 0;
                                while (true) {
                                    if (i13 < iMin2) {
                                        i17 = iMin2;
                                        cCharAt4 = str.charAt(i13);
                                        i15 = i13;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                    i13 = i15 + 1;
                                    iMin2 = i17;
                                }
                                while (i16 < 9 - (i15 - i10)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                i4 = i15;
                                while (i4 < str.length()) {
                                    i4++;
                                }
                                if (i4 != i9) {
                                }
                                dk.i("");
                                return 0L;
                            }
                            cCharAt2 = str.charAt(i4);
                            j40Var2 = j40.DAYS;
                            if (cCharAt2 == 'D') {
                                j40Var = j40Var2;
                            } else if (cCharAt2 == 'H') {
                                j40Var = j40.HOURS;
                            } else if (cCharAt2 == 'M') {
                                j40Var = j40.MINUTES;
                            } else if (cCharAt2 != 'S') {
                                j40Var = null;
                            }
                            if (j40Var == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                            }
                            if (j40Var3 == null && j40Var3.compareTo(j40Var) <= 0) {
                                dk.i("Unexpected order of duration components");
                                return 0L;
                            }
                            if (j40Var == j40Var2) {
                                if (i22 != 0) {
                                    dk.i("");
                                    return 0L;
                                }
                                jG = wa2.g(j3, j40Var) * ((long) i5);
                            } else {
                                if (i22 == 0) {
                                    dk.i("");
                                    return 0L;
                                }
                                j4 = j(jG, wa2.g(j3, j40Var) * ((long) i5));
                                if (j4 == 9223372036854759646L) {
                                    dk.i("");
                                    return 0L;
                                }
                                jG = j4;
                            }
                            i21 = i4 + 1;
                            j40Var3 = j40Var;
                            i20 = i23;
                            i2 = i7;
                            c2 = '-';
                            c3 = '+';
                        } else {
                            i6 = i21;
                        }
                        i7 = i2;
                        if (i4 == str.length()) {
                            if (cCharAt9 != '+' || cCharAt9 == '-') {
                                i8 = i23;
                            } else {
                                i8 = 0;
                            }
                            if (i4 == i6 + i8) {
                            }
                            j3 = j2;
                            cCharAt = str.charAt(i4);
                            j40Var = j40.SECONDS;
                            if (cCharAt == '.') {
                                i9 = i4 + 1;
                                iMin = Math.min(i4 + 7, str.length());
                                i11 = 0;
                                while (i10 < iMin) {
                                    cCharAt5 = str.charAt(i10);
                                    if ('0' <= cCharAt5) {
                                    }
                                    while (i12 < 6 - (i10 - i9)) {
                                        i11 = (i11 << 1) + (i11 << 3);
                                    }
                                    iMin2 = Math.min(i10 + 9, str.length());
                                    i13 = i10;
                                    i14 = 0;
                                    while (true) {
                                        if (i13 < iMin2) {
                                            i17 = iMin2;
                                            cCharAt4 = str.charAt(i13);
                                            i15 = i13;
                                            if ('0' > cCharAt4) {
                                            }
                                        } else {
                                            i15 = i13;
                                        }
                                        i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                        i13 = i15 + 1;
                                        iMin2 = i17;
                                    }
                                    while (i16 < 9 - (i15 - i10)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    i4 = i15;
                                    while (i4 < str.length()) {
                                        i4++;
                                    }
                                    if (i4 != i9) {
                                    }
                                    dk.i("");
                                    return 0L;
                                }
                                while (i12 < 6 - (i10 - i9)) {
                                    i11 = (i11 << 1) + (i11 << 3);
                                }
                                iMin2 = Math.min(i10 + 9, str.length());
                                i13 = i10;
                                i14 = 0;
                                while (true) {
                                    if (i13 < iMin2) {
                                        i17 = iMin2;
                                        cCharAt4 = str.charAt(i13);
                                        i15 = i13;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                    i13 = i15 + 1;
                                    iMin2 = i17;
                                }
                                while (i16 < 9 - (i15 - i10)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                i4 = i15;
                                while (i4 < str.length()) {
                                    i4++;
                                }
                                if (i4 != i9) {
                                }
                                dk.i("");
                                return 0L;
                            }
                            cCharAt2 = str.charAt(i4);
                            j40Var2 = j40.DAYS;
                            if (cCharAt2 == 'D') {
                                j40Var = j40Var2;
                            } else if (cCharAt2 == 'H') {
                                j40Var = j40.HOURS;
                            } else if (cCharAt2 == 'M') {
                                j40Var = j40.MINUTES;
                            } else if (cCharAt2 != 'S') {
                                j40Var = null;
                            }
                            if (j40Var == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                            }
                            if (j40Var3 == null) {
                            }
                            if (j40Var == j40Var2) {
                                if (i22 != 0) {
                                    dk.i("");
                                    return 0L;
                                }
                                jG = wa2.g(j3, j40Var) * ((long) i5);
                            } else {
                                if (i22 == 0) {
                                    dk.i("");
                                    return 0L;
                                }
                                j4 = j(jG, wa2.g(j3, j40Var) * ((long) i5));
                                if (j4 == 9223372036854759646L) {
                                    dk.i("");
                                    return 0L;
                                }
                                jG = j4;
                            }
                            i21 = i4 + 1;
                            j40Var3 = j40Var;
                            i20 = i23;
                            i2 = i7;
                            c2 = '-';
                            c3 = '+';
                        }
                        dk.i("");
                        return 0L;
                    }
                }
                i4 = i21 + 1;
                i5 = i23;
                while (i4 < str.length()) {
                    i4++;
                }
                j2 = 0;
                while (true) {
                    if (i4 < str.length()) {
                        cCharAt6 = str.charAt(i4);
                        i6 = i21;
                        if ('0' > cCharAt6) {
                        }
                    } else {
                        i6 = i21;
                    }
                    i7 = i2;
                    if (i4 == str.length()) {
                        if (cCharAt9 != '+') {
                            i8 = i23;
                        } else {
                            i8 = i23;
                        }
                        if (i4 == i6 + i8) {
                        }
                        j3 = j2;
                        cCharAt = str.charAt(i4);
                        j40Var = j40.SECONDS;
                        if (cCharAt == '.') {
                            i9 = i4 + 1;
                            iMin = Math.min(i4 + 7, str.length());
                            i11 = 0;
                            while (i10 < iMin) {
                                cCharAt5 = str.charAt(i10);
                                if ('0' <= cCharAt5) {
                                }
                                while (i12 < 6 - (i10 - i9)) {
                                    i11 = (i11 << 1) + (i11 << 3);
                                }
                                iMin2 = Math.min(i10 + 9, str.length());
                                i13 = i10;
                                i14 = 0;
                                while (true) {
                                    if (i13 < iMin2) {
                                        i17 = iMin2;
                                        cCharAt4 = str.charAt(i13);
                                        i15 = i13;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                    i13 = i15 + 1;
                                    iMin2 = i17;
                                }
                                while (i16 < 9 - (i15 - i10)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                i4 = i15;
                                while (i4 < str.length()) {
                                    i4++;
                                }
                                if (i4 != i9) {
                                }
                                dk.i("");
                                return 0L;
                            }
                            while (i12 < 6 - (i10 - i9)) {
                                i11 = (i11 << 1) + (i11 << 3);
                            }
                            iMin2 = Math.min(i10 + 9, str.length());
                            i13 = i10;
                            i14 = 0;
                            while (true) {
                                if (i13 < iMin2) {
                                    i17 = iMin2;
                                    cCharAt4 = str.charAt(i13);
                                    i15 = i13;
                                    if ('0' > cCharAt4) {
                                    }
                                } else {
                                    i15 = i13;
                                }
                                i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                i13 = i15 + 1;
                                iMin2 = i17;
                            }
                            while (i16 < 9 - (i15 - i10)) {
                                i14 = (i14 << 1) + (i14 << 3);
                            }
                            i4 = i15;
                            while (i4 < str.length()) {
                                i4++;
                            }
                            if (i4 != i9) {
                            }
                            dk.i("");
                            return 0L;
                        }
                        cCharAt2 = str.charAt(i4);
                        j40Var2 = j40.DAYS;
                        if (cCharAt2 == 'D') {
                            j40Var = j40Var2;
                        } else if (cCharAt2 == 'H') {
                            j40Var = j40.HOURS;
                        } else if (cCharAt2 == 'M') {
                            j40Var = j40.MINUTES;
                        } else if (cCharAt2 != 'S') {
                            j40Var = null;
                        }
                        if (j40Var == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                        }
                        if (j40Var3 == null) {
                        }
                        if (j40Var == j40Var2) {
                            if (i22 != 0) {
                                dk.i("");
                                return 0L;
                            }
                            jG = wa2.g(j3, j40Var) * ((long) i5);
                        } else {
                            if (i22 == 0) {
                                dk.i("");
                                return 0L;
                            }
                            j4 = j(jG, wa2.g(j3, j40Var) * ((long) i5));
                            if (j4 == 9223372036854759646L) {
                                dk.i("");
                                return 0L;
                            }
                            jG = j4;
                        }
                        i21 = i4 + 1;
                        j40Var3 = j40Var;
                        i20 = i23;
                        i2 = i7;
                        c2 = '-';
                        c3 = '+';
                    }
                    dk.i("");
                    return 0L;
                    j2 = (j2 << 3) + (j2 << i23) + ((long) i18);
                    i4++;
                    i21 = i6;
                    bx0Var = bx0Var;
                    i2 = i19;
                }
            } else {
                if (i22 != 0 || (i21 = i21 + 1) == str.length()) {
                    dk.i("");
                    return 0L;
                }
                i22 = i20;
            }
        }
        int i24 = i2;
        long jE = f40.e(V(jG, j40.MILLISECONDS), V(j5, j40.NANOSECONDS));
        return (i24 == 0 || jE == f40.j) ? jE : f40.g(jE);
    }

    public static final o01 M(f31 f31Var) {
        int i2;
        if (f31Var == null || (i2 = f31Var.h) == 0) {
            return null;
        }
        return (o01) f31Var.k(i2 - 1);
    }

    public static final void N(nz nzVar) {
        d4 d4Var;
        dr0 dr0VarQ = Q(nzVar);
        if (dr0VarQ.x || (d4Var = ((b5) gr0.a(dr0VarQ)).R) == null) {
            return;
        }
        d4Var.i.b.g(dr0VarQ.g, new c4(d4Var, dr0VarQ));
    }

    public static final s61 O(nz nzVar, int i2) {
        s61 s61Var = ((o01) nzVar).f.m;
        s61Var.getClass();
        if (s61Var.R0() != nzVar || !u61.g(i2)) {
            return s61Var;
        }
        s61 s61Var2 = s61Var.u;
        s61Var2.getClass();
        return s61Var2;
    }

    public static final s61 P(nz nzVar) {
        if (!((o01) nzVar).f.s) {
            kk0.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        s61 s61VarO = O(nzVar, 2);
        if (!s61VarO.R0().s) {
            kk0.b("LayoutCoordinates is not attached.");
        }
        return s61VarO;
    }

    public static final dr0 Q(nz nzVar) {
        s61 s61Var = ((o01) nzVar).f.m;
        if (s61Var != null) {
            return s61Var.t;
        }
        throw hz1.h("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final pb1 R(nz nzVar) {
        pb1 pb1Var = Q(nzVar).s;
        if (pb1Var != null) {
            return pb1Var;
        }
        throw hz1.h("This node does not have an owner.");
    }

    public static final bm0 S(rl1 rl1Var) {
        return new bm0(Math.round(rl1Var.a), Math.round(rl1Var.b), Math.round(rl1Var.c), Math.round(rl1Var.d));
    }

    public static final int T(long j2) {
        float[] fArr = fp.a;
        return (int) (vo.a(j2, fp.e) >>> 32);
    }

    public static final String U(String str) {
        str.getClass();
        int i2 = -1;
        int i3 = 0;
        if (!p02.J(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = lowerCase.charAt(i4);
                    if (sm.j(cCharAt, 31) <= 0 || sm.j(cCharAt, 127) >= 0 || p02.M(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressW = (str.startsWith("[") && str.endsWith("]")) ? w(1, str.length() - 1, str) : w(0, str.length(), str);
        if (inetAddressW == null) {
            return null;
        }
        byte[] address = inetAddressW.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressW.getHostAddress();
            }
            throw new AssertionError(hz1.l("Invalid IPv6 address: '", str, '\''));
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i2 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        ek ekVar = new ek();
        while (i3 < address.length) {
            if (i3 == i2) {
                ekVar.W(58);
                i3 += i6;
                if (i3 == 16) {
                    ekVar.W(58);
                }
            } else {
                if (i3 > 0) {
                    ekVar.W(58);
                }
                byte b2 = address[i3];
                byte[] bArr = cd2.a;
                ekVar.Y(((b2 & 255) << 8) | (address[i3 + 1] & 255));
                i3 += 2;
            }
        }
        return ekVar.F();
    }

    public static final long V(long j2, j40 j40Var) {
        TimeUnit timeUnit = j40Var.f;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j2 && j2 <= jConvert) {
            long jConvert2 = timeUnit2.convert(j2, timeUnit);
            wg wgVar = f40.g;
            long j3 = jConvert2 << 1;
            int i2 = h40.a;
            return j3;
        }
        if (j40Var.compareTo(j40.MILLISECONDS) < 0) {
            return x(za1.n(TimeUnit.MILLISECONDS.convert(j2, timeUnit)));
        }
        long jSignum = Long.signum(j2);
        if (j2 < -9223372036854775807L) {
            j2 = -9223372036854775807L;
        }
        return x(wa2.g(Math.abs(j2), j40Var) * jSignum);
    }

    public static final m51 W(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new m51(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    public static final kc2 X(gv gvVar, iw iwVar, Object obj) {
        kc2 kc2Var = null;
        if ((gvVar instanceof tw) && iwVar.u(em.i) != null) {
            tw twVarE = (tw) gvVar;
            while (!(twVarE instanceof h10) && (twVarE = twVarE.e()) != null) {
                if (twVarE instanceof kc2) {
                    kc2Var = (kc2) twVarE;
                    break;
                }
            }
            if (kc2Var != null) {
                kc2Var.j0(iwVar, obj);
            }
        }
        return kc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0156  */
    /* JADX WARN: Code duplicated, block: B:109:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0165  */
    /* JADX WARN: Code duplicated, block: B:112:0x016a  */
    /* JADX WARN: Code duplicated, block: B:114:0x016e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0184  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0195  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    public static final long a(float f2, float f3, float f4, float f5, dp dpVar) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f6;
        if (dpVar.c()) {
            float f7 = f5 < 0.0f ? 0.0f : f5;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i21 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = i21 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
            f6 = f4 >= 0.0f ? f4 : 0.0f;
            long j2 = ((long) (i23 | ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i24 = vo.h;
            return j2;
        }
        int i25 = dpVar.c;
        if (i25 == -1) {
            jk0.a("Unknown color space, please use a color space in ColorSpaces");
        }
        int i26 = 0;
        float fB3 = dpVar.b(0);
        float fA3 = dpVar.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        if (i28 == 255) {
            i3 = i29 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i28 - 112;
            if (i2 >= 31) {
                i3 = 0;
                i2 = 49;
            } else {
                if (i2 > 0) {
                    int i30 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i30) + 1) | (i27 << 15);
                    } else {
                        i3 = i30;
                    }
                    short s = (short) i4;
                    fB = dpVar.b(1);
                    fA = dpVar.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i10 = 0;
                            i8 = 49;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s2 = (short) i11;
                                fB2 = dpVar.b(2);
                                fA2 = dpVar.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i18 = i15 != 0 ? 512 : 0;
                                    i26 = 31;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i18 = 0;
                                        i26 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i17 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                            } else {
                                                i18 = i17;
                                                i26 = i16;
                                            }
                                            short s3 = (short) i19;
                                            f6 = f5 >= 0.0f ? f5 : 0.0f;
                                            long j3 = (((long) i25) & 63) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((65535 & ((long) s3)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            int i31 = vo.h;
                                            return j3;
                                        }
                                        if (i16 >= -10) {
                                            i20 = (i15 | 8388608) >> (1 - i16);
                                            if ((i20 & 4096) != 0) {
                                                i20 += 8192;
                                            }
                                            i18 = i20 >> 13;
                                        } else {
                                            i18 = 0;
                                        }
                                    }
                                }
                                i19 = i18 | (i13 << 15) | (i26 << 10);
                                short s4 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j4 = (((long) i25) & 63) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((65535 & ((long) s4)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i32 = vo.h;
                                return j4;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s5 = (short) i11;
                    fB2 = dpVar.b(2);
                    fA2 = dpVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i18 = i15 != 0 ? 512 : 0;
                        i26 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i18 = 0;
                            i26 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                    i26 = i16;
                                }
                                short s6 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j5 = (((long) i25) & 63) | ((((long) s) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s6)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i33 = vo.h;
                                return j5;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i26 << 10);
                    short s7 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j6 = (((long) i25) & 63) | ((((long) s) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s7)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i34 = vo.h;
                    return j6;
                }
                if (i2 >= -10) {
                    int i35 = (i29 | 8388608) >> (1 - i2);
                    if ((i35 & 4096) != 0) {
                        i35 += 8192;
                    }
                    i3 = i35 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i27 << 15) | (i2 << 10);
        short s8 = (short) i4;
        fB = dpVar.b(1);
        fA = dpVar.a(1);
        if (f3 >= fB) {
            fB = f3;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i10 = 0;
                i8 = 49;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s9 = (short) i11;
                    fB2 = dpVar.b(2);
                    fA2 = dpVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i18 = i15 != 0 ? 512 : 0;
                        i26 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i18 = 0;
                            i26 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                    i26 = i16;
                                }
                                short s10 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j7 = (((long) i25) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s10)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i36 = vo.h;
                                return j7;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i26 << 10);
                    short s11 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j8 = (((long) i25) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s11)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i37 = vo.h;
                    return j8;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s12 = (short) i11;
        fB2 = dpVar.b(2);
        fA2 = dpVar.a(2);
        if (f4 >= fB2) {
            fB2 = f4;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i18 = i15 != 0 ? 512 : 0;
            i26 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i18 = 0;
                i26 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                        i26 = i16;
                    }
                    short s13 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j9 = (((long) i25) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s13)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i38 = vo.h;
                    return j9;
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i18 = i20 >> 13;
                } else {
                    i18 = 0;
                }
            }
        }
        i19 = i18 | (i13 << 15) | (i26 << 10);
        short s14 = (short) i19;
        if (f5 >= 0.0f) {
        }
        long j10 = (((long) i25) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        int i39 = vo.h;
        return j10;
    }

    public static final long b(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = vo.h;
        return j2;
    }

    public static final long c(long j2) {
        long j3 = j2 << 32;
        int i2 = vo.h;
        return j3;
    }

    public static long d(int i2, int i3, int i4) {
        return b(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static final long e(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = jp0.F;
        return j2;
    }

    public static final void f(p01 p01Var, od0 od0Var, he0 he0Var, int i2) {
        he0Var.X(-1298353104);
        int i3 = i2 | 6 | (he0Var.h(od0Var) ? 32 : 16);
        byte b2 = 1;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = new j12(v01.j);
                he0Var.g0(objL);
            }
            m01 m01Var = m01.a;
            g((j12) objL, m01Var, od0Var, he0Var, (i3 << 3) & 1008);
            p01Var = m01Var;
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new m6(p01Var, od0Var, i2, b2);
        }
    }

    public static final void g(j12 j12Var, p01 p01Var, od0 od0Var, he0 he0Var, int i2) {
        int i3;
        he0Var.X(-511989831);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.h(j12Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.f(p01Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(od0Var) ? 256 : 128;
        }
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            int iHashCode = Long.hashCode(he0Var.T);
            fe0 fe0VarF = sm.F(he0Var);
            p01 p01VarI = I(he0Var, p01Var);
            xe1 xe1VarL = he0Var.l();
            ws wsVar = ws.o;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(j12Var.c, he0Var, j12Var);
            dw1.z(j12Var.d, he0Var, fe0VarF);
            dw1.z(j12Var.e, he0Var, od0Var);
            zr.d.getClass();
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            dw1.z(yr.f, he0Var, Integer.valueOf(iHashCode));
            he0Var.p(true);
            if (he0Var.A()) {
                he0Var.W(-1259187287);
                he0Var.p(false);
            } else {
                he0Var.W(-1259245908);
                boolean zH = he0Var.h(j12Var);
                Object objL = he0Var.L();
                if (zH || objL == fs.a) {
                    objL = new g8(j12Var, (byte) 15);
                    he0Var.g0(objL);
                }
                qk.j((zc0) objL, he0Var);
                he0Var.p(false);
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new g12(j12Var, p01Var, od0Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long h(float f2, float f3, float f4, float f5, dp dpVar) {
        int i2;
        int i3;
        int i4;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (dpVar.c()) {
            long j2 = ((long) ((((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f4) + 0.5f)))) << 32;
            int i19 = vo.h;
            return j2;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
        int i20 = iFloatToRawIntBits3 >>> 31;
        int i21 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i22 = iFloatToRawIntBits3 & 8388607;
        int i23 = 49;
        int i24 = 0;
        if (i21 == 255) {
            i3 = i22 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i21 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i25 = i22 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i25) + 1) | (i20 << 15);
                    } else {
                        i3 = i25;
                    }
                    short s = (short) i4;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s2 = (short) i11;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i16 = i14 - 112;
                                    if (i16 < 31) {
                                        if (i16 <= 0) {
                                            i24 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                            } else {
                                                i23 = i16;
                                            }
                                        } else if (i16 >= -10) {
                                            i18 = (i15 | 8388608) >> (1 - i16);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i23 = 0;
                                            i24 = i18 >> 13;
                                        } else {
                                            i23 = 0;
                                        }
                                    }
                                    long jMax = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                                    int i26 = vo.h;
                                    return jMax;
                                }
                                i24 = i15 == 0 ? 0 : 512;
                                i23 = 31;
                                i17 = (i13 << 15) | (i23 << 10) | i24;
                                long jMax2 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                                int i27 = vo.h;
                                return jMax2;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s3 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i16 = i14 - 112;
                        if (i16 < 31) {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i23 = i16;
                                }
                            } else if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i23 = 0;
                                i24 = i18 >> 13;
                            } else {
                                i23 = 0;
                            }
                        }
                        long jMax3 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                        int i28 = vo.h;
                        return jMax3;
                    }
                    i24 = i15 == 0 ? 0 : 512;
                    i23 = 31;
                    i17 = (i13 << 15) | (i23 << 10) | i24;
                    long jMax4 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                    int i29 = vo.h;
                    return jMax4;
                }
                if (i2 >= -10) {
                    int i30 = (i22 | 8388608) >> (1 - i2);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i3 = i30 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i20 << 15) | (i2 << 10);
        short s4 = (short) i4;
        iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s5 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i16 = i14 - 112;
                        if (i16 < 31) {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i23 = i16;
                                }
                            } else if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i23 = 0;
                                i24 = i18 >> 13;
                            } else {
                                i23 = 0;
                            }
                        }
                        long jMax5 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                        int i210 = vo.h;
                        return jMax5;
                    }
                    i24 = i15 == 0 ? 0 : 512;
                    i23 = 31;
                    i17 = (i13 << 15) | (i23 << 10) | i24;
                    long jMax6 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
                    int i211 = vo.h;
                    return jMax6;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s6 = (short) i11;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i16 = i14 - 112;
            if (i16 < 31) {
                if (i16 <= 0) {
                    i24 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                    } else {
                        i23 = i16;
                    }
                } else if (i16 >= -10) {
                    i18 = (i15 | 8388608) >> (1 - i16);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i23 = 0;
                    i24 = i18 >> 13;
                } else {
                    i23 = 0;
                }
            }
            long jMax7 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
            int i212 = vo.h;
            return jMax7;
        }
        i24 = i15 == 0 ? 0 : 512;
        i23 = 31;
        i17 = (i13 << 15) | (i23 << 10) | i24;
        long jMax8 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) dpVar.c) & 63);
        int i213 = vo.h;
        return jMax8;
    }

    public static final void i(f31 f31Var, o01 o01Var) {
        f31 f31VarY = Q(o01Var).y();
        int i2 = f31VarY.h - 1;
        Object[] objArr = f31VarY.f;
        if (i2 < objArr.length) {
            while (i2 >= 0) {
                f31Var.b((o01) ((dr0) objArr[i2]).J.g);
                i2--;
            }
        }
    }

    public static final long j(long j2, long j3) {
        if (j2 != 4611686018427387903L && j2 != -4611686018427387903L) {
            return (j3 == 4611686018427387903L || j3 == -4611686018427387903L) ? j3 : za1.n(j2 + j3);
        }
        if ((-4611686018427387903L >= j3 || j3 >= 4611686018427387903L) && (j3 ^ j2) < 0) {
            return 9223372036854759646L;
        }
        return j2;
    }

    public static final be0 k(be0 be0Var) {
        if (be0Var == null) {
            be0Var = null;
        }
        if (be0Var != null) {
            return be0Var;
        }
        ks.b("Inconsistent composition");
        dk.d();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final uq0 l(o01 o01Var) {
        if ((o01Var.h & 2) != 0) {
            if (o01Var instanceof uq0) {
                return (uq0) o01Var;
            }
            if (o01Var instanceof oz) {
                o01 o01Var2 = ((oz) o01Var).u;
                while (o01Var2 != 0) {
                    if (o01Var2 instanceof uq0) {
                        return (uq0) o01Var2;
                    }
                    o01Var2 = (!(o01Var2 instanceof oz) || (o01Var2.h & 2) == 0) ? o01Var2.k : ((oz) o01Var2).u;
                }
            }
        }
        return null;
    }

    public static pf m() throws InterruptedException {
        pf pfVar = pf.l;
        pfVar.getClass();
        pf pfVar2 = pfVar.f;
        if (pfVar2 == null) {
            long jNanoTime = System.nanoTime();
            pf.i.await(pf.j, TimeUnit.MILLISECONDS);
            pf pfVar3 = pf.l;
            pfVar3.getClass();
            if (pfVar3.f != null || System.nanoTime() - jNanoTime < pf.k) {
                return null;
            }
            return pf.l;
        }
        long jNanoTime2 = pfVar2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            pf.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        pf pfVar4 = pf.l;
        pfVar4.getClass();
        pfVar4.f = pfVar2.f;
        pfVar2.f = null;
        return pfVar2;
    }

    public static final Object n(nz nzVar, zc0 zc0Var, hv hvVar) {
        Object obj;
        s61 s61VarP;
        Object objA0;
        o61 o61Var;
        if (((o01) nzVar).f.s) {
            o01 o01Var = (o01) nzVar;
            if (!o01Var.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var2 = o01Var.f.j;
            dr0 dr0VarQ = Q(nzVar);
            loop0: while (true) {
                obj = null;
                if (dr0VarQ == null) {
                    break;
                }
                if ((((o01) dr0VarQ.J.g).i & 524288) != 0) {
                    while (o01Var2 != null) {
                        if ((o01Var2.h & 524288) != 0) {
                            o01 o01VarM = o01Var2;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof kj) {
                                    obj = o01VarM;
                                    break loop0;
                                }
                                if ((o01VarM.h & 524288) != 0 && (o01VarM instanceof oz)) {
                                    int i2 = 0;
                                    for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                        if ((o01Var3.h & 524288) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                o01VarM = o01Var3;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                o01VarM = M(f31Var);
                            }
                        }
                        o01Var2 = o01Var2.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var2 = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
            kj kjVar = (kj) obj;
            if (kjVar != null && (objA0 = kjVar.a0((s61VarP = P(nzVar)), new s4(zc0Var, s61VarP, (byte) 2), hvVar)) == sw.f) {
                return objA0;
            }
        }
        return nc2.a;
    }

    public static final void o(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void p(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void q(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 <= i3) {
                return;
            }
            dk.i(hz1.i(i2, i3, "fromIndex: ", " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
    }

    public static final Object s(so1 so1Var, kd0 kd0Var, gv gvVar) {
        if (so1Var.g() && so1Var.i() && so1Var.h()) {
            return kd0Var.k(gvVar);
        }
        if (gvVar.f().u(em.h) == null) {
            return kd0Var.k(gvVar);
        }
        i iVar = new i(kd0Var, null, (byte) 20);
        b92 b92Var = (b92) gvVar.f().u(b92.g);
        kw kwVar = b92Var != null ? b92Var.f : null;
        if (kwVar != null) {
            return wi2.G(kwVar, iVar, gvVar);
        }
        zl zlVar = new zl(1, p5.E(gvVar));
        zlVar.v();
        try {
            c92 c92Var = so1Var.d;
            if (c92Var != null) {
                c92Var.execute(new bn1(zlVar, so1Var, iVar));
                return zlVar.u();
            }
            sm.L("internalTransactionExecutor");
            throw null;
        } catch (RejectedExecutionException e2) {
            zlVar.m(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
        }
    }

    public static p01 t(p01 p01Var, pd0 pd0Var) {
        return p01Var.c(new es(pd0Var));
    }

    public static final long u(long j2, long j3) {
        float f2;
        float f3;
        long jA = vo.a(j2, vo.e(j3));
        float fC = vo.c(j3);
        float fC2 = vo.c(jA);
        float f4 = 1.0f - fC2;
        float f5 = (fC * f4) + fC2;
        float fG = vo.g(jA);
        float fG2 = vo.g(j3);
        float f6 = 0.0f;
        if (f5 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fC) * f4) + (fG * fC2)) / f5;
        }
        float f7 = vo.f(jA);
        float f8 = vo.f(j3);
        if (f5 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((f8 * fC) * f4) + (f7 * fC2)) / f5;
        }
        float fD = vo.d(jA);
        float fD2 = vo.d(j3);
        if (f5 != 0.0f) {
            f6 = (((fD2 * fC) * f4) + (fD * fC2)) / f5;
        }
        return h(f2, f3, f6, f5, vo.e(j3));
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    public static final InetAddress w(int i2, int i3, String str) {
        int i4;
        int i5;
        int iM;
        byte[] bArr = new byte[16];
        int i6 = i2;
        int i7 = 0;
        int i8 = -1;
        int i9 = -1;
        while (i6 < i3) {
            if (i7 == 16) {
                return null;
            }
            int i10 = i6 + 2;
            if (i10 <= i3 && w02.E(str, "::", i6, false)) {
                if (i8 != -1) {
                    return null;
                }
                i7 += 2;
                i8 = i7;
                if (i10 == i3) {
                    break;
                }
                i9 = i10;
                i4 = 0;
                i6 = i9;
                while (i6 < i3) {
                    iM = cd2.m(str.charAt(i6));
                    if (iM != -1) {
                        break;
                        break;
                    }
                    i4 = (i4 << 4) + iM;
                    i6++;
                }
                i5 = i6 - i9;
                return i5 == 0 ? null : null;
            }
            if (i7 != 0) {
                if (!w02.E(str, ":", i6, false)) {
                    if (!w02.E(str, ".", i6, false)) {
                        return null;
                    }
                    int i11 = i7 - 2;
                    int i12 = i11;
                    while (i9 < i3) {
                        if (i12 == 16) {
                            return null;
                        }
                        if (i12 != i11) {
                            if (str.charAt(i9) != '.') {
                                return null;
                            }
                            i9++;
                        }
                        int i13 = 0;
                        int i14 = i9;
                        while (i14 < i3) {
                            char cCharAt = str.charAt(i14);
                            if (sm.j(cCharAt, 48) < 0 || sm.j(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i13 == 0 && i9 != i14) || (i13 = ((i13 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i14++;
                        }
                        if (i14 - i9 == 0) {
                            return null;
                        }
                        bArr[i12] = (byte) i13;
                        i12++;
                        i9 = i14;
                    }
                    if (i12 != i7 + 2) {
                        return null;
                    }
                    i7 += 2;
                    break;
                }
                i6++;
            }
            i9 = i6;
            i4 = 0;
            i6 = i9;
            while (i6 < i3) {
                iM = cd2.m(str.charAt(i6));
                if (iM != -1) {
                    break;
                }
                i4 = (i4 << 4) + iM;
                i6++;
            }
            i5 = i6 - i9;
            if (i5 == 0 && i5 <= 4) {
                int i15 = i7 + 1;
                bArr[i7] = (byte) (255 & (i4 >>> 8));
                i7 += 2;
                bArr[i15] = (byte) (i4 & 255);
            }
        }
        if (i7 != 16) {
            if (i8 == -1) {
                return null;
            }
            int i16 = i7 - i8;
            System.arraycopy(bArr, i8, bArr, 16 - i16, i16);
            Arrays.fill(bArr, i8, (16 - i7) + i8, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final long x(long j2) {
        long j3 = (j2 << 1) + 1;
        f40.g.getClass();
        int i2 = h40.a;
        return j3;
    }

    public static final iw y(iw iwVar, iw iwVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        byte b2 = 8;
        boolean zBooleanValue = ((Boolean) iwVar.y(new re(b2), bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iwVar2.y(new re(b2), bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iwVar.q(iwVar2);
        }
        re reVar = new re((byte) 6);
        r50 r50Var = r50.f;
        iw iwVar3 = (iw) iwVar.y(reVar, r50Var);
        Object objY = iwVar2;
        if (zBooleanValue2) {
            objY = iwVar2.y(new re((byte) 7), r50Var);
        }
        return iwVar3.q((iw) objY);
    }

    public static final boolean z(k72 k72Var) {
        fg1 fg1Var;
        tg1 tg1Var = k72Var.c;
        n50 n50Var = (tg1Var == null || (fg1Var = tg1Var.b) == null) ? null : new n50(fg1Var.b);
        boolean z = false;
        if (n50Var != null && n50Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public x2 A(MainActivity mainActivity, Intent intent) {
        return null;
    }

    public abstract Object L(Intent intent, int i2);

    public abstract List r(String str, List list);

    public abstract Intent v(MainActivity mainActivity, Intent intent);
}
