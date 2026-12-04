package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qn0 extends zl {
    public final sp n;

    public qn0(gv gvVar, sp spVar) {
        super(1, gvVar);
        this.n = spVar;
    }

    @Override // defpackage.zl
    public final String B() {
        return "AwaitContinuation";
    }

    @Override // defpackage.zl
    public final Throwable t(tn0 tn0Var) {
        Throwable thC;
        Object objL = this.n.L();
        if (!(objL instanceof sn0) || (thC = ((sn0) objL).c()) == null) {
            return objL instanceof zp ? ((zp) objL).a : tn0Var.w();
        }
        return thC;
    }
}
