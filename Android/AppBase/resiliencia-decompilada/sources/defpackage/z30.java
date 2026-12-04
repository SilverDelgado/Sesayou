package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class z30 extends t01 {
    public final kd0 a;

    public z30(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new gl(new hl(), this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z30) {
            return this.a == ((z30) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        gl glVar = (gl) o01Var;
        glVar.v = this.a;
        glVar.E0();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
