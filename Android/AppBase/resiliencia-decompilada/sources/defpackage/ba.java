package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ba implements Choreographer.FrameCallback {
    public final /* synthetic */ zl f;
    public final /* synthetic */ kd0 g;

    public ba(zl zlVar, ca caVar, kd0 kd0Var) {
        this.f = zlVar;
        this.g = kd0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object rn1Var;
        try {
            rn1Var = this.g.k(Long.valueOf(j));
        } catch (Throwable th) {
            rn1Var = new rn1(th);
        }
        this.f.h(rn1Var);
    }
}
