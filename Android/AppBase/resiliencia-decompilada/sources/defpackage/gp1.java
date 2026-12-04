package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gp1 {
    public static final hp1 a = new hp1(wi2.f, o3.p);

    public static final hp1 a(ue ueVar, oh ohVar, he0 he0Var, int i) {
        if (ueVar.equals(wi2.f) && sm.d(ohVar, o3.p)) {
            he0Var.W(-1073830487);
            he0Var.p(false);
            return a;
        }
        he0Var.W(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && he0Var.f(ueVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !he0Var.f(ohVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objL = he0Var.L();
        if (z3 || objL == fs.a) {
            objL = new hp1(ueVar, ohVar);
            he0Var.g0(objL);
        }
        hp1 hp1Var = (hp1) objL;
        he0Var.p(false);
        return hp1Var;
    }
}
