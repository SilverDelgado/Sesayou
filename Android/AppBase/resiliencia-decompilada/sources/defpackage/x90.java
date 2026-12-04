package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x90 extends oz implements ru1, qe0, ts, t71, aa2 {
    public static final wg B = new wg((byte) 19);
    public final t90 A;
    public f21 v;
    public final kd0 w;
    public e90 x;
    public ls0 y;
    public s61 z;

    public x90(f21 f21Var, int i, j jVar) {
        this.v = f21Var;
        this.w = jVar;
        t90 t90Var = new t90(i, new w90(2, this, x90.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 0), 10);
        E0(t90Var);
        this.A = t90Var;
    }

    public final void H0(f21 f21Var, im0 im0Var) {
        if (!this.s) {
            f21Var.b(im0Var);
            return;
        }
        mn0 mn0Var = (mn0) ((ev) s0()).f.u(o3.V);
        wi2.v(s0(), null, new k(f21Var, im0Var, mn0Var != null ? mn0Var.D(new h((Object) f21Var, (Object) im0Var, (byte) 7)) : null, null, (byte) 6), 3);
    }

    public final void I0() {
        o61 o61Var;
        if (this.s) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 262144) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    if (y90.t == ((aa2) o01VarM).p()) {
                                        return;
                                    }
                                }
                                if ((o01VarM.h & 262144) != 0 && (o01VarM instanceof oz)) {
                                    int i = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 262144) != 0) {
                                            i++;
                                            if (i == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var = o01Var.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
        }
    }

    @Override // defpackage.t71
    public final void J() {
        yl1 yl1Var = new yl1();
        u71.n(this, new k9(yl1Var, this, (byte) 9));
        ls0 ls0Var = (ls0) yl1Var.f;
        if (this.A.J0().a()) {
            ls0 ls0Var2 = this.y;
            if (ls0Var2 != null) {
                ls0Var2.b();
            }
            if (ls0Var != null) {
                ls0Var.a();
            } else {
                ls0Var = null;
            }
            this.y = ls0Var;
        }
    }

    public final void J0(f21 f21Var) {
        e90 e90Var;
        if (sm.d(this.v, f21Var)) {
            return;
        }
        f21 f21Var2 = this.v;
        if (f21Var2 != null && (e90Var = this.x) != null) {
            f21Var2.b(new f90(e90Var));
        }
        this.x = null;
        this.v = f21Var;
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        boolean zA = this.A.J0().a();
        hp0[] hp0VarArr = zu1.a;
        av1 av1Var = xu1.l;
        hp0 hp0Var = zu1.a[4];
        bv1Var.a(av1Var, Boolean.valueOf(zA));
        bv1Var.a(ou1.w, new t0(null, new q4(0, this, x90.class, "requestFocus", "requestFocus()Z", 0, (byte) 3)));
    }

    @Override // defpackage.aa2
    public final Object p() {
        return B;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.qe0
    public final void u(s61 s61Var) {
        this.z = s61Var;
        if (this.A.J0().a()) {
            if (!s61Var.R0().s) {
                I0();
                return;
            }
            s61 s61Var2 = this.z;
            if (s61Var2 == null || !s61Var2.R0().s) {
                return;
            }
            I0();
        }
    }

    @Override // defpackage.o01
    public final void y0() {
        ls0 ls0Var = this.y;
        if (ls0Var != null) {
            ls0Var.b();
        }
        this.y = null;
    }
}
