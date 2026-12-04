package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pi2 extends o01 implements uq0 {
    public e10 t;
    public od0 u;

    @Override // defpackage.uq0
    public final dz0 e(final ez0 ez0Var, xy0 xy0Var, long j) {
        final pf1 pf1VarE = xy0Var.e(eu.a(this.t != e10.f ? 0 : du.j(j), du.h(j), this.t == e10.g ? du.i(j) : 0, du.g(j)));
        final int iM = za1.m(pf1VarE.f, du.j(j), du.h(j));
        final int iM2 = za1.m(pf1VarE.g, du.i(j), du.g(j));
        return ez0Var.d0(iM, iM2, u50.f, new kd0() { // from class: oi2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                od0 od0Var = this.f.u;
                pf1 pf1Var = pf1VarE;
                of1.i((of1) obj, pf1Var, ((xl0) od0Var.g(new fm0((((long) (iM - pf1Var.f)) << 32) | (((long) (iM2 - pf1Var.g)) & 4294967295L)), ez0Var.getLayoutDirection())).a);
                return nc2.a;
            }
        });
    }
}
