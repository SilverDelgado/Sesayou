package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ic2 implements ne {
    public final Object f;
    public final ArrayList g = new ArrayList();
    public Object h;

    public ic2(dr0 dr0Var) {
        this.f = dr0Var;
        this.h = dr0Var;
    }

    public final void a() {
        this.g.clear();
        this.h = this.f;
        ((dr0) this.f).P();
    }

    @Override // defpackage.ne
    public final void c(int i, Object obj) {
        ((dr0) this.h).B(i, (dr0) obj);
    }

    @Override // defpackage.ne
    public final void d(Object obj) {
        this.g.add(this.h);
        this.h = obj;
    }

    @Override // defpackage.ne
    public final void e() {
        tl1 rectManager;
        d4 d4Var;
        tl1 rectManager2;
        dr0 dr0Var = (dr0) this.h;
        o61 o61Var = dr0Var.J;
        if (!dr0Var.H()) {
            kk0.a("onReuse is only expected on attached node");
        }
        rr0 rr0Var = dr0Var.L;
        if (rr0Var != null) {
            rr0Var.i(false);
        }
        dr0Var.x = false;
        if (dr0Var.S) {
            dr0Var.S = false;
        } else {
            o01 o01Var = (d32) dr0Var.J.f;
            for (o01 o01Var2 = o01Var; o01Var2 != null; o01Var2 = o01Var2.j) {
                if (o01Var2.s) {
                    o01Var2.z0();
                }
            }
            for (o01 o01Var3 = o01Var; o01Var3 != null; o01Var3 = o01Var3.j) {
                if (o01Var3.s) {
                    o01Var3.B0();
                }
            }
            while (o01Var != null) {
                if (o01Var.s) {
                    o01Var.v0();
                }
                o01Var = o01Var.j;
            }
        }
        int i = dr0Var.g;
        pb1 pb1Var = dr0Var.s;
        if (pb1Var != null && (rectManager2 = ((b5) pb1Var).getRectManager()) != null) {
            rectManager2.g(dr0Var);
        }
        dr0Var.g = qu1.a.addAndGet(1);
        pb1 pb1Var2 = dr0Var.s;
        if (pb1Var2 != null) {
            b5 b5Var = (b5) pb1Var2;
            b5Var.m7getLayoutNodes().g(i);
            b5Var.m7getLayoutNodes().h(dr0Var.g, dr0Var);
        }
        for (o01 o01Var4 = (o01) o61Var.g; o01Var4 != null; o01Var4 = o01Var4.k) {
            o01Var4.u0();
        }
        o61Var.f();
        if (o61Var.d(8)) {
            dr0Var.F();
        }
        dr0.W(dr0Var);
        pb1 pb1Var3 = dr0Var.s;
        if (pb1Var3 != null && (d4Var = ((b5) pb1Var3).R) != null) {
            b5 b5Var2 = d4Var.h;
            p1 p1Var = d4Var.f;
            e21 e21Var = d4Var.m;
            if (e21Var.e(i)) {
                p1Var.u(b5Var2, i, false);
            }
            pu1 pu1VarW = dr0Var.w();
            if (pu1VarW != null && pu1VarW.f.b(xu1.r)) {
                e21Var.a(dr0Var.g);
                p1Var.u(b5Var2, dr0Var.g, true);
            }
        }
        pb1 pb1Var4 = dr0Var.s;
        if (pb1Var4 == null || (rectManager = ((b5) pb1Var4).getRectManager()) == null) {
            return;
        }
        rectManager.f(dr0Var);
    }

    @Override // defpackage.ne
    public final void f(int i, Object obj) {
    }

    @Override // defpackage.ne
    public final void g() {
        pb1 pb1Var = ((dr0) this.f).s;
        if (pb1Var != null) {
            ((b5) pb1Var).w();
        }
    }

    @Override // defpackage.ne
    public final void h(int i, int i2, int i3) {
        ((dr0) this.h).L(i, i2, i3);
    }

    @Override // defpackage.ne
    public final Object i() {
        return this.h;
    }

    @Override // defpackage.ne
    public final void j(int i, int i2) {
        ((dr0) this.h).Q(i, i2);
    }

    @Override // defpackage.ne
    public final void s() {
        ArrayList arrayList = this.g;
        this.h = arrayList.remove(arrayList.size() - 1);
    }
}
