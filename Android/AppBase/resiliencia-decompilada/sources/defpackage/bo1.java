package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bo1 implements d20 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ fo1 g;

    public /* synthetic */ bo1(fo1 fo1Var, byte b) {
        this.f = b;
        this.g = fo1Var;
    }

    @Override // defpackage.d20
    public final double c(double d) {
        byte b = this.f;
        fo1 fo1Var = this.g;
        switch (b) {
            case 0:
                return za1.k(fo1Var.k.c(d), fo1Var.e, fo1Var.f);
            default:
                return fo1Var.n.c(za1.k(d, fo1Var.e, fo1Var.f));
        }
    }
}
