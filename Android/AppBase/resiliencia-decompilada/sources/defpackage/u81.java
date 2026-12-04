package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u81 {
    public final Runnable a;
    public final u22 b = new u22(new v8((Object) this, (byte) 21));

    public u81(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(vb0 vb0Var, pu0 pu0Var) {
        vb0Var.getClass();
        final su0 su0VarG = pu0Var.g();
        if (su0VarG.h == iu0.f) {
            return;
        }
        o81 o81Var = new o81(vb0Var, new p81(vb0Var, pu0Var));
        vb0Var.a.add(o81Var);
        o81Var.g(false);
        a4.d(b().c, o81Var);
        final ty tyVar = new ty(o81Var, this, su0VarG);
        su0VarG.a(tyVar);
        vb0Var.c.add(new AutoCloseable() { // from class: q81
            @Override // java.lang.AutoCloseable
            public final void close() {
                su0VarG.f(tyVar);
            }
        });
    }

    public final s81 b() {
        return (s81) this.b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().c.f(new m81(onBackInvokedDispatcher, 0), 1);
        b().c.f(new m81(onBackInvokedDispatcher, 1000000), 0);
    }
}
