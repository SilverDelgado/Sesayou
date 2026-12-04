package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y22 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final int g;

    /* JADX WARN: Multi-variable type inference failed */
    public y22(String str, String str2, boolean z, int i, String str3, int i2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = p02.J(upperCase, "INT") ? 3 : (p02.J(upperCase, "CHAR") || p02.J(upperCase, "CLOB") || p02.J(upperCase, "TEXT")) ? 2 : p02.J(upperCase, "BLOB") ? 5 : (p02.J(upperCase, "REAL") || p02.J(upperCase, "FLOA") || p02.J(upperCase, "DOUB")) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof y22) {
                boolean z = this.d > 0;
                y22 y22Var = (y22) obj;
                byte b = y22Var.f;
                if (z == (y22Var.d > 0) && sm.d(this.a, y22Var.a) && this.c == y22Var.c) {
                    String str = y22Var.e;
                    byte b2 = this.f;
                    String str2 = this.e;
                    if ((b2 != 1 || b != 2 || str2 == null || oa1.b(str2, str)) && ((b2 != 2 || b != 1 || str == null || oa1.b(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : oa1.b(str2, str))) && this.g == y22Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return q02.w(q02.y(sb.toString()));
    }
}
