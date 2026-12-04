package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class lr1 extends w implements tw {
    public final gv i;

    public lr1(gv gvVar, iw iwVar) {
        super(iwVar, true);
        this.i = gvVar;
    }

    @Override // defpackage.tn0
    public final boolean R() {
        return true;
    }

    @Override // defpackage.tw
    public final tw e() {
        gv gvVar = this.i;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    @Override // defpackage.tn0
    public void n(Object obj) {
        wa2.B(p5.E(this.i), tx.m0(obj));
    }

    @Override // defpackage.tn0
    public void o(Object obj) {
        this.i.h(tx.m0(obj));
    }
}
