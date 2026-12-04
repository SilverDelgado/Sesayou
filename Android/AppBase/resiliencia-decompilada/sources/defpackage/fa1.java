package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fa1 extends la1 {
    public static final fa1 c = new fa1(0, 1, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        el1 el1Var = (el1) ce0Var.d(0);
        x21 x21Var = im1Var.i;
        te1 te1Var = x21Var != null ? (te1) x21Var.g(el1Var) : null;
        if (te1Var != null) {
            ArrayList arrayList = im1Var.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                im1Var.j = arrayList;
            }
            arrayList.add(im1Var.e);
            im1Var.e = te1Var.g;
        }
    }
}
