package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w5 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w5(Object obj, Object obj2, byte b) {
        super(2);
        this.g = b;
        this.h = obj;
        this.i = obj2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                tu1 tu1Var = (tu1) obj2;
                x5 x5Var = (x5) obj3;
                if (!((uu1) obj4).b.b(tu1Var.f)) {
                    x5Var.j(iIntValue, tu1Var);
                    x5Var.l.c(nc2Var);
                }
                break;
            case 1:
                he0 he0Var = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var.R();
                } else {
                    Boolean bool = (Boolean) ((jr0) obj4).g.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    od0 od0Var = (od0) obj3;
                    he0Var.Y(bool);
                    boolean zG = he0Var.g(zBooleanValue);
                    if (zBooleanValue) {
                        od0Var.g(he0Var, 0);
                    } else {
                        if (he0Var.l != 0) {
                            ks.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!he0Var.S) {
                            if (zG) {
                                ox1 ox1Var = he0Var.G;
                                int i = ox1Var.g;
                                int i2 = ox1Var.h;
                                hs hsVar = he0Var.M;
                                hsVar.getClass();
                                hsVar.d(false);
                                hsVar.b.a.t(k91.c);
                                p5.V(he0Var.s, i, i2);
                                he0Var.G.t();
                            } else {
                                he0Var.Q();
                            }
                        }
                    }
                    if (he0Var.y && he0Var.G.i == he0Var.z) {
                        he0Var.z = -1;
                        he0Var.y = false;
                    }
                    he0Var.p(false);
                }
                break;
            default:
                fm fmVar = (fm) obj;
                bf0 bf0Var = (bf0) obj2;
                s61 s61Var = (s61) obj4;
                dr0 dr0Var = s61Var.t;
                if (!dr0Var.I()) {
                    s61Var.P = true;
                } else {
                    s61Var.M = fmVar;
                    s61Var.L = bf0Var;
                    sb1 snapshotObserver = ((b5) gr0.a(dr0Var)).getSnapshotObserver();
                    yn1 yn1Var = s61.R;
                    snapshotObserver.a.c(s61Var, u4.F, (r61) obj3);
                    s61Var.P = false;
                }
                break;
        }
        return nc2Var;
    }
}
