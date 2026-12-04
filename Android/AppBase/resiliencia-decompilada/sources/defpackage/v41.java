package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v41 extends o51 {
    public final lr f;
    public w31 g;
    public final jd1 h;
    public final fd1 i;
    public final gd1 j;

    public v41(lr lrVar) {
        super(new x31((w31) oo.n0((List) lrVar.b().e.f.getValue())), true);
        this.f = lrVar;
        this.h = u71.m(Boolean.FALSE);
        this.i = new fd1(0.0f);
        this.j = new gd1(2);
    }

    @Override // defpackage.o51
    public final void a() {
        this.h.setValue(Boolean.FALSE);
        this.i.h(0.0f);
        this.j.h(2);
        this.g = null;
    }

    @Override // defpackage.o51
    public final void b() {
        jd1 jd1Var = this.h;
        if (!((Boolean) jd1Var.getValue()).booleanValue()) {
            g();
        }
        w31 w31Var = this.g;
        if (w31Var != null) {
            this.f.e(w31Var, false);
        }
        jd1Var.setValue(Boolean.FALSE);
        this.i.h(0.0f);
        this.j.h(2);
        this.g = null;
    }

    @Override // defpackage.o51
    public final void c(m51 m51Var) {
        this.h.setValue(Boolean.TRUE);
        this.i.h(m51Var.b);
        this.j.h(m51Var.a);
    }

    @Override // defpackage.o51
    public final void d(m51 m51Var) {
        g();
        this.h.setValue(Boolean.TRUE);
        this.i.h(m51Var.b);
        this.j.h(m51Var.a);
    }

    public final void g() {
        lr lrVar = this.f;
        List list = (List) lrVar.b().e.f.getValue();
        if (list.size() < 2) {
            return;
        }
        w31 w31Var = (w31) oo.m0(list);
        w31 w31Var2 = (w31) list.get(list.size() - 2);
        lrVar.g(w31Var);
        lrVar.g(w31Var2);
        this.g = w31Var;
    }
}
