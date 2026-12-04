package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m92 {
    public final va2 a;
    public final jd1 b = u71.m(null);
    public final /* synthetic */ r92 c;

    public m92(r92 r92Var, va2 va2Var, String str) {
        this.c = r92Var;
        this.a = va2Var;
    }

    public final l92 a(kd0 kd0Var, kd0 kd0Var2) {
        jd1 jd1Var = this.b;
        l92 l92Var = (l92) jd1Var.getValue();
        r92 r92Var = this.c;
        if (l92Var == null) {
            Object objK = kd0Var2.k(r92Var.a.f());
            Object objK2 = kd0Var2.k(r92Var.a.f());
            va2 va2Var = this.a;
            sb sbVar = (sb) va2Var.a.k(objK2);
            sbVar.d();
            p92 p92Var = new p92(r92Var, objK, sbVar, va2Var);
            l92Var = new l92(this, p92Var, kd0Var, kd0Var2);
            jd1Var.setValue(l92Var);
            r92Var.i.add(p92Var);
        }
        l92Var.h = kd0Var2;
        l92Var.g = kd0Var;
        l92Var.a(r92Var.f());
        return l92Var;
    }
}
