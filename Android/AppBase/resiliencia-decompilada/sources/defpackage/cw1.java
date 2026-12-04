package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cw1 implements r40 {
    public final int a;
    public final int b;

    public cw1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.r40
    public final void a(s40 s40Var) {
        int iM = za1.m(this.a, 0, s40Var.a.c());
        int iM2 = za1.m(this.b, 0, s40Var.a.c());
        if (iM < iM2) {
            s40Var.f(iM, iM2);
        } else {
            s40Var.f(iM2, iM);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw1)) {
            return false;
        }
        cw1 cw1Var = (cw1) obj;
        return this.a == cw1Var.a && this.b == cw1Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return hz1.o(sb, this.b, ')');
    }
}
