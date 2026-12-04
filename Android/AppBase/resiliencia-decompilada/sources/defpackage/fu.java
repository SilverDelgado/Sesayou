package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class fu extends t01 {
    public final kd0 a;

    public fu(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        gu guVar = new gu();
        guVar.v = this.a;
        return guVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fu) && ((fu) obj).a == this.a;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        gu guVar = (gu) o01Var;
        kd0 kd0Var = guVar.v;
        kd0 kd0Var2 = this.a;
        if (kd0Var2 != kd0Var) {
            guVar.v = kd0Var2;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
