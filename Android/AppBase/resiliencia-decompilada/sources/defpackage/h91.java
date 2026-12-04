package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h91 extends la1 {
    public static final h91 c = new h91(0, 2, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        cm0 cm0Var = (cm0) ce0Var.d(1);
        int i = cm0Var != null ? cm0Var.a : 0;
        sm smVar = (sm) ce0Var.d(0);
        if (i > 0) {
            ji0 ji0Var = new ji0();
            ji0Var.h = neVar;
            ji0Var.f = i;
            neVar = ji0Var;
        }
        smVar.m(neVar, sx1Var, im1Var, ma1Var != null ? new c81(ma1Var, sx1Var, (byte) 3) : null);
    }
}
