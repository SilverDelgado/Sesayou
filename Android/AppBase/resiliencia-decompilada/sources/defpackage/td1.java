package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class td1 implements gt {
    public final lp1 f;
    public final String g;
    public final od0 h;
    public final u22 i = new u22(new v8(this, (byte) 23));

    public td1(lp1 lp1Var, String str, od0 od0Var) {
        this.f = lp1Var;
        this.g = str;
        this.h = od0Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        u22 u22Var = this.i;
        if (u22Var.g != v01.B) {
            ((kp1) u22Var.getValue()).close();
        }
    }

    @Override // defpackage.gt
    public final Object s(boolean z, od0 od0Var, hv hvVar) {
        sd1 sd1Var = (sd1) hvVar.f().u(sd1.g);
        gv gvVar = null;
        rd1 rd1Var = sd1Var != null ? sd1Var.f : null;
        if (rd1Var != null) {
            return od0Var.g(rd1Var, hvVar);
        }
        rd1 rd1Var2 = new rd1(this.h, (kp1) this.i.getValue());
        return wi2.G(new sd1(rd1Var2), new i(od0Var, rd1Var2, gvVar, (byte) 17), hvVar);
    }
}
