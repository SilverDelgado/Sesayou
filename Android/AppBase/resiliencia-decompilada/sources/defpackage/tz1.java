package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tz1 implements vd2 {
    public final vd2 f;
    public final long g;

    public tz1(vd2 vd2Var, long j) {
        this.f = vd2Var;
        this.g = j;
    }

    @Override // defpackage.vd2
    public final boolean a() {
        return this.f.a();
    }

    @Override // defpackage.vd2
    public final long b(sb sbVar, sb sbVar2, sb sbVar3) {
        return this.f.b(sbVar, sbVar2, sbVar3) + this.g;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tz1)) {
            return false;
        }
        tz1 tz1Var = (tz1) obj;
        return tz1Var.g == this.g && sm.d(tz1Var.f, this.f);
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + (this.f.hashCode() * 31);
    }

    @Override // defpackage.vd2
    public final sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        long j2 = this.g;
        return j < j2 ? sbVar3 : this.f.l(j - j2, sbVar, sbVar2, sbVar3);
    }

    @Override // defpackage.vd2
    public final sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        long j2 = this.g;
        return j < j2 ? sbVar : this.f.p(j - j2, sbVar, sbVar2, sbVar3);
    }
}
