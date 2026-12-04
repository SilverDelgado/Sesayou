package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p8 extends fq0 implements od0 {
    public final /* synthetic */ gi1 g;
    public final /* synthetic */ zc0 h;
    public final /* synthetic */ hi1 i;
    public final /* synthetic */ uq j;
    public final /* synthetic */ int k;
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p8(gi1 gi1Var, zc0 zc0Var, hi1 hi1Var, uq uqVar, int i, int i2) {
        super(2);
        this.g = gi1Var;
        this.h = zc0Var;
        this.i = hi1Var;
        this.j = uqVar;
        this.k = i;
        this.l = i2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        r8.a(this.g, this.h, this.i, this.j, (he0) obj, ib1.v(this.k | 1), this.l);
        return nc2.a;
    }
}
