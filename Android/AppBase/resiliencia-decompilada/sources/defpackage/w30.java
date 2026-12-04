package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface w30 extends yz {
    static void E(w30 w30Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = r0(w30Var.d(), 0L);
        }
        w30Var.L(j, 0L, j2, (i & 64) != 0 ? 3 : 0);
    }

    static void F(fr0 fr0Var, ak akVar, long j, long j2, long j3, x30 x30Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j;
        long jR0 = (i & 4) != 0 ? r0(fr0Var.f.d(), j4) : j2;
        x30 x30Var2 = (i & 32) != 0 ? n70.a : x30Var;
        hm hmVar = fr0Var.f;
        int i2 = (int) (j4 >> 32);
        int i3 = (int) (j4 & 4294967295L);
        hmVar.f.c.j(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (jR0 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (jR0 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), hmVar.c(akVar, x30Var2, 1.0f, null, 3, 1));
    }

    static void K(fr0 fr0Var, d7 d7Var, ii iiVar) {
        hm hmVar = fr0Var.f;
        hmVar.f.c.a(d7Var, hmVar.c(null, n70.a, 1.0f, iiVar, 3, 1));
    }

    static void R(w30 w30Var, d7 d7Var, long j, long j2, float f, ii iiVar, int i, int i2) {
        w30Var.N(d7Var, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, iiVar, (i2 & 512) != 0 ? 1 : i);
    }

    static void T(fr0 fr0Var, ak akVar, long j, long j2, float f, x30 x30Var, int i) {
        long j3 = (i & 2) != 0 ? 0L : j;
        long jR0 = (i & 4) != 0 ? r0(fr0Var.f.d(), j3) : j2;
        float f2 = (i & 8) != 0 ? 1.0f : f;
        x30 x30Var2 = (i & 16) != 0 ? n70.a : x30Var;
        hm hmVar = fr0Var.f;
        int i2 = (int) (j3 >> 32);
        int i3 = (int) (j3 & 4294967295L);
        hmVar.f.c.p(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (jR0 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (jR0 & 4294967295L)) + Float.intBitsToFloat(i3), hmVar.c(akVar, x30Var2, f2, null, 3, 1));
    }

    static void b0(w30 w30Var, long j, float f, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = w30Var.V();
        }
        w30Var.q(f, j, j2);
    }

    static long r0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void t(w30 w30Var, a8 a8Var, ak akVar, float f, x02 x02Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        x30 x30Var = x02Var;
        if ((i & 8) != 0) {
            x30Var = n70.a;
        }
        w30Var.g(a8Var, akVar, f2, x30Var, (i & 32) != 0 ? 3 : 0);
    }

    ke C();

    void L(long j, long j2, long j3, int i);

    void N(d7 d7Var, long j, long j2, long j3, float f, ii iiVar, int i);

    default long V() {
        return ra1.f(C().q());
    }

    void W(a8 a8Var, long j, x30 x30Var);

    default long d() {
        return C().q();
    }

    void g(a8 a8Var, ak akVar, float f, x30 x30Var, int i);

    mq0 getLayoutDirection();

    void q(float f, long j, long j2);

    void q0(long j, float f, float f2, long j2, long j3, x30 x30Var);

    void v(long j, long j2, long j3, long j4);
}
