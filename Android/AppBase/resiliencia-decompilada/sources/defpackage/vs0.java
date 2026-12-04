package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs0 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xs0 g;

    public /* synthetic */ vs0(xs0 xs0Var, byte b) {
        this.f = b;
        this.g = xs0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        xs0 xs0Var = this.g;
        switch (b) {
            case 0:
                mt0 mt0Var = xs0Var.u.b;
                return Float.valueOf((((gd1) mt0Var.e.b).g() * 500) + ((gd1) mt0Var.e.c).g());
            case 1:
                mt0 mt0Var2 = xs0Var.u.b;
                int iG = ((gd1) mt0Var2.e.b).g();
                int iG2 = ((gd1) mt0Var2.e.c).g();
                return Float.valueOf(mt0Var2.c() ? (iG * 500) + iG2 + 100.0f : (iG * 500) + iG2);
            default:
                mt0 mt0Var3 = xs0Var.u.b;
                int iG3 = (int) (mt0Var3.g().o == ua1.f ? mt0Var3.g().g() & 4294967295L : mt0Var3.g().g() >> 32);
                mt0 mt0Var4 = xs0Var.u.b;
                return Float.valueOf(iG3 - ((-mt0Var4.g().l) + mt0Var4.g().p));
        }
    }
}
