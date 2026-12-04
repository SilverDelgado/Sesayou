package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pk0 extends qx0 {
    @Override // defpackage.qx0
    public final void G0() {
        ux0 ux0Var = this.t.t.K.q;
        ux0Var.getClass();
        ux0Var.w0();
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        sk0 sk0VarT = this.t.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.j((s61) dr0Var.J.e, dr0Var.l(), i);
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        sk0 sk0VarT = this.t.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.d((s61) dr0Var.J.e, dr0Var.l(), i);
    }

    @Override // defpackage.xy0
    public final pf1 e(long j) {
        n0(j);
        s61 s61Var = this.t;
        f31 f31VarY = s61Var.t.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            ux0 ux0Var = ((dr0) objArr[i2]).K.q;
            ux0Var.getClass();
            ux0Var.o = br0.h;
        }
        dr0 dr0Var = s61Var.t;
        J0(dr0Var.A.g(this, dr0Var.l(), j));
        return this;
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        sk0 sk0VarT = this.t.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.h((s61) dr0Var.J.e, dr0Var.l(), i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        sk0 sk0VarT = this.t.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.b((s61) dr0Var.J.e, dr0Var.l(), i);
    }

    @Override // defpackage.ox0
    public final int s0(q3 q3Var) {
        ux0 ux0Var = this.t.t.K.q;
        ux0Var.getClass();
        er0 er0Var = ux0Var.w;
        if (!ux0Var.p) {
            hr0 hr0Var = ux0Var.k;
            if (hr0Var.d == zq0.g) {
                er0Var.f = true;
                if (er0Var.b) {
                    hr0Var.f = true;
                    hr0Var.g = true;
                }
            } else {
                er0Var.g = true;
            }
        }
        pk0 pk0Var = ux0Var.o().X;
        if (pk0Var != null) {
            pk0Var.p = true;
        }
        ux0Var.r();
        pk0 pk0Var2 = ux0Var.o().X;
        if (pk0Var2 != null) {
            pk0Var2.p = false;
        }
        Integer num = (Integer) er0Var.i.get(q3Var);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.y.g(iIntValue, q3Var);
        return iIntValue;
    }
}
