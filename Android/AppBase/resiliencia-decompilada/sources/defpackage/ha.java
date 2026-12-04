package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ha implements og2 {
    public final short a;
    public final String b;
    public final jd1 c = u71.m(zk0.e);
    public final jd1 d = u71.m(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public ha(String str, int i) {
        this.a = i;
        this.b = str;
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

    public final zk0 e() {
        return (zk0) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ha) {
            return this.a == ((ha) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(th2 th2Var, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            this.c.setValue(th2Var.a.h(s));
            f(th2Var.a.t(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.b);
        sb.append('(');
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().c);
        sb.append(", ");
        return hz1.o(sb, e().d, ')');
    }
}
