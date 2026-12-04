package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z91 extends la1 {
    public static final z91 c = new z91(0, 1, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        el1 el1Var = (el1) ce0Var.d(0);
        Set set = im1Var.a;
        if (set == null) {
            return;
        }
        te1 te1Var = new te1(set);
        x21 x21Var = im1Var.i;
        if (x21Var == null) {
            long[] jArr = ir1.a;
            x21Var = new x21();
            im1Var.i = x21Var;
        }
        x21Var.n(el1Var, te1Var);
        im1Var.e.b(new le0(te1Var, -1));
    }
}
