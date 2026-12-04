package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zd2 implements vd2 {
    public final xd2 f;
    public final long g;
    public final long h = 0;

    public zd2(xd2 xd2Var) {
        this.f = xd2Var;
        this.g = ((long) (xd2Var.o() + xd2Var.k())) * 1000000;
    }

    @Override // defpackage.vd2
    public final boolean a() {
        return true;
    }

    @Override // defpackage.vd2
    public final long b(sb sbVar, sb sbVar2, sb sbVar3) {
        return Long.MAX_VALUE;
    }

    public final long c(long j) {
        long j2 = j + this.h;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.g;
        return j2 - ((j2 / j3) * j3);
    }

    public final sb d(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        long j2 = this.h;
        long j3 = j + j2;
        long j4 = this.g;
        return j3 > j4 ? this.f.l(j4 - j2, sbVar, sbVar3, sbVar2) : sbVar2;
    }

    @Override // defpackage.vd2
    public final sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return this.f.l(c(j), sbVar, sbVar2, d(j, sbVar, sbVar3, sbVar2));
    }

    @Override // defpackage.vd2
    public final sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return this.f.p(c(j), sbVar, sbVar2, d(j, sbVar, sbVar3, sbVar2));
    }
}
