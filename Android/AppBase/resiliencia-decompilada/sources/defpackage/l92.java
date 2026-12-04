package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l92 implements wz1 {
    public final p92 f;
    public kd0 g;
    public kd0 h;
    public final /* synthetic */ m92 i;

    public l92(m92 m92Var, p92 p92Var, kd0 kd0Var, kd0 kd0Var2) {
        this.i = m92Var;
        this.f = p92Var;
        this.g = kd0Var;
        this.h = kd0Var2;
    }

    public final void a(n92 n92Var) {
        Object objK = this.h.k(n92Var.c());
        boolean zG = this.i.c.g();
        p92 p92Var = this.f;
        if (zG) {
            p92Var.f(this.h.k(n92Var.a()), objK, (y70) this.g.k(n92Var));
        } else {
            p92Var.g(objK, (y70) this.g.k(n92Var));
        }
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        a(this.i.c.f());
        return this.f.o.getValue();
    }
}
