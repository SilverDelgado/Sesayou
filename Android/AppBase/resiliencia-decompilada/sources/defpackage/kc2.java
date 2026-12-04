package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kc2 extends lr1 {
    public final ThreadLocal j;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public kc2(gv gvVar, iw iwVar) {
        em emVar = em.i;
        super(gvVar, iwVar.u(emVar) == null ? iwVar.q(emVar) : iwVar);
        this.j = new ThreadLocal();
        if (gvVar.f().u(o3.F) instanceof kw) {
            return;
        }
        Object objP = sm.P(iwVar, null);
        sm.G(iwVar, objP);
        j0(iwVar, objP);
    }

    public final boolean i0() {
        boolean z = this.threadLocalIsSet && this.j.get() == null;
        this.j.remove();
        return !z;
    }

    public final void j0(iw iwVar, Object obj) {
        this.threadLocalIsSet = true;
        this.j.set(new ic1(iwVar, obj));
    }

    @Override // defpackage.lr1, defpackage.tn0
    public final void o(Object obj) {
        if (this.threadLocalIsSet) {
            ic1 ic1Var = (ic1) this.j.get();
            if (ic1Var != null) {
                sm.G((iw) ic1Var.f, ic1Var.g);
            }
            this.j.remove();
        }
        Object objM0 = tx.m0(obj);
        gv gvVar = this.i;
        iw iwVarF = gvVar.f();
        Object objP = sm.P(iwVarF, null);
        kc2 kc2VarX = objP != sm.l ? to1.X(gvVar, iwVarF, objP) : null;
        try {
            this.i.h(objM0);
        } finally {
            if (kc2VarX == null || kc2VarX.i0()) {
                sm.G(iwVarF, objP);
            }
        }
    }
}
