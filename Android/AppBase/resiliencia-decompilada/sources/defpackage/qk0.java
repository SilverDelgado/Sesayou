package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qk0 extends s61 {
    public static final s7 Y;
    public final d32 W;
    public pk0 X;

    static {
        s7 s7VarH = d91.h();
        s7VarH.g(vo.d);
        ((Paint) s7VarH.c).setStrokeWidth(1.0f);
        s7VarH.k(1);
        Y = s7VarH;
    }

    public qk0(dr0 dr0Var) {
        super(dr0Var);
        d32 d32Var = new d32();
        d32Var.i = 0;
        this.W = d32Var;
        d32Var.m = this;
        this.X = dr0Var.m != null ? new pk0(this) : null;
    }

    @Override // defpackage.s61
    public final void M0() {
        if (this.X == null) {
            this.X = new pk0(this);
        }
    }

    @Override // defpackage.s61
    public final qx0 P0() {
        return this.X;
    }

    @Override // defpackage.s61
    public final o01 R0() {
        return this.W;
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        sk0 sk0VarT = this.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.j((s61) dr0Var.J.e, dr0Var.m(), i);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.s61
    public final void X0(q61 q61Var, long j, og0 og0Var, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        dr0 dr0Var;
        long jA;
        dr0 dr0Var2 = this.t;
        boolean z3 = false;
        if (q61Var.h(dr0Var2)) {
            if (!s1(j)) {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(J0(j, Q0())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = og0Var.h;
                    f31 f31VarX = dr0Var2.x();
                    objArr = f31VarX.f;
                    i3 = f31VarX.h - 1;
                    while (i3 >= 0) {
                        dr0Var = (dr0) objArr[i3];
                        if (dr0Var.I()) {
                            q61Var.d(dr0Var, j, og0Var, i2, z2);
                            jA = og0Var.a();
                            if (tx.Z(jA) >= 0.0f && tx.f0(jA) && !tx.e0(jA) && !q61Var.g(og0Var, dr0Var)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    og0Var.h = i4;
                }
            }
            i2 = i;
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = og0Var.h;
                f31 f31VarX2 = dr0Var2.x();
                objArr = f31VarX2.f;
                i3 = f31VarX2.h - 1;
                while (i3 >= 0) {
                    dr0Var = (dr0) objArr[i3];
                    if (dr0Var.I()) {
                        q61Var.d(dr0Var, j, og0Var, i2, z2);
                        jA = og0Var.a();
                        if (tx.Z(jA) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                og0Var.h = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = og0Var.h;
            f31 f31VarX3 = dr0Var2.x();
            objArr = f31VarX3.f;
            i3 = f31VarX3.h - 1;
            while (i3 >= 0) {
                dr0Var = (dr0) objArr[i3];
                if (dr0Var.I()) {
                    q61Var.d(dr0Var, j, og0Var, i2, z2);
                    jA = og0Var.a();
                    if (tx.Z(jA) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            og0Var.h = i6;
        }
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        sk0 sk0VarT = this.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.d((s61) dr0Var.J.e, dr0Var.m(), i);
    }

    @Override // defpackage.xy0
    public final pf1 e(long j) {
        n0(j);
        dr0 dr0Var = this.t;
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((dr0) objArr[i2]).K.p.q = br0.h;
        }
        k1(dr0Var.A.g(this, dr0Var.m(), j));
        b1();
        return this;
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        sk0 sk0VarT = this.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.h((s61) dr0Var.J.e, dr0Var.m(), i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        sk0 sk0VarT = this.t.t();
        cz0 cz0VarF = sk0VarT.F();
        dr0 dr0Var = (dr0) sk0VarT.g;
        return cz0VarF.b((s61) dr0Var.J.e, dr0Var.m(), i);
    }

    @Override // defpackage.pf1
    public final void k0(long j, float f, kd0 kd0Var) {
        h1(j, f, kd0Var);
        if (this.o) {
            return;
        }
        this.t.K.p.v0();
    }

    @Override // defpackage.ox0
    public final int s0(q3 q3Var) {
        pk0 pk0Var = this.X;
        if (pk0Var != null) {
            return pk0Var.s0(q3Var);
        }
        bz0 bz0Var = this.t.K.p;
        er0 er0Var = bz0Var.C;
        if (!bz0Var.r) {
            if (bz0Var.k.d == zq0.f) {
                er0Var.f = true;
                if (er0Var.b) {
                    bz0Var.A = true;
                    bz0Var.B = true;
                }
            } else {
                er0Var.g = true;
            }
        }
        qk0 qk0VarO = bz0Var.o();
        boolean z = qk0VarO.p;
        qk0VarO.p = true;
        bz0Var.r();
        qk0VarO.p = z;
        Integer num = (Integer) er0Var.i.get(q3Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
