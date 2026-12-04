package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ji extends t01 {
    public final kd0 a;

    public ji(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new ki(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ji) {
            return this.a == ((ji) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        s61 s61Var;
        ki kiVar = (ki) o01Var;
        kd0 kd0Var = this.a;
        kiVar.t = kd0Var;
        if (kiVar.f.s && (s61Var = to1.O(kiVar, 2).u) != null) {
            s61Var.q1(kd0Var, true);
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
