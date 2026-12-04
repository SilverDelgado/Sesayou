package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mc2 implements og2 {
    public final og2 a;
    public final og2 b;

    public mc2(og2 og2Var, og2 og2Var2) {
        this.a = og2Var;
        this.b = og2Var2;
    }

    @Override // defpackage.og2
    public final int a(yz yzVar) {
        return Math.max(this.a.a(yzVar), this.b.a(yzVar));
    }

    @Override // defpackage.og2
    public final int b(yz yzVar) {
        return Math.max(this.a.b(yzVar), this.b.b(yzVar));
    }

    @Override // defpackage.og2
    public final int c(yz yzVar, mq0 mq0Var) {
        return Math.max(this.a.c(yzVar, mq0Var), this.b.c(yzVar, mq0Var));
    }

    @Override // defpackage.og2
    public final int d(yz yzVar, mq0 mq0Var) {
        return Math.max(this.a.d(yzVar, mq0Var), this.b.d(yzVar, mq0Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc2)) {
            return false;
        }
        mc2 mc2Var = (mc2) obj;
        return sm.d(mc2Var.a, this.a) && sm.d(mc2Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
