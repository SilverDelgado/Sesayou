package defpackage;

import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class by0 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ke g;
    public final /* synthetic */ MainActivity h;
    public final /* synthetic */ mg i;

    public /* synthetic */ by0(ke keVar, MainActivity mainActivity, mg mgVar, byte b) {
        this.f = b;
        this.g = keVar;
        this.h = mainActivity;
        this.i = mgVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        mg mgVar = this.i;
        MainActivity mainActivity = this.h;
        ke keVar = this.g;
        byte b2 = 1;
        he0 he0Var = (he0) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = MainActivity.E;
                if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r72.a(false, false, tm0.R(-322487655, new by0(keVar, mainActivity, mgVar, b2), he0Var), he0Var, 384);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            default:
                int i2 = MainActivity.E;
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                    return nc2Var;
                }
                f70 f70Var = new f70(keVar);
                lf2 lf2Var = (lf2) he0Var.j(mw0.a);
                if (lf2Var != null) {
                    tm0.e(mainActivity, mgVar, tm0.R(649490192, new jm((bg2) rc1.s(bm1.a(bg2.class), lf2Var, f70Var, t61.i(lf2Var), he0Var), mgVar, (byte) 11), he0Var), he0Var, 448);
                    return nc2Var;
                }
                dk.t("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return null;
        }
    }
}
