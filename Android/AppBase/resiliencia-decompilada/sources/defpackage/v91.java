package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v91 extends la1 {
    public static final v91 c = new v91(0, 3, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        c81 c81Var;
        px1 px1Var = (px1) ce0Var.d(1);
        be0 be0Var = (be0) ce0Var.d(0);
        c80 c80Var = (c80) ce0Var.d(2);
        sx1 sx1VarD = px1Var.d();
        if (ma1Var != null) {
            try {
                c81Var = new c81(ma1Var, sx1Var, (byte) 3);
            } catch (Throwable th) {
                sx1VarD.e(false);
                throw th;
            }
        } else {
            c81Var = null;
        }
        if (!c80Var.b.s()) {
            ks.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        c80Var.a.r(neVar, sx1VarD, im1Var, c81Var);
        sx1VarD.e(true);
        sx1Var.d();
        be0Var.getClass();
        sx1Var.z(px1Var, px1Var.a(be0Var));
        sx1Var.j();
    }
}
