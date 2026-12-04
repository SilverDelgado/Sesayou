package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w90 extends zd0 implements od0 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w90(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.m = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        boolean zA;
        byte b = this.m;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                s90 s90Var = (s90) obj;
                s90 s90Var2 = (s90) obj2;
                x90 x90Var = (x90) obj3;
                if (x90Var.s && (zA = s90Var2.a()) != s90Var.a()) {
                    kd0 kd0Var = x90Var.w;
                    if (kd0Var != null) {
                        kd0Var.k(Boolean.valueOf(zA));
                    }
                    gv gvVar = null;
                    if (zA) {
                        wi2.v(x90Var.s0(), null, new cy((Object) x90Var, gvVar, (byte) 1), 3);
                        yl1 yl1Var = new yl1();
                        u71.n(x90Var, new k9(yl1Var, x90Var, (byte) 9));
                        ls0 ls0Var = (ls0) yl1Var.f;
                        if (ls0Var != null) {
                            ls0Var.a();
                        } else {
                            ls0Var = null;
                        }
                        x90Var.y = ls0Var;
                        s61 s61Var = x90Var.z;
                        if (s61Var != null && s61Var.R0().s) {
                            x90Var.I0();
                        }
                    } else {
                        ls0 ls0Var2 = x90Var.y;
                        if (ls0Var2 != null) {
                            ls0Var2.b();
                        }
                        x90Var.y = null;
                        x90Var.I0();
                    }
                    za1.z(x90Var);
                    f21 f21Var = x90Var.v;
                    if (f21Var != null) {
                        e90 e90Var = x90Var.x;
                        if (zA) {
                            if (e90Var != null) {
                                x90Var.H0(f21Var, new f90(e90Var));
                                x90Var.x = null;
                            }
                            e90 e90Var2 = new e90();
                            x90Var.H0(f21Var, e90Var2);
                            x90Var.x = e90Var2;
                        } else if (e90Var != null) {
                            x90Var.H0(f21Var, new f90(e90Var));
                            x90Var.x = null;
                        }
                    }
                }
                return nc2.a;
            case 1:
                return to1.s((so1) obj3, (kd0) obj, (gv) obj2);
            default:
                return to1.s((so1) obj3, (kd0) obj, (gv) obj2);
        }
    }
}
