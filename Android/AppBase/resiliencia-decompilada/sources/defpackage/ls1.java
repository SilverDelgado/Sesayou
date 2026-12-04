package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ls1 extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ ms1 k;
    public final /* synthetic */ float l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(ms1 ms1Var, float f, float f2, gv gvVar) {
        super(2, gvVar);
        this.k = ms1Var;
        this.l = f;
        this.m = f2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ls1) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new ls1(this.k, this.l, this.m, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        if (!z) {
            oa1.s(obj);
            us1 us1Var = this.k.S;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.l)) << 32) | (((long) Float.floatToRawIntBits(this.m)) & 4294967295L);
            this.j = true;
            Object objB = gs1.b(us1Var, jFloatToRawIntBits, this);
            sw swVar = sw.f;
            if (objB == swVar) {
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
