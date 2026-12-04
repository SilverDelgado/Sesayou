package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x52 implements v42 {
    public final /* synthetic */ a62 a;
    public final /* synthetic */ boolean b;

    public x52(a62 a62Var, boolean z) {
        this.a = a62Var;
        this.b = z;
    }

    @Override // defpackage.v42
    public final void a() {
        a62 a62Var = this.a;
        a62Var.q(null);
        a62Var.p(null);
        a62Var.u(true);
    }

    @Override // defpackage.v42
    public final void b() {
        a62 a62Var = this.a;
        a62Var.q(null);
        a62Var.p(null);
        a62Var.u(true);
    }

    @Override // defpackage.v42
    public final void c() {
        x62 x62VarD;
        boolean z = this.b;
        rf0 rf0Var = z ? rf0.g : rf0.h;
        a62 a62Var = this.a;
        a62Var.q(rf0Var);
        long jA = lu1.a(a62Var.j(z));
        bu0 bu0Var = a62Var.d;
        if (bu0Var == null || (x62VarD = bu0Var.d()) == null) {
            return;
        }
        long jE = x62VarD.e(jA);
        a62Var.o = jE;
        a62Var.p(new x71(jE));
        a62Var.q = 0L;
        a62Var.t = -1;
        bu0 bu0Var2 = a62Var.d;
        if (bu0Var2 != null) {
            bu0Var2.q.setValue(Boolean.TRUE);
        }
        a62Var.u(false);
    }

    @Override // defpackage.v42
    public final void e(long j) {
        a62 a62Var = this.a;
        long jE = x71.e(a62Var.q, j);
        a62Var.q = jE;
        a62Var.p(new x71(x71.e(a62Var.o, jE)));
        i62 i62VarL = a62Var.l();
        x71 x71VarG = a62Var.g();
        x71VarG.getClass();
        a62Var.v(i62VarL, x71VarG.a, false, this.b, v01.v, true);
        a62Var.u(false);
    }

    @Override // defpackage.v42
    public final void onCancel() {
    }

    @Override // defpackage.v42
    public final void d(long j, h81 h81Var) {
    }
}
