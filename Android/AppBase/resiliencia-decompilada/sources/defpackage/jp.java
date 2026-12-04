package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp {
    public static final lp a = new lp(wi2.h, o3.r);

    public static final lp a(we weVar, nh nhVar, he0 he0Var, int i) {
        if (weVar.equals(wi2.h) && nhVar.equals(o3.r)) {
            he0Var.W(-1446604504);
            he0Var.p(false);
            return a;
        }
        he0Var.W(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && he0Var.f(weVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !he0Var.f(nhVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objL = he0Var.L();
        if (z3 || objL == fs.a) {
            objL = new lp(weVar, nhVar);
            he0Var.g0(objL);
        }
        lp lpVar = (lp) objL;
        he0Var.p(false);
        return lpVar;
    }
}
