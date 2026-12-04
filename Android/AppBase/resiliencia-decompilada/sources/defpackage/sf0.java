package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sf0 implements gi1 {
    public final p3 f;
    public final a81 g;
    public long h = 0;

    public sf0(p3 p3Var, a81 a81Var) {
        this.f = p3Var;
        this.g = a81Var;
    }

    @Override // defpackage.gi1
    public final long a(bm0 bm0Var, long j, mq0 mq0Var, long j2) {
        long jA = this.g.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.h;
        }
        this.h = jA;
        return xl0.c(xl0.c((((long) bm0Var.b) & 4294967295L) | (((long) bm0Var.a) << 32), d91.P(jA)), this.f.a(j2, 0L, mq0Var));
    }
}
