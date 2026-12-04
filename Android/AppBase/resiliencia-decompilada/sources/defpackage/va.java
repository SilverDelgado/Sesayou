package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class va extends fq0 implements kd0 {
    public final /* synthetic */ pf1[] g;
    public final /* synthetic */ wa h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(pf1[] pf1VarArr, wa waVar, int i, int i2) {
        super(1);
        this.g = pf1VarArr;
        this.h = waVar;
        this.i = i;
        this.j = i2;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        of1 of1Var = (of1) obj;
        for (pf1 pf1Var : this.g) {
            if (pf1Var != null) {
                long jA = this.h.a.b.a((((long) pf1Var.f) << 32) | (((long) pf1Var.g) & 4294967295L), (((long) this.i) << 32) | (((long) this.j) & 4294967295L), mq0.f);
                of1.h(of1Var, pf1Var, (int) (jA >> 32), (int) (jA & 4294967295L));
            }
        }
        return nc2.a;
    }
}
