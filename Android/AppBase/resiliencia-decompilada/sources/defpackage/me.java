package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class me extends t01 implements n01 {
    public final boolean a;
    public final kd0 b;

    public me(kd0 kd0Var, boolean z) {
        this.a = z;
        this.b = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new kv(this.a, false, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me)) {
            return false;
        }
        me meVar = (me) obj;
        return this.a == meVar.a && this.b == meVar.b;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        kv kvVar = (kv) o01Var;
        kvVar.t = this.a;
        kvVar.v = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
