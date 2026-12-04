package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class zr1 extends t01 {
    public final ns1 a;
    public final ua1 b;
    public final boolean c;
    public final jy d;
    public final f21 e;
    public final boolean f;
    public final t6 g;

    public zr1(t6 t6Var, jy jyVar, f21 f21Var, ua1 ua1Var, ns1 ns1Var, boolean z, boolean z2) {
        this.a = ns1Var;
        this.b = ua1Var;
        this.c = z;
        this.d = jyVar;
        this.e = f21Var;
        this.f = z2;
        this.g = t6Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        as1 as1Var = new as1();
        as1Var.v = this.a;
        as1Var.w = this.b;
        as1Var.x = this.c;
        as1Var.y = this.d;
        as1Var.z = this.e;
        as1Var.A = this.f;
        as1Var.B = this.g;
        return as1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zr1.class != obj.getClass()) {
            return false;
        }
        zr1 zr1Var = (zr1) obj;
        return this.a.equals(zr1Var.a) && this.b == zr1Var.b && this.c == zr1Var.c && sm.d(this.d, zr1Var.d) && sm.d(this.e, zr1Var.e) && this.f == zr1Var.f && sm.d(this.g, zr1Var.g);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((as1) o01Var).J0(this.g, this.d, this.e, this.b, this.a, this.f, this.c);
    }

    public final int hashCode() {
        int iG = hz1.g(hz1.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, false);
        jy jyVar = this.d;
        int iHashCode = (iG + (jyVar != null ? jyVar.hashCode() : 0)) * 31;
        f21 f21Var = this.e;
        int iG2 = hz1.g((iHashCode + (f21Var != null ? f21Var.hashCode() : 0)) * 961, 31, this.f);
        t6 t6Var = this.g;
        return iG2 + (t6Var != null ? t6Var.hashCode() : 0);
    }
}
