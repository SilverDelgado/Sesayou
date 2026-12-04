package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.k = obj;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                ((p) p(gvVar, rwVar)).s(nc2Var);
                return nc2Var;
            case 1:
                ((p) p(gvVar, rwVar)).s(nc2Var);
                return nc2Var;
            default:
                return ((p) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new p((ao) obj2, gvVar, (byte) 0);
            case 1:
                return new p((ao) obj2, gvVar, (byte) 1);
            default:
                return new p((mg1) obj2, gvVar, (byte) 2);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        gv gvVar = null;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                oa1.s(obj);
                ao aoVar = (ao) obj2;
                if (aoVar.F == null) {
                    xg0 xg0Var = new xg0();
                    f21 f21Var = aoVar.v;
                    if (f21Var != null) {
                        wi2.v(aoVar.s0(), null, new i(f21Var, xg0Var, gvVar, (byte) 0), 3);
                    }
                    aoVar.F = xg0Var;
                }
                return nc2Var;
            case 1:
                oa1.s(obj);
                ao aoVar2 = (ao) obj2;
                xg0 xg0Var2 = aoVar2.F;
                if (xg0Var2 != null) {
                    yg0 yg0Var = new yg0(xg0Var2);
                    f21 f21Var2 = aoVar2.v;
                    if (f21Var2 != null) {
                        wi2.v(aoVar2.s0(), null, new i(f21Var2, yg0Var, gvVar, (byte) 1), 3);
                    }
                    aoVar2.F = null;
                }
                return nc2Var;
            default:
                oa1.s(obj);
                mg1 mg1Var = (mg1) obj2;
                TextClassifier textClassifierC = vu.c(mg1Var.b, mg1Var.c);
                mg1Var.f = textClassifierC;
                return textClassifierC;
        }
    }
}
