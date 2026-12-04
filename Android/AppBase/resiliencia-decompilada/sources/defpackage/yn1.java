package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yn1 implements yz {
    public int f;
    public float g = 1.0f;
    public float h = 1.0f;
    public float i = 1.0f;
    public float j;
    public long k;
    public long l;
    public float m;
    public long n;
    public jw1 o;
    public boolean p;
    public long q;
    public yz r;
    public mq0 s;
    public byte t;
    public za1 u;

    public yn1() {
        long j = ff0.a;
        this.k = j;
        this.l = j;
        this.m = 8.0f;
        this.n = g92.b;
        this.o = sm.j;
        this.q = 9205357640488583168L;
        this.r = wi2.e();
        this.s = mq0.f;
        this.t = (byte) 3;
    }

    public final void a() {
        h(1.0f);
        i(1.0f);
        c(1.0f);
        j(0.0f);
        long j = ff0.a;
        e(j);
        m(j);
        if (this.m != 8.0f) {
            this.f |= 2048;
            this.m = 8.0f;
        }
        n(g92.b);
        k(sm.j);
        f(false);
        if (this.t != 3) {
            this.f |= 524288;
            this.t = (byte) 3;
        }
        this.q = 9205357640488583168L;
        this.u = null;
        this.f = 0;
    }

    @Override // defpackage.yz
    public final float b() {
        return this.r.b();
    }

    public final void c(float f) {
        if (this.i == f) {
            return;
        }
        this.f |= 4;
        this.i = f;
    }

    public final void e(long j) {
        long j2 = this.k;
        int i = vo.h;
        if (yb2.a(j2, j)) {
            return;
        }
        this.f |= 64;
        this.k = j;
    }

    public final void f(boolean z) {
        if (this.p != z) {
            this.f |= 16384;
            this.p = z;
        }
    }

    public final void h(float f) {
        if (this.g == f) {
            return;
        }
        this.f |= 1;
        this.g = f;
    }

    public final void i(float f) {
        if (this.h == f) {
            return;
        }
        this.f |= 2;
        this.h = f;
    }

    public final void j(float f) {
        if (this.j == f) {
            return;
        }
        this.f |= 32;
        this.j = f;
    }

    public final void k(jw1 jw1Var) {
        if (sm.d(this.o, jw1Var)) {
            return;
        }
        this.f |= 8192;
        this.o = jw1Var;
    }

    @Override // defpackage.yz
    public final float l() {
        return this.r.l();
    }

    public final void m(long j) {
        long j2 = this.l;
        int i = vo.h;
        if (yb2.a(j2, j)) {
            return;
        }
        this.f |= 128;
        this.l = j;
    }

    public final void n(long j) {
        if (g92.a(this.n, j)) {
            return;
        }
        this.f |= 4096;
        this.n = j;
    }
}
