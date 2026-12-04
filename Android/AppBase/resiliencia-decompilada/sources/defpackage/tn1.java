package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tn1 extends pn0 {
    public final qn0 j;

    public tn1(qn0 qn0Var) {
        this.j = qn0Var;
    }

    @Override // defpackage.pn0
    public final boolean m() {
        return false;
    }

    @Override // defpackage.pn0
    public final void n(Throwable th) {
        Object objL = l().L();
        boolean z = objL instanceof zp;
        qn0 qn0Var = this.j;
        if (z) {
            qn0Var.h(oa1.a(((zp) objL).a));
        } else {
            qn0Var.h(np0.Q(objL));
        }
    }
}
