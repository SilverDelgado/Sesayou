package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dy1 {
    public static final xq1 a = new xq1(8);
    public static final ke b = new ke((byte) 19);
    public static final Object c = new Object();
    public static ay1 d;
    public static long e;
    public static final yx1 f;
    public static final e7 g;
    public static List h;
    public static List i;
    public static final ue0 j;
    public static final rf k;

    static {
        ay1 ay1Var = ay1.j;
        d = ay1Var;
        e = 2L;
        yx1 yx1Var = new yx1();
        yx1Var.b = new long[16];
        yx1Var.c = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        yx1Var.d = iArr;
        f = yx1Var;
        e7 e7Var = new e7((byte) 5);
        e7Var.c = new int[16];
        e7Var.d = new hg2[16];
        g = e7Var;
        t50 t50Var = t50.f;
        h = t50Var;
        i = t50Var;
        long j2 = e;
        e = 1 + j2;
        ue0 ue0Var = new ue0(j2, ay1Var, null, new q2((byte) 18));
        d = d.e(ue0Var.b);
        j = ue0Var;
        k = new rf(0);
    }

    public static final ay1 a(ay1 ay1Var, long j2, long j3) {
        while (sm.k(j2, j3) < 0) {
            ay1Var = ay1Var.e(j2);
            j2++;
        }
        return ay1Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[LOOP:1: B:30:0x0056->B:43:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0093 A[EDGE_INSN: B:58:0x0093->B:44:0x0093 BREAK  A[LOOP:1: B:30:0x0056->B:43:0x0090], SYNTHETIC] */
    public static final Object b(kd0 kd0Var) {
        y21 y21Var;
        Object objU;
        ue0 ue0Var = j;
        synchronized (c) {
            try {
                y21Var = ue0Var.h;
                if (y21Var != null) {
                    k.addAndGet(1);
                }
                objU = u(ue0Var, kd0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (y21Var != null) {
            try {
                List list = h;
                kr1 kr1Var = new kr1(y21Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((od0) list.get(i2)).g(kr1Var, ue0Var);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            d();
            if (y21Var != null) {
                Object[] objArr = y21Var.b;
                long[] jArr = y21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((c02) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        e7 e7Var = g;
        int i2 = e7Var.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            hg2 hg2Var = ((hg2[]) e7Var.d)[i3];
            Object obj = hg2Var != null ? hg2Var.get() : null;
            if (obj != null && o((c02) obj)) {
                if (i4 != i3) {
                    ((hg2[]) e7Var.d)[i4] = hg2Var;
                    int[] iArr = (int[]) e7Var.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((hg2[]) e7Var.d)[i5] = null;
            ((int[]) e7Var.c)[i5] = 0;
        }
        if (i4 != i2) {
            e7Var.b = i4;
        }
    }

    public static final ux1 e(ux1 ux1Var, kd0 kd0Var, boolean z) {
        boolean z2 = ux1Var instanceof c31;
        if (z2 || ux1Var == null) {
            return new x92(z2 ? (c31) ux1Var : null, kd0Var, null, false, z);
        }
        return new y92(ux1Var, kd0Var, false, z);
    }

    public static final e02 f(e02 e02Var) {
        e02 e02VarR;
        ux1 ux1VarH = h();
        e02 e02VarR2 = r(e02Var, ux1VarH.g(), ux1VarH.d());
        if (e02VarR2 != null) {
            return e02VarR2;
        }
        synchronized (c) {
            ux1 ux1VarH2 = h();
            e02VarR = r(e02Var, ux1VarH2.g(), ux1VarH2.d());
        }
        if (e02VarR != null) {
            return e02VarR;
        }
        q();
        throw null;
    }

    public static final e02 g(e02 e02Var, ux1 ux1Var) {
        e02 e02VarR;
        e02 e02VarR2 = r(e02Var, ux1Var.g(), ux1Var.d());
        if (e02VarR2 != null) {
            return e02VarR2;
        }
        synchronized (c) {
            e02VarR = r(e02Var, ux1Var.g(), ux1Var.d());
        }
        if (e02VarR != null) {
            return e02VarR;
        }
        q();
        throw null;
    }

    public static final ux1 h() {
        ux1 ux1Var = (ux1) b.f();
        return ux1Var == null ? j : ux1Var;
    }

    public static final kd0 i(kd0 kd0Var, kd0 kd0Var2, boolean z) {
        if (!z) {
            kd0Var2 = null;
        }
        if (kd0Var == null || kd0Var2 == null || kd0Var == kd0Var2) {
            return kd0Var == null ? kd0Var2 : kd0Var;
        }
        return new by1(kd0Var, kd0Var2, (byte) 0);
    }

    public static final kd0 j(kd0 kd0Var, kd0 kd0Var2) {
        if (kd0Var == null || kd0Var2 == null || kd0Var == kd0Var2) {
            return kd0Var == null ? kd0Var2 : kd0Var;
        }
        return new by1(kd0Var, kd0Var2, (byte) 1);
    }

    public static final e02 k(e02 e02Var, c02 c02Var) {
        long j2 = e;
        yx1 yx1Var = f;
        if (yx1Var.a > 0) {
            j2 = yx1Var.b[0];
        }
        long j3 = j2 - 1;
        e02 e02Var2 = null;
        e02 e02Var3 = null;
        for (e02 e02VarA = c02Var.a(); e02VarA != null; e02VarA = e02VarA.b) {
            long j4 = e02VarA.a;
            if (j4 != 0) {
                if (j4 != 0 && sm.k(j4, j3) <= 0 && !ay1.j.c(j4)) {
                    if (e02Var3 != null) {
                        if (sm.k(e02VarA.a, e02Var3.a) >= 0) {
                            e02Var2 = e02Var3;
                            break;
                        }
                        break;
                    }
                    e02Var3 = e02VarA;
                }
            }
            e02Var2 = e02VarA;
            break;
        }
        if (e02Var2 != null) {
            e02Var2.a = Long.MAX_VALUE;
            return e02Var2;
        }
        e02 e02VarB = e02Var.b(Long.MAX_VALUE);
        e02VarB.b = c02Var.a();
        c02Var.c(e02VarB);
        return e02VarB;
    }

    public static final void l(ux1 ux1Var, c02 c02Var) {
        ux1Var.t(ux1Var.h() + 1);
        kd0 kd0VarI = ux1Var.i();
        if (kd0VarI != null) {
            kd0VarI.k(c02Var);
        }
    }

    public static final HashMap m(long j2, c31 c31Var, ay1 ay1Var) {
        long[] jArr;
        ay1 ay1Var2;
        long[] jArr2;
        int i2;
        int i3;
        e02 e02VarR;
        y21 y21VarX = c31Var.x();
        if (y21VarX != null) {
            long jG = c31Var.g();
            ay1 ay1VarD = c31Var.d().e(jG).d(c31Var.j);
            Object[] objArr = y21VarX.b;
            long[] jArr3 = y21VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                c02 c02Var = (c02) objArr[(i4 << 3) + i7];
                                e02 e02VarA = c02Var.a();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                e02 e02VarR2 = r(e02VarA, j2, ay1Var);
                                if (e02VarR2 != null && (e02VarR = r(e02VarA, jG, ay1VarD)) != null && !e02VarR2.equals(e02VarR)) {
                                    e02 e02VarR3 = r(e02VarA, jG, c31Var.d());
                                    if (e02VarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    e02 e02VarB = c02Var.b(e02VarR, e02VarR2, e02VarR3);
                                    if (e02VarB == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(e02VarR2, e02VarB);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            ay1VarD = ay1VarD;
                        }
                        jArr = jArr3;
                        ay1Var2 = ay1VarD;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        ay1Var2 = ay1VarD;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    ay1VarD = ay1Var2;
                }
            }
        }
        return null;
    }

    public static final e02 n(e02 e02Var, d02 d02Var, ux1 ux1Var, e02 e02Var2) {
        e02 e02VarK;
        if (ux1Var.f()) {
            ux1Var.n(d02Var);
        }
        long jG = ux1Var.g();
        if (e02Var2.a == jG) {
            return e02Var2;
        }
        synchronized (c) {
            e02VarK = k(e02Var, d02Var);
        }
        e02VarK.a = jG;
        if (e02Var2.a != 1) {
            ux1Var.n(d02Var);
        }
        return e02VarK;
    }

    public static final boolean o(c02 c02Var) {
        e02 e02Var;
        long j2 = e;
        yx1 yx1Var = f;
        if (yx1Var.a > 0) {
            j2 = yx1Var.b[0];
        }
        e02 e02Var2 = null;
        e02 e02VarA = null;
        int i2 = 0;
        for (e02 e02VarA2 = c02Var.a(); e02VarA2 != null; e02VarA2 = e02VarA2.b) {
            long j3 = e02VarA2.a;
            if (j3 != 0) {
                if (sm.k(j3, j2) >= 0) {
                    i2++;
                } else if (e02Var2 == null) {
                    i2++;
                    e02Var2 = e02VarA2;
                } else {
                    if (sm.k(e02VarA2.a, e02Var2.a) < 0) {
                        e02Var = e02Var2;
                        e02Var2 = e02VarA2;
                    } else {
                        e02Var = e02VarA2;
                    }
                    if (e02VarA == null) {
                        e02VarA = c02Var.a();
                        e02 e02Var3 = e02VarA;
                        while (true) {
                            if (e02VarA == null) {
                                e02VarA = e02Var3;
                                break;
                            }
                            if (sm.k(e02VarA.a, j2) >= 0) {
                                break;
                            }
                            if (sm.k(e02Var3.a, e02VarA.a) < 0) {
                                e02Var3 = e02VarA;
                            }
                            e02VarA = e02VarA.b;
                        }
                    }
                    e02Var2.a = 0L;
                    e02Var2.a(e02VarA);
                    e02Var2 = e02Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(c02 c02Var) {
        if (o(c02Var)) {
            e7 e7Var = g;
            int i2 = e7Var.b;
            int iIdentityHashCode = System.identityHashCode(c02Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = e7Var.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) e7Var.c)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        hg2 hg2Var = ((hg2[]) e7Var.d)[i6];
                        if (c02Var == (hg2Var != null ? hg2Var.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) e7Var.c)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = e7Var.b;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(e7Var.b + 1);
                                        break;
                                    }
                                    if (((int[]) e7Var.c)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    hg2 hg2Var2 = ((hg2[]) e7Var.d)[i6];
                                    if ((hg2Var2 != null ? hg2Var2.get() : null) == c02Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                hg2 hg2Var3 = ((hg2[]) e7Var.d)[i8];
                                if ((hg2Var3 != null ? hg2Var3.get() : null) == c02Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            hg2[] hg2VarArr = (hg2[]) e7Var.d;
            int length = hg2VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                hg2[] hg2VarArr2 = new hg2[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(hg2VarArr, i10, hg2VarArr2, i12, i2 - i10);
                System.arraycopy((hg2[]) e7Var.d, 0, hg2VarArr2, 0, i10);
                kf.Z(i12, i10, i2, (int[]) e7Var.c, iArr);
                kf.d0(0, i10, 6, (int[]) e7Var.c, iArr);
                e7Var.d = hg2VarArr2;
                e7Var.c = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(hg2VarArr, i10, hg2VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) e7Var.c;
                kf.Z(i13, i10, i2, iArr2, iArr2);
            }
            ((hg2[]) e7Var.d)[i10] = new hg2(c02Var);
            ((int[]) e7Var.c)[i10] = iIdentityHashCode;
            e7Var.b++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final e02 r(e02 e02Var, long j2, ay1 ay1Var) {
        e02 e02Var2 = null;
        while (e02Var != null) {
            long j3 = e02Var.a;
            if (j3 != 0 && sm.k(j3, j2) <= 0 && !ay1Var.c(j3) && (e02Var2 == null || sm.k(e02Var2.a, e02Var.a) < 0)) {
                e02Var2 = e02Var;
            }
            e02Var = e02Var.b;
        }
        if (e02Var2 != null) {
            return e02Var2;
        }
        return null;
    }

    public static final e02 s(e02 e02Var, c02 c02Var) {
        e02 e02VarR;
        ux1 ux1VarH = h();
        kd0 kd0VarE = ux1VarH.e();
        if (kd0VarE != null) {
            kd0VarE.k(c02Var);
        }
        e02 e02VarR2 = r(e02Var, ux1VarH.g(), ux1VarH.d());
        if (e02VarR2 != null) {
            return e02VarR2;
        }
        synchronized (c) {
            ux1 ux1VarH2 = h();
            e02 e02VarA = c02Var.a();
            e02VarA.getClass();
            e02VarR = r(e02VarA, ux1VarH2.g(), ux1VarH2.d());
            if (e02VarR == null) {
                q();
                throw null;
            }
        }
        return e02VarR;
    }

    public static final void t(int i2) {
        yx1 yx1Var = f;
        int i3 = yx1Var.d[i2];
        yx1Var.b(i3, yx1Var.a - 1);
        yx1Var.a--;
        long[] jArr = yx1Var.b;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (sm.k(jArr[i5], j2) <= 0) {
                break;
            }
            yx1Var.b(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = yx1Var.b;
        int i6 = yx1Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < yx1Var.a && sm.k(jArr2[i7], jArr2[i8]) < 0) {
                if (sm.k(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                yx1Var.b(i7, i3);
                i3 = i7;
            } else {
                if (sm.k(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                yx1Var.b(i8, i3);
                i3 = i8;
            }
        }
        yx1Var.d[i2] = yx1Var.e;
        yx1Var.e = i2;
    }

    public static final Object u(ue0 ue0Var, kd0 kd0Var) {
        long j2 = ue0Var.b;
        Object objK = kd0Var.k(d.b(j2));
        long j3 = e;
        e = 1 + j3;
        ay1 ay1VarB = d.b(j2);
        d = ay1VarB;
        ue0Var.b = j3;
        ue0Var.a = ay1VarB;
        ue0Var.g = 0;
        ue0Var.h = null;
        ue0Var.o();
        d = d.e(j3);
        return objK;
    }

    public static final void v(ux1 ux1Var) {
        long j2;
        if (d.c(ux1Var.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(ux1Var.g());
        sb.append(", disposed=");
        sb.append(ux1Var.c);
        sb.append(", applied=");
        c31 c31Var = ux1Var instanceof c31 ? (c31) ux1Var : null;
        sb.append(c31Var != null ? Boolean.valueOf(c31Var.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            yx1 yx1Var = f;
            j2 = yx1Var.a > 0 ? yx1Var.b[0] : -1L;
        }
        sb.append(j2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final e02 w(e02 e02Var, c02 c02Var, ux1 ux1Var) {
        e02 e02VarR;
        if (ux1Var.f()) {
            ux1Var.n(c02Var);
        }
        long jG = ux1Var.g();
        e02 e02VarR2 = r(e02Var, jG, ux1Var.d());
        if (e02VarR2 == null) {
            q();
            throw null;
        }
        if (e02VarR2.a == ux1Var.g()) {
            return e02VarR2;
        }
        synchronized (c) {
            e02VarR = r(c02Var.a(), jG, ux1Var.d());
            if (e02VarR == null) {
                q();
                throw null;
            }
            if (e02VarR.a != jG) {
                e02 e02VarK = k(e02VarR, c02Var);
                e02VarK.a(e02VarR);
                e02VarK.a = ux1Var.g();
                e02VarR = e02VarK;
            }
        }
        if (e02VarR2.a != 1) {
            ux1Var.n(c02Var);
        }
        return e02VarR;
    }
}
