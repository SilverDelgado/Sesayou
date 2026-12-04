package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sj extends o01 implements kj, jq0 {
    public pu t;
    public boolean u;

    public static final rl1 E0(sj sjVar, s61 s61Var, s4 s4Var) {
        rl1 rl1Var;
        if (sjVar.s && sjVar.u) {
            s61 s61VarP = to1.P(sjVar);
            if (!s61Var.R0().s) {
                s61Var = null;
            }
            if (s61Var != null && (rl1Var = (rl1) s4Var.a()) != null) {
                return rl1Var.i(s61VarP.M(s61Var, false).d());
            }
        }
        return null;
    }

    @Override // defpackage.kj
    public final Object a0(s61 s61Var, s4 s4Var, hv hvVar) {
        Object objR = p5.r(new rj(this, s61Var, s4Var, new kg((Object) this, (Object) s61Var, (Object) s4Var, (byte) 1), null), hvVar);
        return objR == sw.f ? objR : nc2.a;
    }

    @Override // defpackage.jq0
    public final void o(lq0 lq0Var) {
        this.u = true;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }
}
