package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hi1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final short f;

    public hi1(boolean z, gt1 gt1Var, boolean z2, int i) {
        k40 k40Var = r8.a;
        int i2 = !z ? 262152 : 262144;
        i2 = gt1Var == gt1.g ? i2 | 8192 : i2;
        i2 = z2 ? i2 : i2 | 512;
        boolean z3 = gt1Var == gt1.f;
        this.a = i2;
        this.b = z3;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = (short) 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi1)) {
            return false;
        }
        hi1 hi1Var = (hi1) obj;
        return this.a == hi1Var.a && this.b == hi1Var.b && this.c == hi1Var.c && this.d == hi1Var.d && this.e == hi1Var.e && this.f == hi1Var.f;
    }

    public final int hashCode() {
        return (hz1.g(hz1.g(hz1.g(hz1.g(hz1.g(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }
}
