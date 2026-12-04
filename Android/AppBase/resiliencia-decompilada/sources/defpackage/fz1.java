package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fz1 extends tl0 {
    public int f;
    public final /* synthetic */ ez1 g;

    public fz1(ez1 ez1Var) {
        this.g = ez1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.g.f();
    }

    @Override // defpackage.tl0
    public final int nextInt() {
        int i = this.f;
        this.f = i + 1;
        return this.g.c(i);
    }
}
