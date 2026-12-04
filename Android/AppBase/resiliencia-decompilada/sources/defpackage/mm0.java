package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mm0 {
    public final int a;
    public final int b;
    public final sk0 c;

    public mm0(int i, int i2, sk0 sk0Var) {
        this.a = i;
        this.b = i2;
        this.c = sk0Var;
        if (i < 0) {
            nk0.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        nk0.a("size should be > 0");
    }
}
