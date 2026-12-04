package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hr0 {
    public final dr0 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public ux0 q;
    public zq0 d = zq0.j;
    public final bz0 p = new bz0(this);

    public hr0(dr0 dr0Var) {
        this.a = dr0Var;
    }

    public final s61 a() {
        return (s61) this.a.J.e;
    }

    public final void b() {
        zq0 zq0Var = this.a.K.d;
        zq0 zq0Var2 = zq0.h;
        zq0 zq0Var3 = zq0.i;
        if (zq0Var == zq0Var2 || zq0Var == zq0Var3) {
            if (this.p.F) {
                g(true);
            } else {
                f(true);
            }
        }
        if (zq0Var == zq0Var3) {
            ux0 ux0Var = this.q;
            if (ux0Var == null || !ux0Var.z) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        ux0 ux0Var = this.q;
        if (ux0Var != null) {
            hr0 hr0Var = ux0Var.k;
            hr0Var.d = zq0.g;
            dr0 dr0Var = hr0Var.a;
            hr0Var.e = false;
            ux0Var.D = j;
            sb1 snapshotObserver = ((b5) gr0.a(dr0Var)).getSnapshotObserver();
            tx0 tx0Var = ux0Var.E;
            snapshotObserver.getClass();
            snapshotObserver.a.c(dr0Var, rb1.i, tx0Var);
            hr0Var.f = true;
            hr0Var.g = true;
            boolean zW = sm.w(dr0Var);
            bz0 bz0Var = hr0Var.p;
            if (zW) {
                bz0Var.A = true;
                bz0Var.B = true;
            } else {
                bz0Var.z = true;
            }
            hr0Var.d = zq0.j;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            dr0 dr0VarU = this.a.u();
            hr0 hr0Var = dr0VarU != null ? dr0VarU.K : null;
            if (hr0Var != null) {
                int i3 = hr0Var.l;
                if (i == 0) {
                    hr0Var.d(i3 - 1);
                } else {
                    hr0Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            dr0 dr0VarU = this.a.u();
            hr0 hr0Var = dr0VarU != null ? dr0VarU.K : null;
            if (hr0Var != null) {
                int i3 = hr0Var.o;
                if (i == 0) {
                    hr0Var.e(i3 - 1);
                } else {
                    hr0Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                d(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                d(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                e(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                e(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        bz0 bz0Var = this.p;
        hr0 hr0Var = bz0Var.k;
        Object obj = bz0Var.w;
        dr0 dr0Var = this.a;
        if ((obj != null || hr0Var.a().j() != null) && bz0Var.v) {
            bz0Var.v = false;
            bz0Var.w = hr0Var.a().j();
            dr0 dr0VarU = dr0Var.u();
            if (dr0VarU != null) {
                dr0.V(dr0VarU, false, 7);
            }
        }
        ux0 ux0Var = this.q;
        if (ux0Var != null) {
            hr0 hr0Var2 = ux0Var.k;
            if (ux0Var.C == null) {
                qx0 qx0VarP0 = hr0Var2.a().P0();
                qx0VarP0.getClass();
                if (qx0VarP0.t.j() == null) {
                    return;
                }
            }
            if (ux0Var.B) {
                ux0Var.B = false;
                qx0 qx0VarP1 = hr0Var2.a().P0();
                qx0VarP1.getClass();
                ux0Var.C = qx0VarP1.t.j();
                if (sm.w(dr0Var)) {
                    dr0 dr0VarU2 = dr0Var.u();
                    if (dr0VarU2 != null) {
                        dr0.V(dr0VarU2, false, 7);
                        return;
                    }
                    return;
                }
                dr0 dr0VarU3 = dr0Var.u();
                if (dr0VarU3 != null) {
                    dr0.T(dr0VarU3, false, 7);
                }
            }
        }
    }
}
