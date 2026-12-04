package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class zd0 extends ql implements yd0, bp0, wd0 {
    public final byte l;

    /* JADX WARN: Multi-variable type inference failed */
    public zd0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.l = i;
    }

    @Override // defpackage.yd0
    public final int c() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zd0) {
            zd0 zd0Var = (zd0) obj;
            return this.i.equals(zd0Var.i) && this.j.equals(zd0Var.j) && sm.d(this.g, zd0Var.g) && f().equals(zd0Var.f());
        }
        if (!(obj instanceof zd0)) {
            return false;
        }
        bp0 bp0Var = this.f;
        if (bp0Var == null) {
            e();
            this.f = this;
            this = this;
        } else {
            r2 = bp0Var;
        }
        return obj.equals(r2);
    }

    public final int hashCode() {
        f();
        return this.j.hashCode() + hz1.f(f().hashCode() * 31, 31, this.i);
    }

    public final String toString() {
        bp0 bp0Var = this.f;
        if (bp0Var == null) {
            e();
            this.f = this;
            bp0Var = this;
        }
        if (bp0Var != this) {
            return bp0Var.toString();
        }
        String str = this.i;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : hz1.m("function ", str, " (Kotlin reflection is not available)");
    }

    public zd0(int i, Class cls, String str, String str2, int i2) {
        this(i, pl.f, cls, str, str2, i2);
    }
}
