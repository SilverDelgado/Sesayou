package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fw0 extends gw0 implements nu0 {
    public final ob0 j;
    public final /* synthetic */ g21 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw0(g21 g21Var, ob0 ob0Var, s71 s71Var) {
        super(g21Var, s71Var);
        this.k = g21Var;
        this.j = ob0Var;
    }

    @Override // defpackage.gw0
    public final void c() {
        this.j.S.f(this);
    }

    @Override // defpackage.gw0
    public final boolean e(ob0 ob0Var) {
        return this.j == ob0Var;
    }

    @Override // defpackage.gw0
    public final boolean f() {
        return this.j.S.h.compareTo(iu0.i) >= 0;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        ob0 ob0Var = this.j;
        iu0 iu0Var = ob0Var.S.h;
        if (iu0Var == iu0.f) {
            this.k.e(this.f);
            return;
        }
        iu0 iu0Var2 = null;
        while (iu0Var2 != iu0Var) {
            a(f());
            iu0Var2 = iu0Var;
            iu0Var = ob0Var.S.h;
        }
    }
}
