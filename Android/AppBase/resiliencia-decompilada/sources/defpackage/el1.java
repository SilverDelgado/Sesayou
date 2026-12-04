package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class el1 {
    public ss a;
    public int b;
    public be0 c;
    public od0 d;
    public int e;
    public m21 f;
    public x21 g;

    public el1(ss ssVar) {
        this.a = ssVar;
    }

    public final boolean a() {
        if (this.a != null) {
            be0 be0Var = this.c;
            if (be0Var != null ? be0Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final cn0 b(Object obj) {
        cn0 cn0VarS;
        ss ssVar = this.a;
        return (ssVar == null || (cn0VarS = ssVar.s(this, obj)) == null) ? cn0.f : cn0VarS;
    }

    public final void c() {
        ss ssVar = this.a;
        if (ssVar != null) {
            ssVar.t = true;
            ssVar.y.p();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }
}
