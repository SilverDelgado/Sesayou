package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m61 {
    public o01 a;
    public int b;
    public f31 c;
    public f31 d;
    public boolean e;
    public final /* synthetic */ o61 f;

    public m61(o61 o61Var, o01 o01Var, int i, f31 f31Var, f31 f31Var2, boolean z) {
        this.f = o61Var;
        this.a = o01Var;
        this.b = i;
        this.c = f31Var;
        this.d = f31Var2;
        this.e = z;
    }

    public final boolean a(int i, int i2) {
        f31 f31Var = this.c;
        int i3 = this.b;
        n01 n01Var = (n01) f31Var.f[i + i3];
        n01 n01Var2 = (n01) this.d.f[i3 + i2];
        return sm.d(n01Var, n01Var2) || n01Var.getClass() == n01Var2.getClass();
    }
}
