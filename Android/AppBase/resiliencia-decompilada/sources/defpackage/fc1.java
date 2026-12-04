package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fc1 {
    public s7 a;
    public ii b;
    public float c = 1.0f;
    public mq0 d = mq0.f;

    public abstract void a(float f);

    public abstract void b(ii iiVar);

    public final void c(w30 w30Var, long j, float f, ii iiVar) {
        if (this.c != f) {
            a(f);
            this.c = f;
        }
        if (!sm.d(this.b, iiVar)) {
            b(iiVar);
            this.b = iiVar;
        }
        mq0 layoutDirection = w30Var.getLayoutDirection();
        if (this.d != layoutDirection) {
            this.d = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (w30Var.d() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((p1) w30Var.C().g).s(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    e(w30Var);
                }
            } finally {
                ((p1) w30Var.C().g).s(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
    }

    public abstract long d();

    public abstract void e(w30 w30Var);
}
