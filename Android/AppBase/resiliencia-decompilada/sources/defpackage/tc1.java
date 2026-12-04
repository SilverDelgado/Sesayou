package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tc1 implements tb {
    public final int a;
    public final int b;
    public final long c;
    public final m62 d;
    public final fg1 e;
    public final fv0 f;
    public final int g;
    public final int h;
    public final b72 i;

    public tc1(int i, int i2, long j, m62 m62Var, fg1 fg1Var, fv0 fv0Var, int i3, int i4, b72 b72Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = m62Var;
        this.e = fg1Var;
        this.f = fv0Var;
        this.g = i3;
        this.h = i4;
        this.i = b72Var;
        o72[] o72VarArr = n72.b;
        if (n72.a(j, n72.c)) {
            return;
        }
        if (n72.c(j) >= 0.0f) {
            return;
        }
        lk0.b("lineHeight can't be negative (" + n72.c(j) + ')');
    }

    public final tc1 a(tc1 tc1Var) {
        return tc1Var == null ? this : uc1.a(this, tc1Var.a, tc1Var.b, tc1Var.c, tc1Var.d, tc1Var.e, tc1Var.f, tc1Var.g, tc1Var.h, tc1Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc1)) {
            return false;
        }
        tc1 tc1Var = (tc1) obj;
        return this.a == tc1Var.a && this.b == tc1Var.b && n72.a(this.c, tc1Var.c) && sm.d(this.d, tc1Var.d) && sm.d(this.e, tc1Var.e) && sm.d(this.f, tc1Var.f) && this.g == tc1Var.g && this.h == tc1Var.h && sm.d(this.i, tc1Var.i);
    }

    public final int hashCode() {
        int iC = hz1.c(this.b, Integer.hashCode(this.a) * 31, 31);
        o72[] o72VarArr = n72.b;
        int iD = hz1.d(iC, 31, this.c);
        m62 m62Var = this.d;
        int iHashCode = (iD + (m62Var != null ? m62Var.hashCode() : 0)) * 31;
        fg1 fg1Var = this.e;
        int iHashCode2 = (iHashCode + (fg1Var != null ? fg1Var.hashCode() : 0)) * 31;
        fv0 fv0Var = this.f;
        int iC2 = hz1.c(this.h, hz1.c(this.g, (iHashCode2 + (fv0Var != null ? fv0Var.hashCode() : 0)) * 31, 31), 31);
        b72 b72Var = this.i;
        return iC2 + (b72Var != null ? b72Var.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) u32.a(this.a)) + ", textDirection=" + ((Object) u42.a(this.b)) + ", lineHeight=" + ((Object) n72.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) av0.a(this.g)) + ", hyphens=" + ((Object) li0.a(this.h)) + ", textMotion=" + this.i + ')';
    }
}
