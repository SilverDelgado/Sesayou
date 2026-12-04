package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e60 extends fq0 implements kd0 {
    public final /* synthetic */ pf1 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ qa j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e60(pf1 pf1Var, long j, long j2, qa qaVar) {
        super(1);
        this.g = pf1Var;
        this.h = j;
        this.i = j2;
        this.j = qaVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        long j = this.h;
        long j2 = this.i;
        pf1 pf1Var = this.g;
        ((of1) obj).f(pf1Var);
        pf1Var.k0(xl0.c((((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L), pf1Var.j), 0.0f, this.j);
        return nc2.a;
    }
}
