package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ox0 extends pf1 implements ez0, b11 {
    public lx0 k;
    public kd0 l;
    public rf1 m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final px0 q = new px0(this, 0);
    public oc r;
    public x21 s;

    public static void D0(s61 s61Var) {
        er0 er0Var;
        s61 s61Var2 = s61Var.u;
        dr0 dr0Var = s61Var.t;
        if (!sm.d(s61Var2 != null ? s61Var2.t : null, dr0Var)) {
            dr0Var.K.p.C.f();
            return;
        }
        v3 v3VarP = dr0Var.K.p.p();
        if (v3VarP == null || (er0Var = ((bz0) v3VarP).C) == null) {
            return;
        }
        er0Var.f();
    }

    public abstract ox0 A0();

    public abstract long B0();

    public final lx0 C0() {
        lx0 lx0Var = this.k;
        if (lx0Var != null) {
            return lx0Var;
        }
        lx0 lx0Var2 = new lx0(this);
        this.k = lx0Var2;
        return lx0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(y21 y21Var) {
        dr0 dr0Var;
        Object[] objArr = y21Var.b;
        long[] jArr = y21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (dr0Var = (dr0) ((fg2) objArr[(i << 3) + i3]).get()) != null) {
                        if (s()) {
                            dr0Var.S(false);
                        } else {
                            dr0Var.U(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract void F0();

    @Override // defpackage.ez0
    public final dz0 O(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            kk0.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new nx0(i, i2, map, kd0Var, kd0Var2, this);
    }

    @Override // defpackage.pf1
    public final int f0(q3 q3Var) {
        int iS0;
        if (!x0() || (iS0 = s0(q3Var)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = q3Var instanceof le2;
        long j = this.j;
        return iS0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    @Override // defpackage.b11
    public final void n(boolean z) {
        ox0 ox0VarA0 = A0();
        dr0 dr0VarY0 = ox0VarA0 != null ? ox0VarA0.y0() : null;
        if (sm.d(dr0VarY0, y0())) {
            this.n = z;
            return;
        }
        if ((dr0VarY0 != null ? dr0VarY0.K.d : null) != zq0.h) {
            if ((dr0VarY0 != null ? dr0VarY0.K.d : null) != zq0.i) {
                return;
            }
        }
        this.n = z;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(dr0 dr0Var, sg0 sg0Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        x21 x21Var = this.s;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (x21Var != null) {
            Object[] objArr = x21Var.c;
            long[] jArr3 = x21Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                y21 y21Var = (y21) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = y21Var.b;
                                long[] jArr4 = y21Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    dr0 dr0Var2 = (dr0) ((fg2) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (dr0Var2 != null) {
                                                        boolean zH = dr0Var2.H();
                                                        i4 = i8;
                                                        if (zH) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    y21Var.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        x21 x21Var2 = this.s;
        if (x21Var2 != null) {
            long[] jArr5 = x21Var2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((y21) x21Var2.c[i18]).g()) {
                                    x21Var2.m(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length3) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        x21 x21Var3 = this.s;
        if (x21Var3 == null) {
            x21Var3 = new x21();
            this.s = x21Var3;
        }
        Object objG = x21Var3.g(sg0Var);
        if (objG == null) {
            objG = new y21();
            x21Var3.n(sg0Var, objG);
        }
        ((y21) objG).k(new fg2(dr0Var));
    }

    @Override // defpackage.nm0
    public boolean s() {
        return false;
    }

    public abstract int s0(q3 q3Var);

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(rf1 rf1Var, long j, long j2) {
        char c;
        long j3;
        long j4;
        long j5;
        dr0 dr0Var;
        int i;
        char c2;
        long j6;
        ox0 ox0VarA0;
        sb1 snapshotObserver;
        x21 x21Var = this.s;
        oc ocVar = this.r;
        if (ocVar == null) {
            ocVar = new oc();
            this.r = ocVar;
        }
        oc ocVar2 = ocVar;
        pb1 pb1Var = y0().s;
        if (pb1Var != null && (snapshotObserver = ((b5) pb1Var).getSnapshotObserver()) != null) {
            snapshotObserver.a.c(rf1Var, u4.E, new mx0(this, j, j2, rf1Var));
        }
        boolean zS = s();
        y21 y21Var = (y21) ocVar2.f;
        y21 y21Var2 = (y21) ocVar2.g;
        int i2 = ocVar2.b;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) ocVar2.e)[i3];
            if (b == 3) {
                sg0 sg0Var = ((sg0[]) ocVar2.c)[i3];
                sg0Var.getClass();
                y21Var2.k(sg0Var);
            } else if (b != 0 && x21Var != null) {
                sg0 sg0Var2 = ((sg0[]) ocVar2.c)[i3];
                sg0Var2.getClass();
                y21 y21Var3 = (y21) x21Var.l(sg0Var2);
                if (y21Var3 != null) {
                    y21Var.j(y21Var3);
                }
            }
        }
        int i4 = ocVar2.b;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) ocVar2.e;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                sg0[] sg0VarArr = (sg0[]) ocVar2.c;
                sg0VarArr[i6 - i5] = sg0VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = ocVar2.b;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((sg0[]) ocVar2.c)[i8] = null;
        }
        ocVar2.b -= i5;
        ox0 ox0VarA1 = A0();
        Object[] objArr = y21Var2.b;
        long[] jArr = y21Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            sg0 sg0Var3 = (sg0) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            ox0 ox0Var = ox0VarA1 == null ? this : ox0VarA1;
                            i = i9;
                            ox0 ox0Var2 = ox0Var;
                            while (true) {
                                oc ocVar3 = ox0Var2.r;
                                if ((ocVar3 != null && kf.m0((sg0[]) ocVar3.c, sg0Var3) >= 0) || (ox0VarA0 = ox0Var2.A0()) == null) {
                                    break;
                                } else {
                                    ox0Var2 = ox0VarA0;
                                }
                            }
                            x21 x21Var2 = ox0Var2.s;
                            y21 y21Var4 = x21Var2 != null ? (y21) x21Var2.l(sg0Var3) : null;
                            if (y21Var4 != null) {
                                ox0Var.E0(y21Var4);
                            }
                        } else {
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                    }
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                i9 = 8;
            }
        } else {
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        y21Var2.b();
        Object[] objArr2 = y21Var.b;
        long[] jArr2 = y21Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (dr0Var = (dr0) ((fg2) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (zS) {
                                dr0Var.S(false);
                            } else {
                                dr0Var.U(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        y21Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[LOOP:0: B:11:0x001b->B:21:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EDGE_INSN: B:48:0x0055->B:22:0x0055 BREAK  A[LOOP:0: B:11:0x001b->B:21:0x0052], SYNTHETIC] */
    public final void u0(dz0 dz0Var) {
        long j;
        long j2;
        x21 x21Var = this.s;
        if (this.p) {
            return;
        }
        kd0 kd0VarD = dz0Var.d();
        if (kd0VarD != null) {
            boolean z = this.l != kd0VarD;
            if (z || !C0().f) {
                j = 0;
                j2 = 9223372034707292159L;
            } else {
                lq0 lq0VarW0 = w0();
                long jP = d91.P(lq0VarW0.c(0L));
                long jQ = lq0VarW0.Q();
                j2 = jP;
                j = jQ;
                z = (xl0.a(jP, C0().g) && fm0.a(jQ, C0().h)) ? false : true;
            }
            if (z) {
                rf1 rf1Var = this.m;
                if (rf1Var != null) {
                    rf1Var.f = dz0Var;
                } else {
                    rf1Var = new rf1(dz0Var, this);
                    this.m = rf1Var;
                }
                t0(rf1Var, j2, j);
                this.l = dz0Var.d();
                return;
            }
            return;
        }
        if (x21Var != null) {
            Object[] objArr = x21Var.c;
            long[] jArr = x21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j3 = jArr[i];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j3) < 128) {
                                E0((y21) objArr[(i << 3) + i3]);
                            }
                            j3 >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            x21Var.a();
        }
    }

    public abstract ox0 v0();

    public abstract lq0 w0();

    public abstract boolean x0();

    public abstract dr0 y0();

    public abstract dz0 z0();
}
