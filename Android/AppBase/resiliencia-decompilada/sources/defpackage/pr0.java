package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pr0 implements h12 {
    public final e21 a;
    public final /* synthetic */ rr0 b;
    public final /* synthetic */ Object c;

    public pr0(rr0 rr0Var, Object obj) {
        this.b = rr0Var;
        this.c = obj;
        int[] iArr = em0.a;
        this.a = new e21();
    }

    @Override // defpackage.h12
    public final void a() {
        this.b.g(this.c);
    }

    @Override // defpackage.h12
    public final void b(r41 r41Var) {
        o61 o61Var;
        dr0 dr0Var = (dr0) this.b.o.g(this.c);
        o01 o01Var = (dr0Var == null || (o61Var = dr0Var.J) == null) ? null : (o01) o61Var.g;
        if (o01Var == null || !o01Var.s) {
            return;
        }
        qa1.n(o01Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", r41Var);
    }

    @Override // defpackage.h12
    public final int c() {
        dr0 dr0Var = (dr0) this.b.o.g(this.c);
        if (dr0Var != null) {
            return ((f31) ((o21) dr0Var.n()).g).h;
        }
        return 0;
    }

    @Override // defpackage.h12
    public final void d(int i, long j) {
        rr0 rr0Var = this.b;
        dr0 dr0Var = (dr0) rr0Var.o.g(this.c);
        if (dr0Var == null || !dr0Var.H()) {
            return;
        }
        int i2 = ((f31) ((o21) dr0Var.n()).g).h;
        if (i < 0 || i >= i2) {
            kk0.d("Index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
        if (dr0Var.I()) {
            kk0.a("Pre-measure called on node that is not placed");
        }
        dr0 dr0Var2 = rr0Var.f;
        dr0Var2.u = true;
        ((b5) gr0.a(dr0Var)).v((dr0) ((o21) dr0Var.n()).get(i), j);
        dr0Var2.u = false;
        this.a.a(i);
    }
}
