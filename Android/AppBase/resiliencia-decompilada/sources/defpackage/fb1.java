package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fb1 implements od0 {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f21 g;
    public final /* synthetic */ w42 h;
    public final /* synthetic */ jw1 i;

    public fb1(boolean z, f21 f21Var, w42 w42Var, jw1 jw1Var) {
        this.f = z;
        this.g = f21Var;
        this.h = w42Var;
        this.i = jw1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            v01.k.m(this.f, this.g, null, this.h, this.i, 0.0f, 0.0f, he0Var, 100663296, 200);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
