package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xm implements s80 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ xm(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        wm wmVar;
        byte b = this.f;
        Object obj2 = this.j;
        byte b2 = 1;
        byte b3 = 0;
        Object obj3 = this.h;
        Object obj4 = this.i;
        nc2 nc2Var = nc2.a;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                if (gvVar instanceof wm) {
                    wmVar = (wm) gvVar;
                    int i = wmVar.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        wmVar.m = i - Integer.MIN_VALUE;
                    } else {
                        wmVar = new wm(this, gvVar);
                    }
                } else {
                    wmVar = new wm(this, gvVar);
                }
                Object obj6 = wmVar.k;
                int i2 = wmVar.m;
                if (i2 == 0) {
                    oa1.s(obj6);
                    mn0 mn0Var = (mn0) ((yl1) obj5).f;
                    if (mn0Var != null) {
                        mn0Var.d(new jn("Child of the scoped flow was cancelled", b3));
                        wmVar.i = this;
                        wmVar.j = obj;
                        wmVar.m = 1;
                        Object objQ = mn0Var.Q(wmVar);
                        sw swVar = sw.f;
                        if (objQ == swVar) {
                            return swVar;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = wmVar.j;
                    this = wmVar.i;
                    oa1.s(obj6);
                }
                ((yl1) this.g).f = wi2.v((rw) this.h, null, new vm((ym) this.i, (s80) this.j, obj, null), 1);
                return nc2Var;
            case 1:
                a62 a62Var = (a62) obj4;
                bu0 bu0Var = (bu0) obj5;
                if (((Boolean) obj).booleanValue() && bu0Var.b()) {
                    np0.L((n62) obj3, bu0Var, a62Var.l(), (wi0) obj2, a62Var.b);
                } else {
                    np0.p(bu0Var);
                }
                return nc2Var;
            default:
                im0 im0Var = (im0) obj;
                wl1 wl1Var = (wl1) obj4;
                wl1 wl1Var2 = (wl1) obj3;
                wl1 wl1Var3 = (wl1) obj5;
                if (im0Var instanceof yi1) {
                    wl1Var3.f++;
                } else if ((im0Var instanceof zi1) || (im0Var instanceof xi1)) {
                    wl1Var3.f--;
                } else if (im0Var instanceof xg0) {
                    wl1Var2.f++;
                } else if (im0Var instanceof yg0) {
                    wl1Var2.f--;
                } else if (im0Var instanceof e90) {
                    wl1Var.f++;
                } else if (im0Var instanceof f90) {
                    wl1Var.f--;
                }
                boolean z = wl1Var3.f > 0;
                boolean z2 = wl1Var2.f > 0;
                boolean z3 = wl1Var.f > 0;
                dy dyVar = (dy) obj2;
                if (dyVar.u != z) {
                    dyVar.u = z;
                    b3 = 1;
                }
                if (dyVar.v != z2) {
                    dyVar.v = z2;
                    b3 = 1;
                }
                if (dyVar.w != z3) {
                    dyVar.w = z3;
                } else {
                    b2 = b3;
                }
                if (b2 != 0) {
                    d91.B(dyVar);
                }
                return nc2Var;
        }
    }
}
