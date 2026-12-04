package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w52 implements v42 {
    public final /* synthetic */ a62 a;

    public w52(a62 a62Var) {
        this.a = a62Var;
    }

    @Override // defpackage.v42
    public final void a() {
        a62 a62Var = this.a;
        a62Var.q(null);
        a62Var.p(null);
    }

    @Override // defpackage.v42
    public final void b() {
        a62 a62Var = this.a;
        a62Var.q(null);
        a62Var.p(null);
    }

    @Override // defpackage.v42
    public final void d(long j, h81 h81Var) {
        x62 x62VarD;
        a62 a62Var = this.a;
        long jA = lu1.a(a62Var.j(true));
        bu0 bu0Var = a62Var.d;
        if (bu0Var == null || (x62VarD = bu0Var.d()) == null) {
            return;
        }
        long jE = x62VarD.e(jA);
        a62Var.o = jE;
        a62Var.p(new x71(jE));
        a62Var.q = 0L;
        a62Var.q(rf0.f);
        a62Var.u(false);
    }

    @Override // defpackage.v42
    public final void e(long j) {
        x62 x62VarD;
        ag0 ag0Var;
        a62 a62Var = this.a;
        a62Var.q = x71.e(a62Var.q, j);
        bu0 bu0Var = a62Var.d;
        if (bu0Var == null || (x62VarD = bu0Var.d()) == null) {
            return;
        }
        a62Var.p(new x71(x71.e(a62Var.o, a62Var.q)));
        z71 z71Var = a62Var.b;
        x71 x71VarG = a62Var.g();
        x71VarG.getClass();
        int iN = z71Var.n(x62VarD.b(x71VarG.a, true));
        long jC = qa1.c(iN, iN);
        if (d72.b(jC, a62Var.l().b)) {
            return;
        }
        bu0 bu0Var2 = a62Var.d;
        if ((bu0Var2 == null || ((Boolean) bu0Var2.q.getValue()).booleanValue()) && (ag0Var = a62Var.k) != null) {
            ((vf1) ag0Var).a();
        }
        a62Var.c.k(a62.b(a62Var.l().a, jC));
        a62Var.w = new d72(jC);
    }

    @Override // defpackage.v42
    public final void c() {
    }

    @Override // defpackage.v42
    public final void onCancel() {
    }
}
