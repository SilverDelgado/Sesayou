package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 {
    public static final wi0 g = new wi0(false, 0, true, 1, 1, ow0.h);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final ow0 f;

    public wi0(boolean z, int i, boolean z2, int i2, int i3, ow0 ow0Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = ow0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi0)) {
            return false;
        }
        wi0 wi0Var = (wi0) obj;
        return this.a == wi0Var.a && this.b == wi0Var.b && this.c == wi0Var.c && this.d == wi0Var.d && this.e == wi0Var.e && sm.d(this.f, wi0Var.f);
    }

    public final int hashCode() {
        return this.f.f.hashCode() + hz1.c(this.e, hz1.c(this.d, hz1.g(hz1.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) wa2.H(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) wi2.F(this.d)) + ", imeAction=" + ((Object) vi0.a(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f + ')';
    }
}
