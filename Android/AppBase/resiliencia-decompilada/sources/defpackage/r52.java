package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r52 {
    public static final c81 g;
    public final fd1 a;
    public final fd1 b = new fd1(0.0f);
    public final gd1 c = new gd1(0);
    public rl1 d = rl1.e;
    public long e = d72.b;
    public final jd1 f;

    static {
        tq1 tq1Var = new tq1((byte) 29);
        xq1 xq1Var = new xq1((byte) 18);
        u7 u7Var = new u7(tq1Var, (byte) 9);
        wa2.f(1, xq1Var);
        g = new c81(u7Var, xq1Var, (byte) 8);
    }

    public r52(ua1 ua1Var, float f) {
        this.a = new fd1(f);
        this.f = new jd1(ua1Var, v01.w);
    }

    public final void a(ua1 ua1Var, rl1 rl1Var, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.h(f2);
        float f3 = rl1Var.a;
        float f4 = rl1Var.b;
        rl1 rl1Var2 = this.d;
        float f5 = rl1Var2.a;
        fd1 fd1Var = this.a;
        if (f3 != f5 || f4 != rl1Var2.b) {
            boolean z = ua1Var == ua1.f;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? rl1Var.d : rl1Var.c;
            float fG = fd1Var.g();
            float f7 = i;
            float f8 = fG + f7;
            if (f6 <= f8 && (f3 >= fG || f6 - f3 <= f7)) {
                f = (f3 >= fG || f6 - f3 > f7) ? 0.0f : f3 - fG;
            } else {
                f = f6 - f8;
            }
            fd1Var.h(fd1Var.g() + f);
            this.d = rl1Var;
        }
        fd1Var.h(za1.l(fd1Var.g(), 0.0f, f2));
        this.c.h(i);
    }
}
