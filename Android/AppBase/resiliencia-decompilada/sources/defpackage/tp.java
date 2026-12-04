package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tp implements rl {
    public final /* synthetic */ byte f;
    public final vp g;

    public /* synthetic */ tp(vp vpVar, byte b) {
        this.f = b;
        this.g = vpVar;
    }

    @Override // defpackage.rl
    public final void b(ml mlVar, mn1 mn1Var) {
        byte b = this.f;
        vp vpVar = this.g;
        switch (b) {
            case 0:
                if (!mn1Var.a.d()) {
                    vpVar.completeExceptionally(new ci0(mn1Var));
                } else {
                    vpVar.complete(mn1Var.b);
                }
                break;
            default:
                vpVar.complete(mn1Var);
                break;
        }
    }

    @Override // defpackage.rl
    public final void e(ml mlVar, Throwable th) {
        byte b = this.f;
        vp vpVar = this.g;
        switch (b) {
            case 0:
                vpVar.completeExceptionally(th);
                break;
            default:
                vpVar.completeExceptionally(th);
                break;
        }
    }
}
