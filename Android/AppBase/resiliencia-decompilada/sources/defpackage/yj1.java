package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yj1 extends ql implements hp0 {
    public final boolean l;

    public yj1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.l = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yj1) {
            yj1 yj1Var = (yj1) obj;
            return f().equals(yj1Var.f()) && this.i.equals(yj1Var.i) && this.j.equals(yj1Var.j) && sm.d(this.g, yj1Var.g);
        }
        if (obj instanceof hp0) {
            return obj.equals(h());
        }
        return false;
    }

    public final bp0 h() {
        if (this.l) {
            return this;
        }
        bp0 bp0Var = this.f;
        if (bp0Var != null) {
            return bp0Var;
        }
        bp0 bp0VarE = e();
        this.f = bp0VarE;
        return bp0VarE;
    }

    public final int hashCode() {
        return this.j.hashCode() + hz1.f(f().hashCode() * 31, 31, this.i);
    }

    public final String toString() {
        bp0 bp0VarH = h();
        return bp0VarH != this ? bp0VarH.toString() : hz1.p(new StringBuilder("property "), this.i, " (Kotlin reflection is not available)");
    }
}
