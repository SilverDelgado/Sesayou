package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tg extends o01 implements v30, t71, ru1 {
    public long t;
    public jw1 u;
    public long v;
    public mq0 w;
    public za1 x;
    public jw1 y;
    public za1 z;

    @Override // defpackage.t71
    public final void J() {
        this.v = 9205357640488583168L;
        this.w = null;
        this.x = null;
        this.y = null;
        d91.B(this);
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        fr0 fr0Var2;
        za1 za1Var;
        hm hmVar = fr0Var.f;
        if (this.u != sm.j) {
            fr0Var2 = fr0Var;
            if (hx1.a(hmVar.d(), this.v) && fr0Var2.getLayoutDirection() == this.w && sm.d(this.y, this.u)) {
                za1Var = this.x;
                za1Var.getClass();
            } else {
                u71.n(this, new k9((Object) this, (Object) fr0Var2, (byte) 2));
                za1Var = this.z;
                this.z = null;
            }
            this.x = za1Var;
            this.v = hmVar.d();
            this.w = fr0Var2.getLayoutDirection();
            this.y = this.u;
            za1Var.getClass();
            if (!yb2.a(this.t, vo.g)) {
                ab1.g(fr0Var2, za1Var, this.t);
            }
        } else if (yb2.a(this.t, vo.g)) {
            fr0Var2 = fr0Var;
        } else {
            fr0Var2 = fr0Var;
            w30.E(fr0Var2, this.t, 0L, 126);
        }
        fr0Var2.a();
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        zu1.c(bv1Var, this.u);
    }

    @Override // defpackage.ru1
    public final boolean i() {
        return false;
    }
}
