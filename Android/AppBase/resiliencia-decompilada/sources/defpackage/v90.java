package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class v90 extends t01 {
    public final f21 a;

    public v90(f21 f21Var) {
        this.a = f21Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new x90(this.a, 1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v90) {
            return sm.d(this.a, ((v90) obj).a);
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((x90) o01Var).J0(this.a);
    }

    public final int hashCode() {
        f21 f21Var = this.a;
        if (f21Var != null) {
            return f21Var.hashCode();
        }
        return 0;
    }
}
