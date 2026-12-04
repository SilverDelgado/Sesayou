package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class al implements od0 {
    public final /* synthetic */ long f;
    public final /* synthetic */ ac1 g;
    public final /* synthetic */ uq h;

    public al(long j, ac1 ac1Var, uq uqVar) {
        this.f = j;
        this.g = ac1Var;
        this.h = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        byte b = 0;
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            ra1.a(this.f, ((jb2) he0Var.j(lb2.a)).m, tm0.R(417635459, new zk(this.g, this.h, b), he0Var), he0Var, 384);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
