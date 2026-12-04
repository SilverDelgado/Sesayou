package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wq0 extends s61 {
    public static final s7 Y;
    public uq0 W;
    public vq0 X;

    static {
        s7 s7VarH = d91.h();
        s7VarH.g(vo.e);
        ((Paint) s7VarH.c).setStrokeWidth(1.0f);
        s7VarH.k(1);
        Y = s7VarH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wq0(dr0 dr0Var, uq0 uq0Var) {
        super(dr0Var);
        this.W = uq0Var;
        this.X = dr0Var.m != null ? new vq0(this) : null;
        if ((((o01) uq0Var).f.h & 512) == 0) {
            return;
        }
        h81.m();
        throw null;
    }

    @Override // defpackage.s61
    public final void M0() {
        if (this.X == null) {
            this.X = new vq0(this);
        }
    }

    @Override // defpackage.s61
    public final qx0 P0() {
        return this.X;
    }

    @Override // defpackage.s61
    public final o01 R0() {
        return ((o01) this.W).f;
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        uq0 uq0Var = this.W;
        s61 s61Var = this.u;
        s61Var.getClass();
        return uq0Var.Q(this, s61Var, i);
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        uq0 uq0Var = this.W;
        s61 s61Var = this.u;
        s61Var.getClass();
        return uq0Var.f(this, s61Var, i);
    }

    @Override // defpackage.xy0
    public final pf1 e(long j) {
        n0(j);
        uq0 uq0Var = this.W;
        s61 s61Var = this.u;
        s61Var.getClass();
        k1(uq0Var.e(this, s61Var, j));
        b1();
        return this;
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        uq0 uq0Var = this.W;
        s61 s61Var = this.u;
        s61Var.getClass();
        return uq0Var.B(this, s61Var, i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        uq0 uq0Var = this.W;
        s61 s61Var = this.u;
        s61Var.getClass();
        return uq0Var.n(this, s61Var, i);
    }

    @Override // defpackage.s61
    public final void g1(fm fmVar, bf0 bf0Var) {
        s61 s61Var;
        s61 s61Var2 = this.u;
        s61Var2.getClass();
        s61Var2.K0(fmVar, bf0Var);
        if (!((b5) gr0.a(this.t)).getShowLayoutBounds() || (s61Var = this.u) == null) {
            return;
        }
        if (fm0.a(this.h, s61Var.h) && xl0.a(s61Var.E, 0L)) {
            return;
        }
        long j = this.h;
        fmVar.p(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, Y);
    }

    @Override // defpackage.pf1
    public final void k0(long j, float f, kd0 kd0Var) {
        h1(j, f, kd0Var);
        if (this.o) {
            return;
        }
        c1();
        s61 s61Var = this.u;
        s61Var.getClass();
        s61Var.p = this.p;
        z0().b();
        s61Var.p = false;
    }

    @Override // defpackage.ox0
    public final int s0(q3 q3Var) {
        vq0 vq0Var = this.X;
        if (vq0Var == null) {
            return tx.L(this, q3Var);
        }
        m21 m21Var = vq0Var.y;
        int iD = m21Var.d(q3Var);
        if (iD >= 0) {
            return m21Var.c[iD];
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(uq0 uq0Var) {
        if (uq0Var.equals(this.W) || (((o01) uq0Var).f.h & 512) == 0) {
            this.W = uq0Var;
        } else {
            h81.m();
        }
    }
}
