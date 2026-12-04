package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g12 extends fq0 implements od0 {
    public final /* synthetic */ j12 g;
    public final /* synthetic */ p01 h;
    public final /* synthetic */ od0 i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g12(j12 j12Var, p01 p01Var, od0 od0Var, int i) {
        super(2);
        this.g = j12Var;
        this.h = p01Var;
        this.i = od0Var;
        this.j = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iV = ib1.v(this.j | 1);
        to1.g(this.g, this.h, this.i, (he0) obj, iV);
        return nc2.a;
    }
}
