package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public ii0(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(p02.M(str, ':', length, 4) + 1, p02.M(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iM = p02.M(str, '/', length, 4);
        return str.substring(iM, cd2.e(iM, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iM = p02.M(str, '/', length, 4);
        int iE = cd2.e(iM, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM < iE) {
            int i = iM + 1;
            int iF = cd2.f(str, '/', i, iE);
            arrayList.add(str.substring(i, iF));
            iM = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iM = p02.M(str, '?', 0, 6) + 1;
        return str.substring(iM, cd2.f(str, '#', iM, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, cd2.e(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ii0) && ((ii0) obj).i.equals(this.i);
    }

    public final String f() {
        hi0 hi0Var;
        try {
            hi0Var = new hi0();
            hi0Var.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            hi0Var = null;
        }
        hi0Var.getClass();
        hi0Var.b = wg.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        hi0Var.c = wg.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return hi0Var.a().i;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        hi0 hi0Var = new hi0();
        String str = this.a;
        hi0Var.a = str;
        hi0Var.b = e();
        hi0Var.c = a();
        hi0Var.d = this.d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        hi0Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = hi0Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        hi0Var.g = strD != null ? wg.m(wg.a(strD, 0, 0, " \"'<>#", 211)) : null;
        if (this.h == null) {
            strSubstring = null;
        } else {
            String str2 = this.i;
            strSubstring = str2.substring(p02.M(str2, '#', 0, 6) + 1);
        }
        hi0Var.h = strSubstring;
        String str3 = hi0Var.d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        hi0Var.d = strReplaceAll;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, wg.a((String) arrayList.get(i3), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = hi0Var.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? wg.a(str4, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str5 = hi0Var.h;
        hi0Var.h = str5 != null ? wg.a(str5, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String string = hi0Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
