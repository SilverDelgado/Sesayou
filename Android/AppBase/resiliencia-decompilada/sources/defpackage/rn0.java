package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rn0 extends pn0 {
    public final tn0 j;
    public final sn0 k;
    public final mn l;
    public final Object m;

    public rn0(tn0 tn0Var, sn0 sn0Var, mn mnVar, Object obj) {
        this.j = tn0Var;
        this.k = sn0Var;
        this.l = mnVar;
        this.m = obj;
    }

    @Override // defpackage.pn0
    public final boolean m() {
        return false;
    }

    @Override // defpackage.pn0
    public final void n(Throwable th) {
        mn mnVar = this.l;
        mn mnVarV = tn0.V(mnVar);
        tn0 tn0Var = this.j;
        sn0 sn0Var = this.k;
        Object obj = this.m;
        if (mnVarV == null || !tn0Var.e0(sn0Var, mnVarV, obj)) {
            sn0Var.f.e(new tv0(2), 2);
            mn mnVarV2 = tn0.V(mnVar);
            if (mnVarV2 == null || !tn0Var.e0(sn0Var, mnVarV2, obj)) {
                tn0Var.n(tn0Var.E(sn0Var, obj));
            }
        }
    }
}
