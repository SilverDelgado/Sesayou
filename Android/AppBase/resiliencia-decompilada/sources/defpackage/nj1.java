package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nj1 implements d31, rw {
    public final /* synthetic */ d31 f;
    public final iw g;

    public nj1(d31 d31Var, iw iwVar) {
        this.f = d31Var;
        this.g = iwVar;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return this.f.getValue();
    }

    @Override // defpackage.rw
    public final iw k() {
        return this.g;
    }

    @Override // defpackage.d31
    public final void setValue(Object obj) {
        this.f.setValue(obj);
    }
}
