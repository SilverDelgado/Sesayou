package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a12 extends oz implements ih1, d90, q90 {
    public zc0 v;
    public boolean w;
    public final t22 x;

    public a12(zc0 zc0Var) {
        this.v = zc0Var;
        s6 s6Var = new s6(this, (byte) 3);
        xg1 xg1Var = o22.a;
        t22 t22Var = new t22(null, null, s6Var);
        E0(t22Var);
        this.x = t22Var;
    }

    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        this.x.H(xg1Var, yg1Var, j);
    }

    @Override // defpackage.d90
    public final void U(s90 s90Var) {
        this.w = s90Var.a();
    }

    @Override // defpackage.ih1
    public final void f0() {
        this.x.f0();
    }

    @Override // defpackage.ih1
    public final long r() {
        l20 l20Var = d91.r;
        yz yzVar = to1.Q(this).C;
        l20Var.getClass();
        int i = y82.b;
        return dw1.s(yzVar.P(10.0f), yzVar.P(40.0f), yzVar.P(10.0f), yzVar.P(40.0f));
    }
}
