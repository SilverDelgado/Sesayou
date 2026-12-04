package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class wg implements hw {
    public final /* synthetic */ byte f;

    public /* synthetic */ wg(byte b) {
        this.f = b;
    }

    public static String a(String str, int i, int i2, String str2, int i3) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || p02.I(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !j(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                ek ekVar = new ek();
                ekVar.b0(i4, iCharCount, str);
                ek ekVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            ekVar.c0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z4) || p02.I(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !j(iCharCount, length, str)))))) {
                            if (ekVar2 == null) {
                                ekVar2 = new ek();
                            }
                            ekVar2.d0(iCodePointAt2);
                            while (!ekVar2.v()) {
                                byte b = ekVar2.readByte();
                                ekVar.W(37);
                                char[] cArr = ii0.k;
                                ekVar.W(cArr[((b & 255) >> 4) & 15]);
                                ekVar.W(cArr[b & 15]);
                            }
                        } else {
                            ekVar.d0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return ekVar.F();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static el e(String str) {
        if (str.length() % 2 != 0) {
            dk.e("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (p5.u(str.charAt(i2 + 1)) + (p5.u(str.charAt(i2)) << 4));
        }
        return new el(bArr);
    }

    public static el f(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(in.a);
        bytes.getClass();
        el elVar = new el(bytes);
        elVar.h = str;
        return elVar;
    }

    public static qn i(String str) {
        qn qnVar = new qn(str);
        qn.d.put(str, qnVar);
        return qnVar;
    }

    public static boolean j(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && cd2.m(str.charAt(i + 1)) != -1 && cd2.m(str.charAt(i3)) != -1;
    }

    public static String l(String str, int i, int i2, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                ek ekVar = new ek();
                ekVar.b0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iM = cd2.m(str.charAt(iCharCount + 1));
                        int iM2 = cd2.m(str.charAt(i4));
                        if (iM == -1 || iM2 == -1) {
                            ekVar.d0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            ekVar.W((iM << 4) + iM2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        ekVar.W(32);
                        iCharCount++;
                    } else {
                        ekVar.d0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return ekVar.F();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iM = p02.M(str, '&', i, 4);
            if (iM == -1) {
                iM = str.length();
            }
            int iM2 = p02.M(str, '=', i, 4);
            if (iM2 == -1 || iM2 > iM) {
                arrayList.add(str.substring(i, iM));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iM2));
                arrayList.add(str.substring(iM2 + 1, iM));
            }
            i = iM + 1;
        }
        return arrayList;
    }

    public long b(long j, long j2) {
        float fW = qk.w(j, j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fW)) << 32) | (((long) Float.floatToRawIntBits(fW)) & 4294967295L);
        int i = hr1.a;
        return jFloatToRawIntBits;
    }

    public List c(Executor executor) {
        return Collections.singletonList(new ay(executor));
    }

    public List d() {
        return Collections.EMPTY_LIST;
    }

    public synchronized qn g(String str) {
        qn qnVar;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = qn.d;
            qnVar = (qn) linkedHashMap.get(str);
            if (qnVar == null) {
                if (str.startsWith("TLS_")) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = str.startsWith("SSL_") ? "TLS_".concat(str.substring(4)) : str;
                }
                qnVar = (qn) linkedHashMap.get(strConcat);
                if (qnVar == null) {
                    qnVar = new qn(str);
                }
                linkedHashMap.put(str, qnVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return qnVar;
    }

    public Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ad, code lost:
    
        if (defpackage.jp0.a(defpackage.to1.e(r9.getKeyCode()), defpackage.jp0.o) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0286, code lost:
    
        if (defpackage.jp0.a(r8, defpackage.jp0.x) != false) goto L115;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.kp0 k(android.view.KeyEvent r9) {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg.k(android.view.KeyEvent):kp0");
    }

    public String toString() {
        switch (this.f) {
            case 6:
                return "Empty";
            case 7:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }
}
