package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gb implements s80 {
    public final /* synthetic */ byte f;
    public final Object g;
    public final Object h;
    public final Object i;

    public gb(s80 s80Var, iw iwVar) {
        this.f = (byte) 2;
        this.g = iwVar;
        this.h = sm.K(iwVar);
        this.i = new i(s80Var, null, (byte) 26);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        u80 u80Var;
        s80 s80Var;
        byte b = this.f;
        sw swVar = sw.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                r92 r92Var = (r92) obj3;
                ((nj1) obj4).setValue(Boolean.valueOf(((Boolean) obj).booleanValue() ? ((Boolean) ((od0) ((d31) obj2).getValue()).g(r92Var.a.f(), r92Var.d.getValue())).booleanValue() : false));
                return nc2Var;
            case 1:
                if (gvVar instanceof u80) {
                    u80Var = (u80) gvVar;
                    int i = u80Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        u80Var.m = i - Integer.MIN_VALUE;
                    } else {
                        u80Var = new u80(this, gvVar);
                    }
                } else {
                    u80Var = new u80(this, gvVar);
                }
                Object objG = u80Var.k;
                int i2 = u80Var.m;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            obj = u80Var.j;
                            this = u80Var.i;
                            oa1.s(objG);
                            if (!((Boolean) objG).booleanValue()) {
                                ((ul1) this.g).f = true;
                                s80Var = (s80) this.h;
                                u80Var.i = null;
                                u80Var.j = null;
                                u80Var.m = 3;
                                if (s80Var.n(obj, u80Var) == swVar) {
                                    return swVar;
                                }
                            }
                        } else if (i2 != 3) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    oa1.s(objG);
                } else {
                    oa1.s(objG);
                    if (((ul1) obj4).f) {
                        u80Var.m = 1;
                        if (((s80) obj3).n(obj, u80Var) == swVar) {
                            return swVar;
                        }
                    } else {
                        u80Var.i = this;
                        u80Var.j = obj;
                        u80Var.m = 2;
                        objG = ((il1) obj2).g(obj, u80Var);
                        if (objG == swVar) {
                            return swVar;
                        }
                        if (!((Boolean) objG).booleanValue()) {
                            ((ul1) this.g).f = true;
                            s80Var = (s80) this.h;
                            u80Var.i = null;
                            u80Var.j = null;
                            u80Var.m = 3;
                            if (s80Var.n(obj, u80Var) == swVar) {
                                return swVar;
                            }
                        }
                    }
                }
                return nc2Var;
            default:
                Object objH = wi2.H((iw) obj4, obj, obj3, (i) obj2, gvVar);
                return objH == swVar ? objH : nc2Var;
        }
    }

    public /* synthetic */ gb(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }
}
