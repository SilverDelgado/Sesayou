package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class of1 implements yz {
    public boolean f;

    public static void h(of1 of1Var, pf1 pf1Var, int i, int i2) {
        of1Var.f(pf1Var);
        pf1Var.k0(xl0.c((((long) i2) & 4294967295L) | (((long) i) << 32), pf1Var.j), 0.0f, null);
    }

    public static void i(of1 of1Var, pf1 pf1Var, long j) {
        of1Var.f(pf1Var);
        pf1Var.k0(xl0.c(j, pf1Var.j), 0.0f, null);
    }

    public static void j(of1 of1Var, pf1 pf1Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (of1Var.c() == mq0.f || of1Var.e() == 0) {
            of1Var.f(pf1Var);
            pf1Var.k0(xl0.c(j, pf1Var.j), 0.0f, null);
        } else {
            int iE = (of1Var.e() - pf1Var.f) - ((int) (j >> 32));
            of1Var.f(pf1Var);
            pf1Var.k0(xl0.c((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), pf1Var.j), 0.0f, null);
        }
    }

    public static void k(of1 of1Var, pf1 pf1Var, int i, int i2) {
        int i3 = qf1.b;
        rb1 rb1Var = rb1.l;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (of1Var.c() == mq0.f || of1Var.e() == 0) {
            of1Var.f(pf1Var);
            pf1Var.k0(xl0.c(j, pf1Var.j), 0.0f, rb1Var);
        } else {
            int iE = (of1Var.e() - pf1Var.f) - ((int) (j >> 32));
            of1Var.f(pf1Var);
            pf1Var.k0(xl0.c((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), pf1Var.j), 0.0f, rb1Var);
        }
    }

    public static void m(of1 of1Var, pf1 pf1Var, kd0 kd0Var) {
        of1Var.f(pf1Var);
        pf1Var.k0(xl0.c(0L, pf1Var.j), 0.0f, kd0Var);
    }

    public float a(sg0 sg0Var) {
        return Float.NaN;
    }

    public abstract mq0 c();

    public abstract int e();

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(pf1 pf1Var) {
        if (pf1Var instanceof b11) {
            ((b11) pf1Var).n(this.f);
        }
    }
}
