package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p02 extends w02 {
    public static boolean I(CharSequence charSequence, char c) {
        charSequence.getClass();
        return M(charSequence, c, 0, 2) >= 0;
    }

    public static boolean J(CharSequence charSequence, String str) {
        charSequence.getClass();
        return N(charSequence, str, 0, 2) >= 0;
    }

    public static boolean K(CharSequence charSequence, String str) {
        return charSequence instanceof String ? ((String) charSequence).endsWith(str) : R(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static final int L(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        int i2 = i < 0 ? 0 : i;
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        am0 am0Var = new am0(i2, length, 1);
        boolean z2 = charSequence instanceof String;
        int i3 = am0Var.h;
        int i4 = am0Var.g;
        if (!z2) {
            if ((i3 <= 0 || i2 > i4) && (i3 >= 0 || i4 > i2)) {
                return -1;
            }
            int i5 = i2;
            while (!R(str, 0, charSequence, i5, str.length(), z)) {
                if (i5 == i4) {
                    return -1;
                }
                i5 += i3;
            }
            return i5;
        }
        if ((i3 <= 0 || i2 > i4) && (i3 >= 0 || i4 > i2)) {
            return -1;
        }
        int i6 = i2;
        while (true) {
            String str2 = (String) charSequence;
            int length3 = str.length();
            if (!z ? str.regionMatches(0, str2, i6, length3) : str.regionMatches(z, 0, str2, i6, length3)) {
                return i6;
            }
            if (i6 == i4) {
                return -1;
            }
            i6 += i3;
        }
    }

    public static int M(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c, i);
        }
        char[] cArr = {c};
        charSequence.getClass();
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kf.n0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i <= length) {
            while (true) {
                char cCharAt = charSequence.charAt(i);
                for (char c2 : cArr) {
                    if (yi.p(c2, cCharAt, false)) {
                        return i;
                    }
                }
                if (i != length) {
                    i++;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int N(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return L(charSequence, str, i, false);
    }

    public static boolean O(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!yi.H(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int P(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = charSequence.length() - 1;
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(kf.n0(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (yi.p(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static List Q(CharSequence charSequence) {
        kv0 kv0Var = new kv0(charSequence);
        if (!kv0Var.hasNext()) {
            return t50.f;
        }
        Object next = kv0Var.next();
        if (!kv0Var.hasNext()) {
            return d91.C(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (kv0Var.hasNext()) {
            arrayList.add(kv0Var.next());
        }
        return arrayList;
    }

    public static final boolean R(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence2.getClass();
        if (i2 >= 0 && i >= 0 && i <= charSequence.length() - i3 && i2 <= charSequence2.length() - i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (yi.p(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String S(String str, String str2, String str3) {
        int iN = N(str, str2, 0, 6);
        return iN == -1 ? str3 : str.substring(str2.length() + iN, str.length());
    }

    public static String T(String str) {
        str.getClass();
        str.getClass();
        int iP = P(str, '/', 0, 6);
        return iP == -1 ? str : str.substring(iP + 1, str.length());
    }

    public static String U(String str, String str2) {
        int iN = N(str, str2, 0, 6);
        return iN == -1 ? str : str.substring(0, iN);
    }

    public static String V(String str, int i) {
        str.getClass();
        if (i < 0) {
            dk.e(hz1.j(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence W(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zH = yi.H(str.charAt(!z ? i : length));
            if (z) {
                if (!zH) {
                    break;
                }
                length--;
            } else if (zH) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }
}
