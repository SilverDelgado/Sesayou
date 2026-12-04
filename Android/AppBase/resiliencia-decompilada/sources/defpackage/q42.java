package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q42 extends oz implements ts, b42 {
    public final h00 A = jy1.b(new ht1(this, 6));
    public rl1 B = rl1.e;
    public c81 v;
    public t52 w;
    public u52 x;
    public lv y;
    public pz1 z;

    public q42(c81 c81Var, t52 t52Var, u52 u52Var, lv lvVar) {
        this.v = c81Var;
        this.w = t52Var;
        this.x = u52Var;
        this.y = lvVar;
    }

    @Override // defpackage.b42
    public final long h(lq0 lq0Var) {
        return m(lq0Var).d();
    }

    @Override // defpackage.b42
    public final rl1 m(lq0 lq0Var) {
        if (!this.s) {
            return this.B;
        }
        rl1 rl1Var = (rl1) this.y.k(lq0Var);
        if (rl1Var == null) {
            return this.B;
        }
        this.B = rl1Var;
        return rl1Var;
    }

    @Override // defpackage.b42
    public final a42 n0() {
        return (a42) this.A.getValue();
    }

    @Override // defpackage.o01
    public final void w0() {
        c81 c81Var = this.v;
        c81Var.h = r82.h;
        c81Var.g = this;
    }

    @Override // defpackage.o01
    public final void x0() {
        c81 c81Var = this.v;
        c81Var.h = r82.g;
        c81Var.g = null;
    }
}
