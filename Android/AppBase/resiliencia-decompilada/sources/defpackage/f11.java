package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f11 {
    public final long a;
    public final long b;
    public final boolean c;

    public f11(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final f11 a(f11 f11Var) {
        return new f11(x71.e(this.a, f11Var.a), Math.max(this.b, f11Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f11)) {
            return false;
        }
        f11 f11Var = (f11) obj;
        return x71.b(this.a, f11Var.a) && this.b == f11Var.b && this.c == f11Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + hz1.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + ((Object) x71.g(this.a)) + ", timeMillis=" + this.b + ", shouldApplyImmediately=" + this.c + ')';
    }
}
