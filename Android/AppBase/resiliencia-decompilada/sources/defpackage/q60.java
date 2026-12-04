package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q60 extends s60 {
    public final zl h;
    public final /* synthetic */ u60 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q60(u60 u60Var, long j, zl zlVar) {
        super(j);
        this.i = u60Var;
        this.h = zlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.E(this.i);
    }

    @Override // defpackage.s60
    public final String toString() {
        return super.toString() + this.h;
    }
}
