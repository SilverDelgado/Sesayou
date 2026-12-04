package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s21 extends qn1 implements od0 {
    public oe0 h;
    public t21 i;
    public long[] j;
    public int k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ t21 n;
    public final /* synthetic */ oe0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s21(t21 t21Var, oe0 oe0Var, gv gvVar) {
        super(2, gvVar);
        this.n = t21Var;
        this.o = oe0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((s21) p((gv) obj2, (ov1) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        s21 s21Var = new s21(this.n, this.o, gvVar);
        s21Var.m = obj;
        return s21Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        ov1 ov1Var;
        t21 t21Var;
        long[] jArr;
        int i;
        oe0 oe0Var;
        boolean z = this.l;
        if (!z) {
            oa1.s(obj);
            ov1Var = (ov1) this.m;
            t21Var = this.n;
            r21 r21Var = t21Var.g;
            jArr = r21Var.c;
            i = r21Var.e;
            oe0Var = this.o;
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.k;
            jArr = this.j;
            t21Var = this.i;
            oe0Var = this.h;
            ov1Var = (ov1) this.m;
            oa1.s(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return nc2.a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        oe0Var.g = i;
        Object obj2 = t21Var.g.b[i];
        this.m = ov1Var;
        this.h = oe0Var;
        this.i = t21Var;
        this.j = jArr;
        this.k = i2;
        this.l = true;
        ov1Var.b(obj2, this);
        return sw.f;
    }
}
