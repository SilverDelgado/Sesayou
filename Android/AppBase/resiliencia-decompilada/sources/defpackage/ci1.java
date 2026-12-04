package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 extends fq0 implements zc0 {
    public final /* synthetic */ xl1 g;
    public final /* synthetic */ di1 h;
    public final /* synthetic */ bm0 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci1(xl1 xl1Var, di1 di1Var, bm0 bm0Var, long j, long j2) {
        super(0);
        this.g = xl1Var;
        this.h = di1Var;
        this.i = bm0Var;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.zc0
    public final Object a() {
        di1 di1Var = this.h;
        this.g.f = di1Var.getPositionProvider().a(this.i, this.j, di1Var.getParentLayoutDirection(), this.k);
        return nc2.a;
    }
}
