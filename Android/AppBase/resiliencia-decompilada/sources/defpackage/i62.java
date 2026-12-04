package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i62 {
    public final xb a;
    public final long b;
    public final d72 c;

    public i62(xb xbVar, long j, d72 d72Var) {
        d72 d72Var2;
        this.a = xbVar;
        this.b = qa1.e(xbVar.g.length(), j);
        if (d72Var != null) {
            d72Var2 = new d72(qa1.e(xbVar.g.length(), d72Var.a));
        } else {
            d72Var2 = null;
        }
        this.c = d72Var2;
    }

    public static i62 a(i62 i62Var, xb xbVar, long j, int i) {
        if ((i & 1) != 0) {
            xbVar = i62Var.a;
        }
        if ((i & 2) != 0) {
            j = i62Var.b;
        }
        d72 d72Var = (i & 4) != 0 ? i62Var.c : null;
        i62Var.getClass();
        return new i62(xbVar, j, d72Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i62)) {
            return false;
        }
        i62 i62Var = (i62) obj;
        return d72.b(this.b, i62Var.b) && sm.d(this.c, i62Var.c) && sm.d(this.a, i62Var.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = d72.c;
        int iD = hz1.d(iHashCode, 31, this.b);
        d72 d72Var = this.c;
        return iD + (d72Var != null ? Long.hashCode(d72Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) d72.h(this.b)) + ", composition=" + this.c + ')';
    }

    public i62(String str, long j, int i) {
        this(new xb((i & 1) != 0 ? "" : str), (i & 2) != 0 ? d72.b : j, (d72) null);
    }
}
