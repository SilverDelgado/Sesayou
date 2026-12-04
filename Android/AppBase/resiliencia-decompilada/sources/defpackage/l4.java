package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l4 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ zc0 g;

    public /* synthetic */ l4(zc0 zc0Var, byte b) {
        this.f = b;
        this.g = zc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        zc0 zc0Var = this.g;
        switch (b) {
            case 0:
                zc0Var.a();
                break;
            case 1:
                zc0Var.a();
                break;
            case 2:
                zc0Var.a();
                break;
            default:
                zc0Var.a();
                break;
        }
    }
}
