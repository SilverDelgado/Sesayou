package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zs implements kd2 {
    public final kd0 a;

    public zs(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.kd2
    public final Object a(xe1 xe1Var) {
        return this.a.k(xe1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zs) && this.a.equals(((zs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ')';
    }
}
