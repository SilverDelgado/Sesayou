package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m51 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public m51(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m51.class == obj.getClass()) {
            m51 m51Var = (m51) obj;
            return this.c == m51Var.c && this.d == m51Var.d && this.b == m51Var.b && this.a == m51Var.a && this.e == m51Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + hz1.c(this.a, hz1.b(this.b, hz1.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
