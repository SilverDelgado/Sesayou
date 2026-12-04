package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zx0 extends o01 implements qe0, v30, ru1, t71 {
    public zf1 B;
    public View C;
    public yz D;
    public yf1 E;
    public h00 G;
    public fm0 I;
    public ik J;
    public jc t;
    public e62 u;
    public float v = Float.NaN;
    public boolean w = true;
    public long x = 9205357640488583168L;
    public float y = Float.NaN;
    public float z = Float.NaN;
    public boolean A = true;
    public final jd1 F = new jd1(null, v01.i);
    public long H = 9205357640488583168L;

    public zx0(jc jcVar, e62 e62Var, zf1 zf1Var) {
        this.t = jcVar;
        this.u = e62Var;
        this.B = zf1Var;
    }

    public final long E0() {
        h00 h00VarB = this.G;
        if (h00VarB == null) {
            h00VarB = jy1.b(new xx0(this, (byte) 2));
            this.G = h00VarB;
        }
        return ((x71) h00VarB.getValue()).a;
    }

    public final void F0() {
        yf1 yf1Var = this.E;
        if (yf1Var != null) {
            ((ag1) yf1Var).b();
        }
        View viewA = this.C;
        if (viewA == null) {
            viewA = wa2.A(this);
        }
        View view = viewA;
        this.C = view;
        yz yzVar = this.D;
        if (yzVar == null) {
            yzVar = to1.Q(this).C;
        }
        yz yzVar2 = yzVar;
        this.D = yzVar2;
        this.E = this.B.b(view, this.w, this.x, this.y, this.z, this.A, yzVar2, this.v);
        H0();
    }

    public final void G0() {
        yz yzVar = this.D;
        if (yzVar == null) {
            yzVar = to1.Q(this).C;
            this.D = yzVar;
        }
        long j = ((x71) this.t.k(yzVar)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & E0()) == 9205357640488583168L) {
            this.H = 9205357640488583168L;
            yf1 yf1Var = this.E;
            if (yf1Var != null) {
                ((ag1) yf1Var).b();
                return;
            }
            return;
        }
        this.H = x71.e(E0(), j);
        if (this.E == null) {
            F0();
        }
        yf1 yf1Var2 = this.E;
        if (yf1Var2 != null) {
            yf1Var2.a(this.v, this.H, 9205357640488583168L);
        }
        H0();
    }

    public final void H0() {
        yz yzVar;
        yf1 yf1Var = this.E;
        if (yf1Var == null || (yzVar = this.D) == null) {
            return;
        }
        ag1 ag1Var = (ag1) yf1Var;
        long jC = ag1Var.c();
        fm0 fm0Var = this.I;
        if (fm0Var != null && jC == fm0Var.a) {
            return;
        }
        e62 e62Var = this.u;
        if (e62Var != null) {
            e62Var.k(new k20(yzVar.x(wa2.G(ag1Var.c()))));
        }
        this.I = new fm0(ag1Var.c());
    }

    @Override // defpackage.t71
    public final void J() {
        u71.n(this, new xx0(this, (byte) 0));
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        fr0Var.a();
        ik ikVar = this.J;
        if (ikVar != null) {
            ikVar.c(nc2.a);
        }
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        bv1Var.a(ay0.a, new xx0(this, (byte) 1));
    }

    @Override // defpackage.qe0
    public final void u(s61 s61Var) {
        this.F.setValue(s61Var);
    }

    @Override // defpackage.o01
    public final void w0() {
        J();
        this.J = p5.a(0, 7, null);
        wi2.v(s0(), null, new yx0(this, null, (byte) 0), 1);
    }

    @Override // defpackage.o01
    public final void x0() {
        yf1 yf1Var = this.E;
        if (yf1Var != null) {
            ((ag1) yf1Var).b();
        }
        this.E = null;
    }
}
