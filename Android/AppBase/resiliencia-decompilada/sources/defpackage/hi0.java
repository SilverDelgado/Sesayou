package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hi0 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public hi0() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final ii0 a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            dk.t("scheme == null");
            return null;
        }
        String strL = wg.l(this.b, 0, 0, 7);
        String strL2 = wg.l(this.c, 0, 0, 7);
        String str2 = this.d;
        if (str2 == null) {
            dk.t("host == null");
            return null;
        }
        int iB = b();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(po.X(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(wg.l((String) obj, 0, 0, 7));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(po.X(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? wg.l(str3, 0, 0, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new ii0(str, strL, strL2, str2, iB, arrayList3, arrayList, str4 != null ? wg.l(str4, 0, 0, 7) : null, toString());
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    public final void c(ii0 ii0Var, String str) {
        int i;
        int i2;
        int i3;
        int iE;
        int i4;
        char cCharAt;
        str.getClass();
        byte[] bArr = cd2.a;
        int length = str.length();
        str.getClass();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\f' && cCharAt2 != '\r' && cCharAt2 != ' ') {
                length = i5;
                break;
            }
        }
        int length2 = str.length();
        str.getClass();
        int i6 = 1;
        int i7 = length2 - 1;
        if (length > i7) {
            i = length;
            break;
        }
        while (true) {
            char cCharAt3 = str.charAt(i7);
            if (cCharAt3 != '\t' && cCharAt3 != '\n' && cCharAt3 != '\f' && cCharAt3 != '\r' && cCharAt3 != ' ') {
                i = i7 + 1;
                break;
            } else {
                if (i7 == length) {
                    i = length;
                    break;
                }
                i7--;
            }
        }
        byte b = -1;
        if (i - length < 2) {
            i2 = -1;
            break;
        }
        char cCharAt4 = str.charAt(length);
        if ((sm.j(cCharAt4, 97) < 0 || sm.j(cCharAt4, 122) > 0) && (sm.j(cCharAt4, 65) < 0 || sm.j(cCharAt4, 90) > 0)) {
            i2 = -1;
            break;
        }
        i2 = length + 1;
        while (true) {
            if (i2 < i) {
                char cCharAt5 = str.charAt(i2);
                if (('a' > cCharAt5 || cCharAt5 >= '{') && (('A' > cCharAt5 || cCharAt5 >= '[') && !(('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 == '+' || cCharAt5 == '-' || cCharAt5 == '.'))) {
                    if (cCharAt5 != ':') {
                        break;
                    } else {
                        break;
                    }
                }
                i2++;
            }
            i2 = -1;
            break;
        }
        if (i2 == -1) {
            if (ii0Var == null) {
                dk.i("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? p02.V(str, 6).concat("...") : str));
                return;
            }
            this.a = ii0Var.a;
        } else if (w02.E(str, "https:", length, true)) {
            this.a = "https";
            length += 6;
        } else {
            if (!w02.E(str, "http:", length, true)) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i2) + '\'');
            }
            this.a = "http";
            length += 5;
        }
        int i8 = length;
        int i9 = 0;
        while (true) {
            i3 = i6;
            if (i8 >= i || !((cCharAt = str.charAt(i8)) == '\\' || cCharAt == '/')) {
                break;
            }
            i9++;
            i8++;
            i6 = i3;
        }
        ArrayList arrayList = this.f;
        byte b2 = 35;
        if (i9 >= 2 || ii0Var == null || !sm.d(ii0Var.a, this.a)) {
            int i10 = length + i9;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                iE = cd2.e(i10, i, str, "@/\\?#");
                byte bCharAt = iE != i ? str.charAt(iE) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i11 == 0) {
                        int iF = cd2.f(str, ':', i10, iE);
                        String strA = wg.a(str, i10, iF, " \"':;<=>@[]^`{}|/\\?#", 240);
                        if (i12 != 0) {
                            strA = hz1.p(new StringBuilder(this.b), "%40", strA);
                        }
                        this.b = strA;
                        if (iF != iE) {
                            this.c = wg.a(str, iF + 1, iE, " \"':;<=>@[]^`{}|/\\?#", 240);
                            i11 = i3;
                        }
                        i12 = i3;
                    } else {
                        this.c += "%40" + wg.a(str, i10, iE, " \"':;<=>@[]^`{}|/\\?#", 240);
                    }
                    i10 = iE + 1;
                    b = -1;
                    b2 = 35;
                }
            }
            int i13 = i10;
            while (true) {
                if (i13 >= iE) {
                    i13 = iE;
                    break;
                }
                char cCharAt6 = str.charAt(i13);
                if (cCharAt6 != '[') {
                    if (cCharAt6 == ':') {
                        break;
                    }
                } else {
                    do {
                        i13++;
                        if (i13 >= iE) {
                            break;
                        }
                    } while (str.charAt(i13) != ']');
                }
                i13++;
            }
            int i14 = i13 + 1;
            if (i14 < iE) {
                this.d = to1.U(wg.l(str, i10, i13, 4));
                try {
                    i4 = Integer.parseInt(wg.a(str, i14, iE, "", 248));
                    if (i3 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i4;
                if (i4 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i14, iE) + '\"').toString());
                }
            } else {
                this.d = to1.U(wg.l(str, i10, i13, 4));
                String str2 = this.a;
                str2.getClass();
                this.e = str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1;
            }
            if (this.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i10, i13) + '\"').toString());
            }
            length = iE;
        } else {
            this.b = ii0Var.e();
            this.c = ii0Var.a();
            this.d = ii0Var.d;
            this.e = ii0Var.e;
            arrayList.clear();
            arrayList.addAll(ii0Var.c());
            if (length == i || str.charAt(length) == '#') {
                String strD = ii0Var.d();
                this.g = strD != null ? wg.m(wg.a(strD, 0, 0, " \"'<>#", 211)) : null;
            }
        }
        int iE2 = cd2.e(length, i, str, "?#");
        if (length != iE2) {
            char cCharAt7 = str.charAt(length);
            if (cCharAt7 == '/' || cCharAt7 == '\\') {
                arrayList.clear();
                arrayList.add("");
                length++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (length < iE2) {
                int iE3 = cd2.e(length, iE2, str, "/\\");
                boolean z = iE3 < iE2;
                String strA2 = wg.a(str, length, iE3, " \"<>^`{}|/\\?#", 240);
                if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                    if (!strA2.equals("..") && !strA2.equalsIgnoreCase("%2e.") && !strA2.equalsIgnoreCase(".%2e") && !strA2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strA2);
                        } else {
                            arrayList.add(strA2);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                length = z ? iE3 + 1 : iE3;
            }
        }
        if (iE2 < i && str.charAt(iE2) == '?') {
            int iF2 = cd2.f(str, '#', iE2, i);
            this.g = wg.m(wg.a(str, iE2 + 1, iF2, " \"'<>#", 208));
            iE2 = iF2;
        }
        if (iE2 >= i || str.charAt(iE2) != '#') {
            return;
        }
        this.h = wg.a(str, iE2 + 1, i, "", 176);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (p02.I(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iB = b();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iB != i) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            yl0 yl0VarJ = za1.J(za1.L(0, arrayList2.size()), 2);
            int i3 = yl0VarJ.f;
            int i4 = yl0VarJ.g;
            int i5 = yl0VarJ.h;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
