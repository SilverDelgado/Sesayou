package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pn1 extends vg {
    public pn1(gv gvVar) {
        super(gvVar);
        if (gvVar == null || gvVar.f() == r50.f) {
            return;
        }
        dk.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.gv
    public final iw f() {
        return r50.f;
    }
}
