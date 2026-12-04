package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u61 {
    public static final m21 a;

    static {
        m21 m21Var = m71.a;
        a = new m21();
    }

    public static final void a(o01 o01Var, int i, int i2) {
        if (!(o01Var instanceof oz)) {
            b(o01Var, i & o01Var.h, i2);
            return;
        }
        oz ozVar = (oz) o01Var;
        int i3 = ozVar.t;
        b(o01Var, i3 & i, i2);
        int i4 = (~i3) & i;
        for (o01 o01Var2 = ozVar.u; o01Var2 != null; o01Var2 = o01Var2.k) {
            a(o01Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(o01 o01Var, int i, int i2) {
        if (i2 != 0 || o01Var.t0()) {
            if ((i & 2) != 0 && (o01Var instanceof uq0)) {
                tm0.D((uq0) o01Var);
                if (i2 == 2) {
                    to1.O(o01Var, 2).d1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                to1.Q(o01Var).E();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                to1.Q(o01Var).U(false);
            }
            if ((i & 256) != 0 && (o01Var instanceof qe0)) {
                if (i2 == 1) {
                    dr0 dr0VarQ = to1.Q(o01Var);
                    dr0VarQ.a0(dr0VarQ.R + 1);
                } else if (i2 == 2) {
                    dr0 dr0VarQ2 = to1.Q(o01Var);
                    dr0VarQ2.a0(dr0VarQ2.R - 1);
                }
                if (i2 != 2) {
                    dr0 dr0VarQ3 = to1.Q(o01Var);
                    if (dr0VarQ3.R != 0 && !dr0VarQ3.p() && !dr0VarQ3.q() && !dr0VarQ3.Q) {
                        b5 b5Var = (b5) gr0.a(dr0VarQ3);
                        c81 c81Var = (c81) b5Var.d0.e;
                        if (dr0VarQ3.R > 0) {
                            ((f31) c81Var.g).b(dr0VarQ3);
                            dr0VarQ3.Q = true;
                        }
                        b5Var.E(null);
                    }
                }
            }
            if ((i & 4) != 0 && (o01Var instanceof v30)) {
                d91.B((v30) o01Var);
            }
            if ((i & 8) != 0 && (o01Var instanceof ru1)) {
                to1.Q(o01Var).v = true;
            }
            if ((i & 64) != 0 && (o01Var instanceof kd1)) {
                hr0 hr0Var = to1.Q((kd1) o01Var).K;
                hr0Var.p.v = true;
                ux0 ux0Var = hr0Var.q;
                if (ux0Var != null) {
                    ux0Var.B = true;
                }
            }
            if ((i & 2048) != 0 && (o01Var instanceof ug)) {
                n01 n01Var = ((ug) o01Var).t;
                kk0.b("applyFocusProperties called on wrong node");
                n01Var.getClass();
                h81.m();
                return;
            }
            if ((i & 4096) != 0 && (o01Var instanceof d90)) {
                d90 d90Var = (d90) o01Var;
                h90 h90Var = ((m90) ((b5) to1.R(d90Var)).getFocusOwner()).d;
                if (h90Var.d.a(d90Var)) {
                    h90Var.a();
                }
            }
            if ((i & 2097152) != 0 && (o01Var instanceof uj0) && i2 == 2) {
                ((uj0) o01Var).A();
            }
        }
    }

    public static final void c(o01 o01Var) {
        if (!o01Var.s) {
            kk0.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(o01Var, -1, 0);
    }

    public static final int d(n01 n01Var) {
        int i = n01Var instanceof sq0 ? 3 : 1;
        if (n01Var instanceof u30) {
            i |= 4;
        }
        if (n01Var instanceof me) {
            i |= 8;
        }
        if (n01Var instanceof ya) {
            i |= 64;
        }
        return n01Var instanceof kj ? 524288 | i : i;
    }

    public static final int e(o01 o01Var) {
        int i = o01Var.h;
        if (i != 0) {
            return i;
        }
        Class<?> cls = o01Var.getClass();
        m21 m21Var = a;
        int iD = m21Var.d(cls);
        if (iD >= 0) {
            return m21Var.c[iD];
        }
        int i2 = o01Var instanceof uq0 ? 3 : 1;
        if (o01Var instanceof v30) {
            i2 |= 4;
        }
        if (o01Var instanceof ru1) {
            i2 |= 8;
        }
        if (o01Var instanceof ih1) {
            i2 |= 16;
        }
        if (o01Var instanceof r01) {
            i2 |= 32;
        }
        if (o01Var instanceof kd1) {
            i2 |= 64;
        }
        if (o01Var instanceof jq0) {
            i2 |= 4194432;
        } else if (o01Var instanceof fz0) {
            i2 |= 128;
        }
        if (o01Var instanceof qe0) {
            i2 |= 256;
        }
        if (o01Var instanceof t90) {
            i2 |= 1024;
        }
        if (o01Var instanceof ug) {
            i2 |= 2048;
        }
        if (o01Var instanceof d90) {
            i2 |= 4096;
        }
        if (o01Var instanceof qp0) {
            i2 |= 8192;
        }
        if (o01Var instanceof o4) {
            i2 |= 16384;
        }
        if (o01Var instanceof ts) {
            i2 |= 32768;
        }
        if (o01Var instanceof aa2) {
            i2 |= 262144;
        }
        if (o01Var instanceof kj) {
            i2 |= 524288;
        }
        if (o01Var instanceof uj0) {
            i2 |= 2097152;
        }
        if (o01Var instanceof as0) {
            i2 |= 8388608;
        }
        m21Var.g(i2, cls);
        return i2;
    }

    public static final int f(o01 o01Var) {
        if (!(o01Var instanceof oz)) {
            return e(o01Var);
        }
        oz ozVar = (oz) o01Var;
        int iF = ozVar.t;
        for (o01 o01Var2 = ozVar.u; o01Var2 != null; o01Var2 = o01Var2.k) {
            iF |= f(o01Var2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
