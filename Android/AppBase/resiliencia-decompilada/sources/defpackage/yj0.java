package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yj0 implements wz1 {
    public Float f;
    public Float g;
    public final jd1 h;
    public n32 i;
    public boolean j;
    public boolean k;
    public long l;
    public final /* synthetic */ ak0 m;

    public yj0(ak0 ak0Var, Float f, Float f2, xj0 xj0Var) {
        this.m = ak0Var;
        this.f = f;
        this.g = f2;
        this.h = u71.m(f);
        this.i = new n32(xj0Var, d91.s, this.f, this.g, null);
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return this.h.getValue();
    }
}
