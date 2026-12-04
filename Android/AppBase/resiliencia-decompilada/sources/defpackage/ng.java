package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ng {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public ng(m51 m51Var) {
        m51Var.getClass();
        float f = m51Var.c;
        float f2 = m51Var.d;
        float f3 = m51Var.b;
        int i = m51Var.a;
        long j = m51Var.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + ')';
    }
}
