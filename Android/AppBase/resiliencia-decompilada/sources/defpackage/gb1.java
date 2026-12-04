package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gb1 implements pd0 {
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ cg2 i;
    public final /* synthetic */ f21 j;
    public final /* synthetic */ od0 k;
    public final /* synthetic */ w42 l;
    public final /* synthetic */ jw1 m;

    public gb1(String str, boolean z, boolean z2, cg2 cg2Var, f21 f21Var, od0 od0Var, w42 w42Var, jw1 jw1Var) {
        this.f = str;
        this.g = z;
        this.h = z2;
        this.i = cg2Var;
        this.j = f21Var;
        this.k = od0Var;
        this.l = w42Var;
        this.m = jw1Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        od0 od0Var = (od0) obj;
        he0 he0Var = (he0) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= he0Var.h(od0Var) ? 4 : 2;
        }
        if (he0Var.O(iIntValue & 1, (iIntValue & 19) != 18)) {
            v01 v01Var = v01.k;
            jw1 jw1Var = this.m;
            boolean z = this.g;
            f21 f21Var = this.j;
            w42 w42Var = this.l;
            v01Var.n(this.f, od0Var, z, this.h, this.i, f21Var, this.k, w42Var, null, tm0.R(-656940872, new fb1(z, f21Var, w42Var, jw1Var), he0Var), he0Var, (iIntValue << 3) & 112);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
