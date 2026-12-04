package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o20 extends o01 implements aa2, jq0 {
    public o20 t;
    public o20 u;
    public long v;

    public final boolean E0() {
        o20 o20Var = this.t;
        if (o20Var != null) {
            return o20Var.E0();
        }
        o20 o20Var2 = this.u;
        if (o20Var2 != null) {
            return o20Var2.E0();
        }
        return false;
    }

    public final void F0() {
        o20 o20Var = this.u;
        if (o20Var != null) {
            o20Var.F0();
            return;
        }
        o20 o20Var2 = this.t;
        if (o20Var2 != null) {
            o20Var2.F0();
        }
    }

    public final void G0() {
        o20 o20Var = this.u;
        if (o20Var != null) {
            o20Var.G0();
        }
        o20 o20Var2 = this.t;
        if (o20Var2 != null) {
            o20Var2.G0();
        }
        this.t = null;
    }

    public final void H0(p1 p1Var) {
        aa2 aa2Var;
        o20 o20Var;
        o20 o20Var2 = this.t;
        byte b = 1;
        if (o20Var2 == null || !sm.l(o20Var2, np0.x(p1Var))) {
            if (this.f.s) {
                yl1 yl1Var = new yl1();
                qa1.o(this, new qa(yl1Var, this, p1Var, b));
                aa2Var = (aa2) yl1Var.f;
            } else {
                aa2Var = null;
            }
            o20Var = (o20) aa2Var;
        } else {
            o20Var = o20Var2;
        }
        if (o20Var != null && o20Var2 == null) {
            o20Var.F0();
            o20Var.H0(p1Var);
            o20 o20Var3 = this.u;
            if (o20Var3 != null) {
                o20Var3.G0();
            }
        } else if (o20Var == null && o20Var2 != null) {
            o20 o20Var4 = this.u;
            if (o20Var4 != null) {
                o20Var4.F0();
                o20Var4.H0(p1Var);
            }
            o20Var2.G0();
        } else if (!sm.d(o20Var, o20Var2)) {
            if (o20Var != null) {
                o20Var.F0();
                o20Var.H0(p1Var);
            }
            if (o20Var2 != null) {
                o20Var2.G0();
            }
        } else if (o20Var != null) {
            o20Var.H0(p1Var);
        } else {
            o20 o20Var5 = this.u;
            if (o20Var5 != null) {
                o20Var5.H0(p1Var);
            }
        }
        this.t = o20Var;
    }

    public final void I0() {
        o20 o20Var = this.u;
        if (o20Var != null) {
            o20Var.I0();
            return;
        }
        o20 o20Var2 = this.t;
        if (o20Var2 != null) {
            o20Var2.I0();
        }
    }

    @Override // defpackage.jq0, defpackage.fz0
    public final void c(long j) {
        this.v = j;
    }

    @Override // defpackage.aa2
    public final Object p() {
        return o3.K;
    }

    @Override // defpackage.o01
    public final void x0() {
        this.u = null;
        this.t = null;
    }
}
