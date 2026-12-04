package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hu1 extends qn1 implements od0 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ long j;
    public final /* synthetic */ xl1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(long j, xl1 xl1Var, gv gvVar) {
        super(2, gvVar);
        this.j = j;
        this.k = xl1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((hu1) p((gv) obj2, (s22) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        hu1 hu1Var = new hu1(this.j, this.k, gvVar);
        hu1Var.i = obj;
        return hu1Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        s22 s22Var;
        boolean z = this.h;
        xl1 xl1Var = this.k;
        if (!z) {
            oa1.s(obj);
            s22 s22Var2 = (s22) this.i;
            u7 u7Var = new u7(xl1Var, (byte) 16);
            this.i = s22Var2;
            this.h = true;
            Object objC = f30.c(s22Var2, this.j, u7Var, this);
            sw swVar = sw.f;
            if (objC == swVar) {
                return swVar;
            }
            obj = objC;
            s22Var = s22Var2;
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s22Var = (s22) this.i;
            oa1.s(obj);
        }
        if (((eh1) obj) != null && (xl1Var.f & 9223372034707292159L) != 9205357640488583168L) {
            return f20.g;
        }
        eh1 eh1Var = (eh1) oo.g0(s22Var.j.x.a);
        if (!za1.j(eh1Var)) {
            return f20.i;
        }
        eh1Var.a();
        return f20.f;
    }
}
