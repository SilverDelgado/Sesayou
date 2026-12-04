package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pf1 {
    public int f;
    public int g;
    public long h = 0;
    public long i = qf1.a;
    public long j = 0;

    public abstract int f0(q3 q3Var);

    public int g0() {
        return (int) (this.h & 4294967295L);
    }

    public int h0() {
        return (int) (this.h >> 32);
    }

    public Object j() {
        return null;
    }

    public final void j0() {
        this.f = za1.m((int) (this.h >> 32), du.j(this.i), du.h(this.i));
        int iM = za1.m((int) (this.h & 4294967295L), du.i(this.i), du.g(this.i));
        this.g = iM;
        int i = this.f;
        long j = this.h;
        this.j = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iM - ((int) (j & 4294967295L))) / 2)));
    }

    public abstract void k0(long j, float f, kd0 kd0Var);

    public final void l0(long j) {
        if (fm0.a(this.h, j)) {
            return;
        }
        this.h = j;
        j0();
    }

    public final void n0(long j) {
        if (du.b(this.i, j)) {
            return;
        }
        this.i = j;
        j0();
    }
}
