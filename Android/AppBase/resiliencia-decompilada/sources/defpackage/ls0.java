package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ls0 {
    public final Object a;
    public final ns0 b;
    public int d;
    public ls0 e;
    public boolean f;
    public int c = -1;
    public final jd1 g = u71.m(null);

    public ls0(Object obj, ns0 ns0Var) {
        this.a = obj;
        this.b = ns0Var;
    }

    public final ls0 a() {
        if (this.f) {
            nk0.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.f.add(this);
            ls0 ls0Var = (ls0) this.g.getValue();
            if (ls0Var != null) {
                ls0Var.a();
            } else {
                ls0Var = null;
            }
            this.e = ls0Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            nk0.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.f.remove(this);
            ls0 ls0Var = this.e;
            if (ls0Var != null) {
                ls0Var.b();
            }
            this.e = null;
        }
    }
}
