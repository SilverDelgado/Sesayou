package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z62 {
    public final cz1 a;
    public final cz1 b;
    public final cz1 c;
    public final cz1 d;

    public z62(cz1 cz1Var, cz1 cz1Var2, cz1 cz1Var3, cz1 cz1Var4) {
        this.a = cz1Var;
        this.b = cz1Var2;
        this.c = cz1Var3;
        this.d = cz1Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof z62)) {
            return false;
        }
        z62 z62Var = (z62) obj;
        return sm.d(this.a, z62Var.a) && sm.d(this.b, z62Var.b) && sm.d(this.c, z62Var.c) && sm.d(this.d, z62Var.d);
    }

    public final int hashCode() {
        cz1 cz1Var = this.a;
        int iHashCode = (cz1Var != null ? cz1Var.hashCode() : 0) * 31;
        cz1 cz1Var2 = this.b;
        int iHashCode2 = (iHashCode + (cz1Var2 != null ? cz1Var2.hashCode() : 0)) * 31;
        cz1 cz1Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (cz1Var3 != null ? cz1Var3.hashCode() : 0)) * 31;
        cz1 cz1Var4 = this.d;
        return iHashCode3 + (cz1Var4 != null ? cz1Var4.hashCode() : 0);
    }
}
