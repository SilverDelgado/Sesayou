package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class as1 extends oz implements ts, t71 {
    public boolean A;
    public t6 B;
    public ms1 C;
    public nz D;
    public u6 E;
    public t6 F;
    public boolean G;
    public ns1 v;
    public ua1 w;
    public boolean x;
    public jy y;
    public f21 z;

    public final void H0() {
        nz nzVar = this.D;
        if (nzVar != null) {
            if (((o01) nzVar).f.s) {
                return;
            }
            E0(nzVar);
            return;
        }
        if (this.A) {
            u71.n(this, new v8(this, (byte) 29));
        }
        t6 t6Var = this.A ? this.F : this.B;
        if (t6Var != null) {
            oz ozVar = t6Var.i;
            if (ozVar.f.s) {
                return;
            }
            E0(ozVar);
            this.D = ozVar;
        }
    }

    public final boolean I0() {
        return (this.s ? to1.Q(this).D : mq0.f) != mq0.g || this.w == ua1.f;
    }

    @Override // defpackage.t71
    public final void J() {
        u6 u6Var = (u6) wa2.i(this, nb1.a);
        if (sm.d(u6Var, this.E)) {
            return;
        }
        this.E = u6Var;
        this.F = null;
        nz nzVar = this.D;
        if (nzVar != null) {
            F0(nzVar);
        }
        this.D = null;
        H0();
        ms1 ms1Var = this.C;
        if (ms1Var != null) {
            ns1 ns1Var = this.v;
            ua1 ua1Var = this.w;
            ms1Var.X0(this.A ? this.F : this.B, this.y, this.z, ua1Var, ns1Var, this.x, this.G);
        }
    }

    public final void J0(t6 t6Var, jy jyVar, f21 f21Var, ua1 ua1Var, ns1 ns1Var, boolean z, boolean z2) {
        boolean z3;
        this.v = ns1Var;
        this.w = ua1Var;
        boolean z4 = true;
        if (this.A != z) {
            this.A = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (sm.d(this.B, t6Var)) {
            z4 = false;
        } else {
            this.B = t6Var;
        }
        if (z3 || (z4 && !z)) {
            nz nzVar = this.D;
            if (nzVar != null) {
                F0(nzVar);
            }
            this.D = null;
            H0();
        }
        this.x = z2;
        this.y = jyVar;
        this.z = f21Var;
        boolean zI0 = I0();
        this.G = zI0;
        ms1 ms1Var = this.C;
        if (ms1Var != null) {
            ms1Var.X0(this.A ? this.F : this.B, jyVar, f21Var, ua1Var, ns1Var, z2, zI0);
        }
    }

    @Override // defpackage.nz
    public final void o0() {
        boolean zI0 = I0();
        if (this.G != zI0) {
            this.G = zI0;
            ns1 ns1Var = this.v;
            ua1 ua1Var = this.w;
            boolean z = this.A;
            J0(z ? this.F : this.B, this.y, this.z, ua1Var, ns1Var, z, this.x);
        }
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.o01
    public final void w0() {
        this.G = I0();
        H0();
        if (this.C == null) {
            ns1 ns1Var = this.v;
            ms1 ms1Var = new ms1(this.A ? this.F : this.B, this.y, this.z, this.w, ns1Var, this.x, this.G);
            E0(ms1Var);
            this.C = ms1Var;
        }
    }

    @Override // defpackage.o01
    public final void x0() {
        nz nzVar = this.D;
        if (nzVar != null) {
            F0(nzVar);
        }
    }
}
