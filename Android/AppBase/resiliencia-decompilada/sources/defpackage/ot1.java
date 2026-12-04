package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 extends m22 implements kd0 {
    public boolean j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ rt1 m;
    public final /* synthetic */ r92 n;
    public final /* synthetic */ float o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot1(Object obj, Object obj2, rt1 rt1Var, r92 r92Var, float f, gv gvVar) {
        super(1, gvVar);
        this.k = obj;
        this.l = obj2;
        this.m = rt1Var;
        this.n = r92Var;
        this.o = f;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        r92 r92Var = this.n;
        float f = this.o;
        return new ot1(this.k, this.l, this.m, r92Var, f, (gv) obj).s(nc2.a);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        if (!z) {
            oa1.s(obj);
            nt1 nt1Var = new nt1(this.k, this.l, this.m, this.n, this.o, null);
            this.j = true;
            Object objR = p5.r(nt1Var, this);
            sw swVar = sw.f;
            if (objR == swVar) {
                return swVar;
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        return nc2.a;
    }
}
