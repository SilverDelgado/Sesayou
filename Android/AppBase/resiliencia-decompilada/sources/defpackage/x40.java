package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x40 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public x40(int i, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) obj;
        return this.a == x40Var.a && sm.d(this.b, x40Var.b) && sm.d(this.c, x40Var.c) && sm.d(this.d, x40Var.d) && sm.d(this.e, x40Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + hz1.f(hz1.f(hz1.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ElementoEntidad(id=");
        sb.append(this.a);
        sb.append(", titulo=");
        sb.append(this.b);
        sb.append(", contenido=");
        sb.append(this.c);
        sb.append(", fecha=");
        sb.append(this.d);
        sb.append(", propietario=");
        return hz1.p(sb, this.e, ")");
    }
}
