package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mz1 implements gv, tw {
    public final gv f;
    public final iw g;

    public mz1(gv gvVar, iw iwVar) {
        this.f = gvVar;
        this.g = iwVar;
    }

    @Override // defpackage.tw
    public final tw e() {
        gv gvVar = this.f;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.g;
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        this.f.h(obj);
    }
}
