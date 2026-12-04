package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zx implements ml {
    public final Executor f;
    public final ml g;

    public zx(Executor executor, ml mlVar) {
        this.f = executor;
        this.g = mlVar;
    }

    @Override // defpackage.ml
    public final void b(rl rlVar) {
        this.g.b(new sk0(this, rlVar, (byte) 13, false));
    }

    @Override // defpackage.ml
    public final void cancel() {
        this.g.cancel();
    }

    @Override // defpackage.ml
    public final ml clone() {
        return new zx(this.f, this.g.clone());
    }

    @Override // defpackage.ml
    public final ed d() {
        return this.g.d();
    }

    @Override // defpackage.ml
    public final boolean k() {
        return this.g.k();
    }
}
