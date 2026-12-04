package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 extends za1 {
    public final yo1 a;
    public final a8 b;

    public ya1(yo1 yo1Var) {
        a8 a8VarA;
        this.a = yo1Var;
        if (za1.E(yo1Var)) {
            a8VarA = null;
        } else {
            a8VarA = c8.a();
            a8.b(a8VarA, yo1Var);
        }
        this.b = a8VarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ya1) {
            return this.a.equals(((ya1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.za1
    public final rl1 v() {
        yo1 yo1Var = this.a;
        return new rl1(yo1Var.a, yo1Var.b, yo1Var.c, yo1Var.d);
    }
}
