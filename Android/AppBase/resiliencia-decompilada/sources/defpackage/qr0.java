package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qr0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qr0(rr0 rr0Var, Object obj, byte b) {
        this.a = b;
        this.b = rr0Var;
        this.c = obj;
    }

    public jr0 b() {
        rr0 rr0Var = this.b;
        dr0 dr0Var = (dr0) rr0Var.o.g(this.c);
        if (dr0Var != null) {
            return (jr0) rr0Var.k.g(dr0Var);
        }
        return null;
    }

    public final boolean c() {
        se1 se1Var;
        switch (this.a) {
            case 0:
                return true;
            default:
                jr0 jr0VarB = b();
                if (jr0VarB == null || (se1Var = jr0VarB.f) == null) {
                    return true;
                }
                return se1Var.c();
        }
    }

    private final void a() {
    }
}
