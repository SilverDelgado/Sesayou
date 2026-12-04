package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l61 extends y61 {
    public final o01 c;
    public final m3 d;
    public final kx0 e;
    public s61 f;
    public xg1 g;
    public boolean h;
    public boolean i;
    public boolean j;

    public l61(o01 o01Var) {
        this.c = o01Var;
        m3 m3Var = new m3((byte) 4);
        m3Var.c = new long[2];
        this.d = m3Var;
        this.e = new kx0(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x032b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // defpackage.y61
    public final boolean a(kx0 kx0Var, lq0 lq0Var, sk0 sk0Var, boolean z) {
        m3 m3Var;
        kx0 kx0Var2;
        Object obj;
        boolean z2;
        boolean z3;
        xg1 xg1Var;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        boolean zA = super.a(kx0Var, lq0Var, sk0Var, z);
        ?? M = this.c;
        boolean z6 = true;
        if (M.s) {
            ?? f31Var = 0;
            while (M != 0) {
                if (M instanceof ih1) {
                    this.f = to1.O((ih1) M, 16);
                } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                    o01 o01Var = ((oz) M).u;
                    int i3 = 0;
                    while (o01Var != null) {
                        if ((o01Var.h & 16) != 0) {
                            i3++;
                            if (i3 == 1) {
                                M = M;
                                f31Var = f31Var;
                                f31Var = f31Var;
                                M = o01Var;
                            } else {
                                if (f31Var == 0) {
                                    f31Var = new f31(new o01[16]);
                                }
                                if (M != 0) {
                                    f31Var.b(M);
                                    M = 0;
                                }
                                f31Var.b(o01Var);
                            }
                        } else {
                            M = M;
                            f31Var = f31Var;
                        }
                        o01Var = o01Var.k;
                        M = M;
                        f31Var = f31Var;
                    }
                    if (i3 == 1) {
                        M = M;
                        f31Var = f31Var;
                    } else {
                        M = M;
                        f31Var = f31Var;
                    }
                }
                M = to1.M(f31Var);
            }
            if (this.f != null) {
                int iH = kx0Var.h();
                int i4 = 0;
                while (true) {
                    m3Var = this.d;
                    kx0Var2 = this.e;
                    if (i4 >= iH) {
                        break;
                    }
                    long jE = kx0Var.e(i4);
                    eh1 eh1Var = (eh1) kx0Var.i(i4);
                    if (m3Var.b(jE)) {
                        boolean z7 = z6;
                        long j = eh1Var.g;
                        ArrayList arrayList = eh1Var.m;
                        long j2 = eh1Var.c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            t50 t50Var = t50.f;
                            ArrayList arrayList2 = new ArrayList((arrayList == null ? t50Var : arrayList).size());
                            List list = arrayList == null ? t50Var : arrayList;
                            int size = list.size();
                            int i5 = 0;
                            while (i5 < size) {
                                List list2 = list;
                                kg0 kg0Var = (kg0) list.get(i5);
                                kx0 kx0Var3 = kx0Var2;
                                long j3 = jE;
                                long j4 = kg0Var.b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long j5 = kg0Var.a;
                                    s61 s61Var = this.f;
                                    s61Var.getClass();
                                    arrayList2.add(new kg0(j5, s61Var.H(lq0Var, j4), kg0Var.c, kg0Var.d, kg0Var.e));
                                }
                                i5++;
                                size = size;
                                list = list2;
                                kx0Var2 = kx0Var3;
                                jE = j3;
                                eh1Var = eh1Var;
                            }
                            kx0 kx0Var4 = kx0Var2;
                            long j6 = jE;
                            s61 s61Var2 = this.f;
                            s61Var2.getClass();
                            long jH = s61Var2.H(lq0Var, j);
                            s61 s61Var3 = this.f;
                            s61Var3.getClass();
                            eh1 eh1Var2 = new eh1(eh1Var.a, eh1Var.b, s61Var3.H(lq0Var, j2), eh1Var.d, eh1Var.e, eh1Var.f, jH, eh1Var.h, eh1Var.i, arrayList2, eh1Var.j, eh1Var.k, eh1Var.l, eh1Var.n);
                            eh1 eh1Var3 = eh1Var.q;
                            if (eh1Var3 == null) {
                                eh1Var3 = eh1Var;
                            }
                            eh1Var2.q = eh1Var3;
                            eh1 eh1Var4 = eh1Var.q;
                            if (eh1Var4 != null) {
                                eh1Var = eh1Var4;
                            }
                            eh1Var2.q = eh1Var;
                            kx0Var4.f(j6, eh1Var2);
                        } else {
                            z5 = z7;
                        }
                    } else {
                        z5 = z6;
                    }
                    i4++;
                    iH = iH;
                    z6 = z5;
                    zA = zA;
                }
                boolean z8 = zA;
                boolean z9 = z6;
                if (kx0Var2.h() == 0) {
                    m3Var.b = 0;
                    this.a.g();
                    return z9;
                }
                int i6 = m3Var.b;
                while (true) {
                    i6--;
                    if (-1 >= i6) {
                        break;
                    }
                    long j7 = ((long[]) m3Var.c)[i6];
                    if (kx0Var.f) {
                        int i7 = kx0Var.i;
                        long[] jArr = kx0Var.g;
                        Object[] objArr = kx0Var.h;
                        int i8 = 0;
                        for (int i9 = 0; i9 < i7; i9++) {
                            Object obj2 = objArr[i9];
                            if (obj2 != vy0.m) {
                                if (i9 != i8) {
                                    jArr[i8] = jArr[i9];
                                    objArr[i8] = obj2;
                                    objArr[i9] = null;
                                }
                                i8++;
                            }
                        }
                        kx0Var.f = false;
                        kx0Var.i = i8;
                    }
                    if (sm.h(kx0Var.g, kx0Var.i, j7) < 0 && i6 < (i2 = m3Var.b)) {
                        int i10 = i2 - 1;
                        int i11 = i6;
                        while (i11 < i10) {
                            long[] jArr2 = (long[]) m3Var.c;
                            int i12 = i11 + 1;
                            jArr2[i11] = jArr2[i12];
                            i11 = i12;
                        }
                        m3Var.b--;
                    }
                }
                ArrayList arrayList3 = new ArrayList(kx0Var2.h());
                int iH2 = kx0Var2.h();
                for (int i13 = 0; i13 < iH2; i13++) {
                    arrayList3.add(kx0Var2.i(i13));
                }
                xg1 xg1Var2 = new xg1(arrayList3, sk0Var);
                int size2 = arrayList3.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList3.get(i14);
                    if (sk0Var.l(((eh1) obj).a)) {
                        break;
                    }
                    i14++;
                }
                eh1 eh1Var5 = (eh1) obj;
                if (eh1Var5 != null) {
                    boolean z10 = eh1Var5.d;
                    if (z) {
                        z2 = false;
                        z4 = this.i;
                        if (!z4 && (z10 || eh1Var5.h)) {
                            s61 s61Var4 = this.f;
                            s61Var4.getClass();
                            long j8 = s61Var4.h;
                            long j9 = eh1Var5.c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            int i15 = (int) (j8 >> 32);
                            z4 = !((fIntBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z9 : false) | (fIntBitsToFloat2 < 0.0f ? z9 : false) | (fIntBitsToFloat > ((float) i15) ? z9 : false) | (fIntBitsToFloat < 0.0f ? z9 : false));
                            this.i = z4;
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                        z4 = false;
                    }
                    boolean z11 = this.h;
                    if (z4 == z11 || !((i = xg1Var2.f) == 3 || i == 4 || i == 5)) {
                        int i16 = xg1Var2.f;
                        if (i16 == 4 && z11 && !this.j) {
                            xg1Var2.f = 3;
                        } else if (i16 == 5 && z4 && z10) {
                            xg1Var2.f = 3;
                        }
                    } else {
                        xg1Var2.f = z4 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z8 && xg1Var2.f == 3 && (xg1Var = this.g) != null) {
                    ?? r1 = xg1Var.a;
                    int size3 = r1.size();
                    ?? r4 = xg1Var2.a;
                    if (size3 != r4.size()) {
                        z3 = z9;
                        break;
                    }
                    int size4 = r4.size();
                    ?? r5 = z2;
                    while (true) {
                        if (r5 >= size4) {
                            z3 = z2;
                            break;
                        }
                        if (!x71.b(((eh1) r1.get(r5)).c, ((eh1) r4.get(r5)).c)) {
                            z3 = z9;
                            break;
                        }
                        r5++;
                    }
                } else {
                    z3 = z9;
                    break;
                }
                this.g = xg1Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // defpackage.y61
    public final void b(sk0 sk0Var) {
        super.b(sk0Var);
        xg1 xg1Var = this.g;
        if (xg1Var == null) {
            return;
        }
        this.h = this.i;
        List list = xg1Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            eh1 eh1Var = (eh1) list.get(i);
            boolean z = eh1Var.d;
            long j = eh1Var.a;
            boolean zL = sk0Var.l(j);
            boolean z2 = this.i;
            if ((!z && !zL) || (!z && !z2)) {
                this.d.m(j);
            }
        }
        this.i = false;
        this.j = xg1Var.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [f31] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [f31] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        f31 f31Var = this.a;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((l61) objArr[i2]).c();
        }
        ?? M = this.c;
        ?? f31Var2 = 0;
        while (M != 0) {
            if (M instanceof ih1) {
                ((ih1) M).f0();
            } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                o01 o01Var = ((oz) M).u;
                int i3 = 0;
                f31Var2 = f31Var2;
                M = M;
                while (o01Var != null) {
                    if ((o01Var.h & 16) != 0) {
                        i3++;
                        if (i3 == 1) {
                            f31Var2 = f31Var2;
                            M = o01Var;
                        } else {
                            if (f31Var2 == 0) {
                                f31Var2 = new f31(new o01[16]);
                            }
                            if (M != 0) {
                                f31Var2.b(M);
                                M = 0;
                            }
                            f31Var2.b(o01Var);
                        }
                    }
                    o01Var = o01Var.k;
                    f31Var2 = f31Var2;
                    M = M;
                }
                if (i3 == 1) {
                }
            }
            M = to1.M(f31Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(sk0 sk0Var) {
        dr0 dr0Var;
        kx0 kx0Var = this.e;
        boolean z = false;
        z = false;
        z = false;
        if (kx0Var.h() != 0) {
            o01 o01Var = this.c;
            if (o01Var.s) {
                s61 s61Var = o01Var.m;
                if ((s61Var == null || (dr0Var = s61Var.t) == null) ? false : dr0Var.I()) {
                    xg1 xg1Var = this.g;
                    xg1Var.getClass();
                    s61 s61Var2 = this.f;
                    s61Var2.getClass();
                    long j = s61Var2.h;
                    ?? M = o01Var;
                    ?? f31Var = 0;
                    while (M != 0) {
                        if (M instanceof ih1) {
                            ((ih1) M).H(xg1Var, yg1.h, j);
                        } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                            o01 o01Var2 = ((oz) M).u;
                            int i = 0;
                            while (o01Var2 != null) {
                                if ((o01Var2.h & 16) != 0) {
                                    i++;
                                    if (i == 1) {
                                        M = M;
                                        f31Var = f31Var;
                                        f31Var = f31Var;
                                        M = o01Var2;
                                    } else {
                                        if (f31Var == 0) {
                                            f31Var = new f31(new o01[16]);
                                        }
                                        if (M != 0) {
                                            f31Var.b(M);
                                            M = 0;
                                        }
                                        f31Var.b(o01Var2);
                                    }
                                } else {
                                    M = M;
                                    f31Var = f31Var;
                                }
                                o01Var2 = o01Var2.k;
                                M = M;
                                f31Var = f31Var;
                            }
                            if (i == 1) {
                                M = M;
                                f31Var = f31Var;
                            } else {
                                M = M;
                                f31Var = f31Var;
                            }
                        }
                        M = to1.M(f31Var);
                    }
                    if (o01Var.s) {
                        f31 f31Var2 = this.a;
                        Object[] objArr = f31Var2.f;
                        int i2 = f31Var2.h;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((l61) objArr[i3]).d(sk0Var);
                        }
                    }
                    z = true;
                }
            }
        }
        b(sk0Var);
        kx0Var.a();
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v3, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [f31] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [f31] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r6v10, types: [o01] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [f31] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [f31] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(sk0 sk0Var, boolean z) {
        dr0 dr0Var;
        if (this.e.h() == 0) {
            return false;
        }
        ?? M = this.c;
        if (M.s) {
            s61 s61Var = M.m;
            if ((s61Var == null || (dr0Var = s61Var.t) == null) ? false : dr0Var.I()) {
                xg1 xg1Var = this.g;
                xg1Var.getClass();
                s61 s61Var2 = this.f;
                s61Var2.getClass();
                long j = s61Var2.h;
                ?? M2 = M;
                ?? f31Var = 0;
                while (M2 != 0) {
                    if (M2 instanceof ih1) {
                        ((ih1) M2).H(xg1Var, yg1.f, j);
                    } else if ((M2.h & 16) != 0 && (M2 instanceof oz)) {
                        o01 o01Var = ((oz) M2).u;
                        int i = 0;
                        while (o01Var != null) {
                            if ((o01Var.h & 16) != 0) {
                                i++;
                                if (i == 1) {
                                    M2 = M2;
                                    f31Var = f31Var;
                                    f31Var = f31Var;
                                    M2 = o01Var;
                                } else {
                                    if (f31Var == 0) {
                                        f31Var = new f31(new o01[16]);
                                    }
                                    if (M2 != 0) {
                                        f31Var.b(M2);
                                        M2 = 0;
                                    }
                                    f31Var.b(o01Var);
                                }
                            } else {
                                M2 = M2;
                                f31Var = f31Var;
                            }
                            o01Var = o01Var.k;
                            M2 = M2;
                            f31Var = f31Var;
                        }
                        if (i == 1) {
                            M2 = M2;
                            f31Var = f31Var;
                        } else {
                            M2 = M2;
                            f31Var = f31Var;
                        }
                    }
                    M2 = to1.M(f31Var);
                }
                if (M.s) {
                    f31 f31Var2 = this.a;
                    Object[] objArr = f31Var2.f;
                    int i2 = f31Var2.h;
                    for (int i3 = 0; i3 < i2; i3++) {
                        l61 l61Var = (l61) objArr[i3];
                        this.f.getClass();
                        l61Var.e(sk0Var, z);
                    }
                }
                if (M.s) {
                    ?? f31Var3 = 0;
                    while (M != 0) {
                        if (M instanceof ih1) {
                            ((ih1) M).H(xg1Var, yg1.g, j);
                        } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                            o01 o01Var2 = ((oz) M).u;
                            int i4 = 0;
                            while (o01Var2 != null) {
                                if ((o01Var2.h & 16) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        M = M;
                                        f31Var3 = f31Var3;
                                        f31Var3 = f31Var3;
                                        M = o01Var2;
                                    } else {
                                        if (f31Var3 == 0) {
                                            f31Var3 = new f31(new o01[16]);
                                        }
                                        if (M != 0) {
                                            f31Var3.b(M);
                                            M = 0;
                                        }
                                        f31Var3.b(o01Var2);
                                    }
                                } else {
                                    M = M;
                                    f31Var3 = f31Var3;
                                }
                                o01Var2 = o01Var2.k;
                                M = M;
                                f31Var3 = f31Var3;
                            }
                            if (i4 == 1) {
                                M = M;
                                f31Var3 = f31Var3;
                            } else {
                                M = M;
                                f31Var3 = f31Var3;
                            }
                        }
                        M = to1.M(f31Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, q21 q21Var) {
        m3 m3Var = this.d;
        if (m3Var.b(j) && q21Var.g(this) < 0) {
            m3Var.m(j);
            this.e.g(j);
        }
        f31 f31Var = this.a;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((l61) objArr[i2]).f(j, q21Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ')';
    }
}
