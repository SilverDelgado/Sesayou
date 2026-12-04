package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q91 extends la1 {
    public static final q91 c = new q91(0, 1, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        f31 f31Var;
        el1 el1Var = (el1) ce0Var.d(0);
        x21 x21Var = im1Var.i;
        if (x21Var == null || ((te1) x21Var.g(el1Var)) == null) {
            return;
        }
        ArrayList arrayList = im1Var.j;
        if (arrayList != null && (f31Var = (f31) arrayList.remove(arrayList.size() - 1)) != null) {
            im1Var.e = f31Var;
        }
        x21Var.l(el1Var);
    }
}
