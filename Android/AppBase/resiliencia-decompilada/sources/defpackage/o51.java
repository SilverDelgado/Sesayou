package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o51 {
    public d91 a;
    public List b;
    public List c;
    public boolean d;
    public a4 e;

    public o51(d91 d91Var, boolean z) {
        this.a = d91Var;
        t50 t50Var = t50.f;
        this.b = t50Var;
        this.c = t50Var;
        this.d = z;
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(m51 m51Var);

    public abstract void d(m51 m51Var);

    public final void e() {
        a4 a4Var = this.e;
        if (a4Var == null || !((r21) a4Var.h).h(this)) {
            return;
        }
        r51 r51Var = (r51) a4Var.g;
        if (equals(r51Var.f)) {
            if (r51Var.g == -1) {
                a();
            }
            r51Var.f = null;
            r51Var.g = 0;
            r51Var.h = null;
        }
        r51Var.d.remove(this);
        r51Var.e.remove(this);
        this.e = null;
        r51Var.b();
    }

    public final void f(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        a4 a4Var = this.e;
        if (a4Var != null) {
            ((r51) a4Var.g).b();
        }
    }
}
