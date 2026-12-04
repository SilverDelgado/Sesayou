package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ab extends fq0 implements kd0 {
    public final /* synthetic */ cb g;
    public final /* synthetic */ pf1 h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(cb cbVar, pf1 pf1Var, long j) {
        super(1);
        this.g = cbVar;
        this.h = pf1Var;
        this.i = j;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        p3 p3Var = this.g.v.b;
        pf1 pf1Var = this.h;
        of1.i((of1) obj, pf1Var, p3Var.a((((long) pf1Var.g) & 4294967295L) | (((long) pf1Var.f) << 32), this.i, mq0.f));
        return nc2.a;
    }
}
