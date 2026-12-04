package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ld2 implements og2 {
    public final String a;
    public final jd1 b;

    public ld2(il0 il0Var, String str) {
        this.a = str;
        this.b = u71.m(il0Var);
    }

    @Override // defpackage.og2
    public final int a(yz yzVar) {
        return e().d;
    }

    @Override // defpackage.og2
    public final int b(yz yzVar) {
        return e().b;
    }

    @Override // defpackage.og2
    public final int c(yz yzVar, mq0 mq0Var) {
        return e().c;
    }

    @Override // defpackage.og2
    public final int d(yz yzVar, mq0 mq0Var) {
        return e().a;
    }

    public final il0 e() {
        return (il0) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ld2) {
            return sm.d(e(), ((ld2) obj).e());
        }
        return false;
    }

    public final void f(il0 il0Var) {
        this.b.setValue(il0Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().c);
        sb.append(", bottom=");
        return hz1.o(sb, e().d, ')');
    }
}
