package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z60 implements og2 {
    public final og2 a;
    public final og2 b;

    public z60(og2 og2Var, og2 og2Var2) {
        this.a = og2Var;
        this.b = og2Var2;
    }

    @Override // defpackage.og2
    public final int a(yz yzVar) {
        int iA = this.a.a(yzVar) - this.b.a(yzVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.og2
    public final int b(yz yzVar) {
        int iB = this.a.b(yzVar) - this.b.b(yzVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.og2
    public final int c(yz yzVar, mq0 mq0Var) {
        int iC = this.a.c(yzVar, mq0Var) - this.b.c(yzVar, mq0Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.og2
    public final int d(yz yzVar, mq0 mq0Var) {
        int iD = this.a.d(yzVar, mq0Var) - this.b.d(yzVar, mq0Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z60)) {
            return false;
        }
        z60 z60Var = (z60) obj;
        return sm.d(z60Var.a, this.a) && sm.d(z60Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
