package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class la1 {
    public final int a;
    public final int b;

    public /* synthetic */ la1(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        sx1Var.a(ce0Var.c(0));
    }

    public be0 b(ce0 ce0Var) {
        return null;
    }

    public final String toString() {
        String strC = bm1.a(getClass()).c();
        return strC == null ? "" : strC;
    }

    public la1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
