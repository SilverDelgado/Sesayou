package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ux1 {
    public ay1 a;
    public long b;
    public boolean c;
    public int d;

    public ux1(long j, ay1 ay1Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = ay1Var;
        this.b = j;
        xq1 xq1Var = dy1.a;
        if (j != 0) {
            ay1 ay1VarD = d();
            long j2 = ay1VarD.h;
            long[] jArr = ay1VarD.i;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = ay1VarD.g;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = ay1VarD.f;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (dy1.c) {
                iA = dy1.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(ux1 ux1Var) {
        dy1.b.z(ux1Var);
    }

    public final void a() {
        synchronized (dy1.c) {
            b();
            p();
        }
    }

    public void b() {
        dy1.d = dy1.d.b(g());
    }

    public abstract void c();

    public ay1 d() {
        return this.a;
    }

    public abstract kd0 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public kd0 i() {
        return null;
    }

    public final ux1 j() {
        ke keVar = dy1.b;
        ux1 ux1Var = (ux1) keVar.f();
        keVar.z(this);
        return ux1Var;
    }

    public void k() {
        dw1.D();
        throw null;
    }

    public void l() {
        dw1.D();
        throw null;
    }

    public void n(c02 c02Var) {
        xq1 xq1Var = dy1.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            dy1.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(ay1 ay1Var) {
        this.a = ay1Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract ux1 u(kd0 kd0Var);

    public void m() {
    }
}
