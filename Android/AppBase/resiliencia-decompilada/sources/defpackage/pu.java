package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pu extends o01 implements ts, jq0 {
    public boolean A;
    public ua1 t;
    public final us1 u;
    public boolean v;
    public final is1 w;
    public boolean y;
    public final lj x = new lj((byte) 0);
    public long z = 0;

    public pu(ua1 ua1Var, us1 us1Var, boolean z, is1 is1Var) {
        this.t = ua1Var;
        this.u = us1Var;
        this.v = z;
        this.w = is1Var;
    }

    public static boolean F0(pu puVar, rl1 rl1Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = puVar.z;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jH0 = puVar.H0(rl1Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jH0 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jH0 & 4294967295L))) <= 0.5f;
    }

    public final float E0(vj vjVar, long j) {
        float f;
        rl1 rl1Var;
        int iCompare;
        if (fm0.a(this.z, 0L)) {
            return 0.0f;
        }
        f31 f31Var = this.x.a;
        int i = f31Var.h - 1;
        Object[] objArr = f31Var.f;
        if (i < objArr.length) {
            rl1Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                rl1 rl1Var2 = (rl1) ((mu) objArr[i]).a.a();
                if (rl1Var2 != null) {
                    long jC = rl1Var2.c();
                    long jG = wa2.G(this.z);
                    f = 0.0f;
                    int iOrdinal = this.t.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jC & 4294967295L)), Float.intBitsToFloat((int) (jG & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            dk.n();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jG >> 32)));
                    }
                    if (iCompare > 0) {
                        if (rl1Var != null) {
                            break;
                        }
                        rl1Var = rl1Var2;
                        break;
                    }
                    rl1Var = rl1Var2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            rl1Var = null;
        }
        if (rl1Var == null) {
            rl1 rl1Var3 = this.y ? (rl1) this.w.a() : null;
            if (rl1Var3 == null) {
                return f;
            }
            rl1Var = rl1Var3;
        }
        long jG2 = wa2.G(this.z);
        int iOrdinal2 = this.t.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = rl1Var.b;
            return vjVar.a(f2 - ((int) (j & 4294967295L)), rl1Var.d - f2, Float.intBitsToFloat((int) (jG2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = rl1Var.a;
            return vjVar.a(f3 - ((int) (j >> 32)), rl1Var.c - f3, Float.intBitsToFloat((int) (jG2 >> 32)));
        }
        dk.n();
        return f;
    }

    public final void G0(long j) {
        ys ysVar = xj.a;
        vj vjVar = (vj) wa2.i(this, ysVar);
        if (this.A) {
            nk0.c("launchAnimation called when previous animation was running");
        }
        ((vj) wa2.i(this, ysVar)).getClass();
        vj.a.getClass();
        wi2.v(s0(), null, new ou(this, new yc2(uj.b), vjVar, j, null), 1);
    }

    public final long H0(rl1 rl1Var, long j, long j2) {
        long jG = wa2.G(j);
        int iOrdinal = this.t.ordinal();
        if (iOrdinal == 0) {
            vj vjVar = (vj) wa2.i(this, xj.a);
            float f = rl1Var.b;
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(vjVar.a(f - ((int) (j2 & 4294967295L)), rl1Var.d - f, Float.intBitsToFloat((int) (jG & 4294967295L))))) & 4294967295L);
        }
        if (iOrdinal != 1) {
            dk.n();
            return 0L;
        }
        vj vjVar2 = (vj) wa2.i(this, xj.a);
        float f2 = rl1Var.a;
        return (((long) Float.floatToRawIntBits(vjVar2.a(f2 - ((int) (j2 >> 32)), rl1Var.c - f2, Float.intBitsToFloat((int) (jG >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }

    @Override // defpackage.jq0, defpackage.fz0
    public final void c(long j) {
        int iJ;
        long j2;
        long j3 = this.z;
        this.z = j;
        int iOrdinal = this.t.ordinal();
        if (iOrdinal == 0) {
            iJ = sm.j((int) (j & 4294967295L), (int) (j3 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                dk.n();
                return;
            }
            iJ = sm.j((int) (j >> 32), (int) (j3 >> 32));
        }
        if (iJ >= 0) {
            return;
        }
        if (this.v) {
            j2 = 0;
        } else {
            j2 = this.t == ua1.f ? ((long) (((int) (j3 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (j3 >> 32)) - ((int) (j >> 32)))) << 32;
        }
        long j4 = j2;
        rl1 rl1Var = (rl1) this.w.a();
        if (rl1Var == null || this.A || this.y || !F0(this, rl1Var, j3, 0L, 2) || F0(this, rl1Var, 0L, j4, 1)) {
            return;
        }
        this.y = true;
        G0(j4);
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }
}
