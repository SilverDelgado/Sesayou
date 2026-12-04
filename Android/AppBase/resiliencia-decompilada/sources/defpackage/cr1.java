package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cr1 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ uq g;
    public final /* synthetic */ uq h;
    public final /* synthetic */ od0 i;
    public final /* synthetic */ od0 j;
    public final /* synthetic */ h31 k;
    public final /* synthetic */ od0 l;

    /* JADX WARN: Multi-variable type inference failed */
    public cr1(int i, uq uqVar, uq uqVar2, od0 od0Var, od0 od0Var2, h31 h31Var, od0 od0Var3) {
        this.f = i;
        this.g = uqVar;
        this.h = uqVar2;
        this.i = od0Var;
        this.j = od0Var2;
        this.k = h31Var;
        this.l = od0Var3;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            za1.c(this.f, this.g, this.h, this.i, this.j, this.k, this.l, he0Var, 0);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
