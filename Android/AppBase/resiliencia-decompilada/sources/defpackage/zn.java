package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zn implements pd0 {
    public final /* synthetic */ jj0 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ zc0 h;

    public zn(jj0 jj0Var, boolean z, zc0 zc0Var) {
        this.f = jj0Var;
        this.g = z;
        this.h = zc0Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        he0 he0Var = (he0) obj2;
        ((Number) obj3).intValue();
        he0Var.W(-1525724089);
        Object objL = he0Var.L();
        if (objL == fs.a) {
            objL = new f21();
            he0Var.g0(objL);
        }
        f21 f21Var = (f21) objL;
        k40 k40Var = gj0.a;
        p01 p01VarC = new hj0(f21Var, this.f).c(new yn(f21Var, null, false, this.g, null, this.h));
        he0Var.p(false);
        return p01VarC;
    }
}
