package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class op implements p01 {
    public final p01 a;
    public final p01 b;

    public op(p01 p01Var, p01 p01Var2) {
        this.a = p01Var;
        this.b = p01Var2;
    }

    @Override // defpackage.p01
    public final Object a(od0 od0Var, Object obj) {
        return this.b.a(od0Var, this.a.a(od0Var, obj));
    }

    @Override // defpackage.p01
    public final boolean b(kd0 kd0Var) {
        return this.a.b(kd0Var) && this.b.b(kd0Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof op)) {
            return false;
        }
        op opVar = (op) obj;
        return this.a.equals(opVar.a) && sm.d(this.b, opVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) a(ua.i, "")) + ']';
    }
}
