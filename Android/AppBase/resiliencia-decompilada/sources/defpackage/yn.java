package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class yn extends t01 {
    public final f21 a;
    public final jj0 b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final zc0 f;

    public yn(f21 f21Var, jj0 jj0Var, boolean z, boolean z2, String str, zc0 zc0Var) {
        this.a = f21Var;
        this.b = jj0Var;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = zc0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new ao(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yn.class != obj.getClass()) {
            return false;
        }
        yn ynVar = (yn) obj;
        return sm.d(this.a, ynVar.a) && sm.d(this.b, ynVar.b) && this.c == ynVar.c && this.d == ynVar.d && sm.d(this.e, ynVar.e) && this.f == ynVar.f;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        boolean z;
        boolean z2;
        nz nzVar;
        ao aoVar = (ao) o01Var;
        x90 x90Var = aoVar.B;
        f21 f21Var = aoVar.J;
        f21 f21Var2 = this.a;
        boolean z3 = true;
        if (sm.d(f21Var, f21Var2)) {
            z = false;
        } else {
            aoVar.H0();
            aoVar.J = f21Var2;
            aoVar.v = f21Var2;
            z = true;
        }
        jj0 jj0Var = aoVar.w;
        jj0 jj0Var2 = this.b;
        if (!sm.d(jj0Var, jj0Var2)) {
            aoVar.w = jj0Var2;
            z = true;
        }
        boolean z4 = aoVar.x;
        boolean z5 = this.c;
        if (z4 != z5) {
            aoVar.x = z5;
            if (z5) {
                aoVar.J();
            }
            z = true;
        }
        boolean z6 = aoVar.z;
        boolean z7 = this.d;
        if (z6 != z7) {
            if (z7) {
                aoVar.E0(x90Var);
            } else {
                aoVar.F0(x90Var);
                aoVar.H0();
            }
            za1.z(aoVar);
            aoVar.z = z7;
        }
        String str = aoVar.y;
        String str2 = this.e;
        if (!sm.d(str, str2)) {
            aoVar.y = str2;
            za1.z(aoVar);
        }
        aoVar.A = this.f;
        boolean z8 = aoVar.K;
        f21 f21Var3 = aoVar.J;
        if (z8 == (f21Var3 == null)) {
            z2 = z8;
            z3 = z;
        } else {
            z2 = f21Var3 == null;
            aoVar.K = z2;
            if (z2 || aoVar.D != null) {
                z8 = z2;
                z2 = z8;
                z3 = z;
            }
        }
        if (z3 && ((nzVar = aoVar.D) != null || !z2)) {
            if (nzVar != null) {
                aoVar.F0(nzVar);
            }
            aoVar.D = null;
            aoVar.L0();
        }
        x90Var.J0(aoVar.v);
    }

    public final int hashCode() {
        f21 f21Var = this.a;
        int iHashCode = (f21Var != null ? f21Var.hashCode() : 0) * 31;
        jj0 jj0Var = this.b;
        int iG = hz1.g(hz1.g((iHashCode + (jj0Var != null ? jj0Var.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        return this.f.hashCode() + ((iG + (str != null ? str.hashCode() : 0)) * 961);
    }
}
