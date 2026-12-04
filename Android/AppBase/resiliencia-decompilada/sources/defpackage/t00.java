package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t00 extends m22 implements od0 {
    public final /* synthetic */ byte j = 0;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t00(d31 d31Var, y00 y00Var, py1 py1Var, gv gvVar) {
        super(2, gvVar);
        this.k = d31Var;
        this.l = y00Var;
        this.m = py1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                ((t00) p(gvVar, rwVar)).s(nc2Var);
                return nc2Var;
            default:
                return ((t00) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new t00((d31) this.k, (y00) obj3, (py1) obj2, gvVar);
            default:
                t00 t00Var = new t00((jh1) obj3, (v42) obj2, gvVar);
                t00Var.k = obj;
                return t00Var;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                oa1.s(obj);
                y00 y00Var = (y00) obj3;
                py1 py1Var = (py1) obj2;
                for (w31 w31Var : (Set) ((d31) this.k).getValue()) {
                    if (!((List) y00Var.b().e.f.getValue()).contains(w31Var) && !py1Var.contains(w31Var)) {
                        y00Var.b().c(w31Var);
                    }
                }
                return nc2.a;
            default:
                oa1.s(obj);
                rw rwVar = (rw) this.k;
                jh1 jh1Var = (jh1) obj3;
                v42 v42Var = (v42) obj2;
                gv gvVar = null;
                wi2.v(rwVar, null, new xv(jh1Var, v42Var, gvVar, (byte) 1), 1);
                return wi2.v(rwVar, null, new xv(jh1Var, v42Var, gvVar, (byte) 2), 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t00(jh1 jh1Var, v42 v42Var, gv gvVar) {
        super(2, gvVar);
        this.l = jh1Var;
        this.m = v42Var;
    }
}
