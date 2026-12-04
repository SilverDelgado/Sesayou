package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sa2 implements g40 {
    public final int a;
    public final int b;
    public final m40 c;

    public sa2(int i, int i2, m40 m40Var) {
        this.a = i;
        this.b = i2;
        this.c = m40Var;
    }

    @Override // defpackage.mb
    public final vd2 a(va2 va2Var) {
        return new ji0(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sa2) {
            sa2 sa2Var = (sa2) obj;
            if (sa2Var.a == this.a && sa2Var.b == this.b && sm.d(sa2Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.g40, defpackage.mb
    public final xd2 a(va2 va2Var) {
        return new ji0(this.a, this.b, this.c);
    }
}
