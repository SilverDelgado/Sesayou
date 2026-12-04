package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dh implements k42 {
    public final uq a;
    public final o31 b = new o31();
    public final jd1 c = u71.m(null);

    public dh(uq uqVar) {
        this.a = uqVar;
    }

    @Override // defpackage.k42
    public final Object a(b42 b42Var, m22 m22Var) {
        gv gvVar = null;
        Object objR = p5.r(new m31(this.b, new p9(this, new ch(b42Var), gvVar, (byte) 1), gvVar, (byte) 0), m22Var);
        return objR == sw.f ? objR : nc2.a;
    }

    public final void b(final zc0 zc0Var, he0 he0Var, final int i) {
        final zc0 zc0Var2;
        he0 he0Var2;
        he0Var.X(723898654);
        int i2 = (he0Var.f(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            ch chVar = (ch) this.c.getValue();
            if (chVar == null) {
                el1 el1VarR = he0Var.r();
                if (el1VarR != null) {
                    el1VarR.d = new od0(this, zc0Var, i, b) { // from class: bh
                        public final /* synthetic */ byte f;
                        public final /* synthetic */ dh g;
                        public final /* synthetic */ zc0 h;

                        {
                            this.f = b;
                            this.g = this;
                        }

                        @Override // defpackage.od0
                        public final Object g(Object obj, Object obj2) {
                            byte b3 = this.f;
                            nc2 nc2Var = nc2.a;
                            zc0 zc0Var3 = this.h;
                            dh dhVar = this.g;
                            he0 he0Var3 = (he0) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    dhVar.b(zc0Var3, he0Var3, ib1.v(7));
                                    break;
                                default:
                                    dhVar.b(zc0Var3, he0Var3, ib1.v(7));
                                    break;
                            }
                            return nc2Var;
                        }
                    };
                    return;
                }
                return;
            }
            zc0Var2 = zc0Var;
            he0Var2 = he0Var;
            this.a.l(chVar, chVar.a, zc0Var2, he0Var2, 384);
        } else {
            zc0Var2 = zc0Var;
            he0Var2 = he0Var;
            he0Var2.R();
        }
        el1 el1VarR2 = he0Var2.r();
        if (el1VarR2 != null) {
            el1VarR2.d = new od0(this, zc0Var2, i, b2) { // from class: bh
                public final /* synthetic */ byte f;
                public final /* synthetic */ dh g;
                public final /* synthetic */ zc0 h;

                {
                    this.f = b2;
                    this.g = this;
                }

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    byte b3 = this.f;
                    nc2 nc2Var = nc2.a;
                    zc0 zc0Var3 = this.h;
                    dh dhVar = this.g;
                    he0 he0Var3 = (he0) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            dhVar.b(zc0Var3, he0Var3, ib1.v(7));
                            break;
                        default:
                            dhVar.b(zc0Var3, he0Var3, ib1.v(7));
                            break;
                    }
                    return nc2Var;
                }
            };
        }
    }
}
