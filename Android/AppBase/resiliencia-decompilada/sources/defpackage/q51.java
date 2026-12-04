package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q51 {
    public a4 a;
    public boolean b;

    public final void a() {
        a4 a4Var = this.a;
        if (a4Var == null) {
            dk.t("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            a4Var.g(this, null);
        }
        r51 r51Var = (r51) a4Var.g;
        r81 r81Var = (r81) a4Var.f;
        if (equals(r51Var.h) && -1 == r51Var.g) {
            o51 o51VarC = r51Var.f;
            if (o51VarC == null) {
                o51VarC = r51Var.c(-1);
            }
            r51Var.f = null;
            r51Var.g = 0;
            r51Var.h = null;
            if (o51VarC == null) {
                ((u81) r81Var.a).a.run();
            } else {
                o51VarC.b();
            }
            r51Var.a.h(null, s51.l);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
