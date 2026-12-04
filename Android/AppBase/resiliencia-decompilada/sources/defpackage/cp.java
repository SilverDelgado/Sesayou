package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cp {
    public static final k40 a = new k40(new z2((byte) 5), (byte) 1);
    public static final k40 b = new k40(new z2((byte) 9), (byte) 1);

    public static final long a(ap apVar, long j) {
        long j2 = apVar.a;
        long j3 = apVar.U;
        long j4 = apVar.Q;
        long j5 = apVar.M;
        long j6 = apVar.q;
        int i = vo.h;
        if (yb2.a(j, j2)) {
            return apVar.b;
        }
        if (yb2.a(j, apVar.f)) {
            return apVar.g;
        }
        if (yb2.a(j, apVar.j)) {
            return apVar.k;
        }
        if (yb2.a(j, apVar.n)) {
            return apVar.o;
        }
        if (yb2.a(j, apVar.w)) {
            return apVar.x;
        }
        if (yb2.a(j, apVar.c)) {
            return apVar.d;
        }
        if (yb2.a(j, apVar.h)) {
            return apVar.i;
        }
        if (yb2.a(j, apVar.l)) {
            return apVar.m;
        }
        if (yb2.a(j, apVar.y)) {
            return apVar.z;
        }
        if (yb2.a(j, apVar.u)) {
            return apVar.v;
        }
        if (!yb2.a(j, apVar.p)) {
            if (yb2.a(j, apVar.r)) {
                return apVar.s;
            }
            if (!yb2.a(j, apVar.D) && !yb2.a(j, apVar.F) && !yb2.a(j, apVar.G) && !yb2.a(j, apVar.H) && !yb2.a(j, apVar.I) && !yb2.a(j, apVar.J) && !yb2.a(j, apVar.E)) {
                if (yb2.a(j, apVar.K) || yb2.a(j, apVar.L)) {
                    return j5;
                }
                if (yb2.a(j, apVar.O) || yb2.a(j, apVar.P)) {
                    return j4;
                }
                return (yb2.a(j, apVar.S) || yb2.a(j, apVar.T)) ? j3 : vo.g;
            }
        }
        return j6;
    }

    public static ap b(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        return new ap(j, (i & 2) != 0 ? wo.j : j2, (i & 4) != 0 ? wo.z : j3, (i & 8) != 0 ? wo.k : j4, (i & 16) != 0 ? wo.e : j5, j6, (i & 64) != 0 ? wo.n : j7, (i & 128) != 0 ? wo.D : j8, (i & 256) != 0 ? wo.o : j9, j10, (i & 1024) != 0 ? wo.t : j11, (i & 2048) != 0 ? wo.P : j12, (i & 4096) != 0 ? wo.u : j13, (i & 8192) != 0 ? wo.a : j14, (i & 16384) != 0 ? wo.g : j15, (i & 32768) != 0 ? wo.G : j16, (65536 & i) != 0 ? wo.r : j17, (131072 & i) != 0 ? wo.O : j18, (262144 & i) != 0 ? wo.s : j19, (524288 & i) != 0 ? j : j20, (1048576 & i) != 0 ? wo.f : j21, (2097152 & i) != 0 ? wo.d : j22, wo.b, wo.h, wo.c, wo.i, (67108864 & i) != 0 ? wo.x : j23, (134217728 & i) != 0 ? wo.y : j24, (268435456 & i) != 0 ? wo.C : j25, (536870912 & i) != 0 ? wo.H : j26, (i2 & 8) != 0 ? wo.N : j32, (1073741824 & i) != 0 ? wo.I : j27, (i & Integer.MIN_VALUE) != 0 ? wo.J : j28, (i2 & 1) != 0 ? wo.K : j29, (i2 & 2) != 0 ? wo.L : j30, (i2 & 4) != 0 ? wo.M : j31, (i2 & 16) != 0 ? wo.A : j33, (i2 & 32) != 0 ? wo.B : j34, (i2 & 64) != 0 ? wo.l : j35, (i2 & 128) != 0 ? wo.m : j36, (i2 & 256) != 0 ? wo.E : j37, (i2 & 512) != 0 ? wo.F : j38, (i2 & 1024) != 0 ? wo.p : j39, (i2 & 2048) != 0 ? wo.q : j40, (i2 & 4096) != 0 ? wo.Q : j41, (i2 & 8192) != 0 ? wo.R : j42, (i2 & 16384) != 0 ? wo.v : j43, (i2 & 32768) != 0 ? wo.w : j44);
    }

    public static final long c(ap apVar, bp bpVar) {
        switch (bpVar.ordinal()) {
            case 0:
                return apVar.n;
            case 1:
                return apVar.w;
            case 2:
                return apVar.y;
            case 3:
                return apVar.v;
            case 4:
                return apVar.e;
            case 5:
                return apVar.u;
            case 6:
                return apVar.o;
            case 7:
                return apVar.x;
            case EstadoUi.Error.$stable /* 8 */:
                return apVar.z;
            case 9:
                return apVar.b;
            case 10:
                return apVar.d;
            case 11:
                return apVar.M;
            case 12:
                return apVar.N;
            case 13:
                return apVar.g;
            case 14:
                return apVar.i;
            case ab1.f /* 15 */:
                return apVar.Q;
            case 16:
                return apVar.R;
            case 17:
                return apVar.q;
            case 18:
                return apVar.s;
            case 19:
                return apVar.k;
            case 20:
                return apVar.m;
            case 21:
                return apVar.U;
            case 22:
                return apVar.V;
            case 23:
                return apVar.A;
            case 24:
                return apVar.B;
            case 25:
                return apVar.a;
            case 26:
                return apVar.c;
            case 27:
                return apVar.K;
            case 28:
                return apVar.L;
            case 29:
                return apVar.C;
            case 30:
                return apVar.f;
            case 31:
                return apVar.h;
            case 32:
                return apVar.O;
            case 33:
                return apVar.P;
            case 34:
                return apVar.p;
            case 35:
                return apVar.D;
            case 36:
                return apVar.F;
            case 37:
                return apVar.G;
            case 38:
                return apVar.H;
            case 39:
                return apVar.I;
            case 40:
                return apVar.J;
            case 41:
                return apVar.E;
            case 42:
                return apVar.t;
            case 43:
                return apVar.r;
            case 44:
                return apVar.j;
            case 45:
                return apVar.l;
            case 46:
                return apVar.S;
            case 47:
                return apVar.T;
            default:
                dk.n();
                return 0L;
        }
    }

    public static ap d(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        long j45 = (i & 1) != 0 ? yo.z : j;
        return new ap(j45, (i & 2) != 0 ? yo.j : j2, (i & 4) != 0 ? yo.A : j3, (i & 8) != 0 ? yo.k : j4, (i & 16) != 0 ? yo.e : j5, (i & 32) != 0 ? yo.E : j6, (i & 64) != 0 ? yo.n : j7, (i & 128) != 0 ? yo.F : j8, (i & 256) != 0 ? yo.o : j9, (i & 512) != 0 ? yo.R : j10, (i & 1024) != 0 ? yo.t : j11, (i & 2048) != 0 ? yo.S : j12, (i & 4096) != 0 ? yo.u : j13, (i & 8192) != 0 ? yo.a : j14, (i & 16384) != 0 ? yo.g : j15, (i & 32768) != 0 ? yo.I : j16, (65536 & i) != 0 ? yo.r : j17, (131072 & i) != 0 ? yo.Q : j18, (262144 & i) != 0 ? yo.s : j19, (524288 & i) != 0 ? j45 : j20, (1048576 & i) != 0 ? yo.f : j21, (2097152 & i) != 0 ? yo.d : j22, yo.b, yo.h, yo.c, yo.i, (67108864 & i) != 0 ? yo.x : j23, (134217728 & i) != 0 ? yo.y : j24, (268435456 & i) != 0 ? yo.D : j25, (536870912 & i) != 0 ? yo.J : j26, (i2 & 8) != 0 ? yo.P : j32, (1073741824 & i) != 0 ? yo.K : j27, (i & Integer.MIN_VALUE) != 0 ? yo.L : j28, (i2 & 1) != 0 ? yo.M : j29, (i2 & 2) != 0 ? yo.N : j30, (i2 & 4) != 0 ? yo.O : j31, (i2 & 16) != 0 ? yo.B : j33, (i2 & 32) != 0 ? yo.C : j34, (i2 & 64) != 0 ? yo.l : j35, (i2 & 128) != 0 ? yo.m : j36, (i2 & 256) != 0 ? yo.G : j37, (i2 & 512) != 0 ? yo.H : j38, (i2 & 1024) != 0 ? yo.p : j39, (i2 & 2048) != 0 ? yo.q : j40, (i2 & 4096) != 0 ? yo.T : j41, (i2 & 8192) != 0 ? yo.U : j42, (i2 & 16384) != 0 ? yo.v : j43, (i2 & 32768) != 0 ? yo.w : j44);
    }
}
