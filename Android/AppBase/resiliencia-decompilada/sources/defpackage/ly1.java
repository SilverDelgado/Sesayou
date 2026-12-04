package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ly1 implements s80 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ nj1 g;

    public /* synthetic */ ly1(nj1 nj1Var, byte b) {
        this.f = b;
        this.g = nj1Var;
    }

    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        nj1 nj1Var = this.g;
        switch (b) {
            case 0:
                nj1Var.setValue(obj);
                break;
            default:
                nj1Var.setValue(obj);
                break;
        }
        return nc2Var;
    }
}
