package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cb extends xq0 {
    public m92 t;
    public d31 u;
    public db v;
    public long w;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        long j2;
        pf1 pf1VarE = xy0Var.e(j);
        if (ez0Var.s()) {
            j2 = (((long) pf1VarE.f) << 32) | (((long) pf1VarE.g) & 4294967295L);
        } else {
            m92 m92Var = this.t;
            int i = pf1VarE.f;
            if (m92Var == null) {
                j2 = (((long) i) << 32) | (((long) pf1VarE.g) & 4294967295L);
                this.w = j2;
            } else {
                long j3 = (((long) pf1VarE.g) & 4294967295L) | (((long) i) << 32);
                l92 l92VarA = m92Var.a(new bb(this, j3, (byte) 0), new bb(this, j3, (byte) 1));
                this.v.getClass();
                j2 = ((fm0) l92VarA.getValue()).a;
                this.w = ((fm0) l92VarA.getValue()).a;
            }
        }
        return ez0Var.d0((int) (j2 >> 32), (int) (4294967295L & j2), u50.f, new ab(this, pf1VarE, j2));
    }

    @Override // defpackage.o01
    public final void y0() {
        this.w = -9223372034707292160L;
    }
}
