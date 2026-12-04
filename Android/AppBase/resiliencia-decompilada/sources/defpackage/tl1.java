package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tl1 {
    public final b5 a;
    public final e7 b;
    public final c82 c;
    public final q21 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public l4 h;
    public long i;
    public final g8 j;
    public final w21 k;

    public tl1(b5 b5Var) {
        this.a = b5Var;
        e7 e7Var = new e7((byte) 4);
        e7Var.c = new long[192];
        e7Var.d = new long[192];
        this.b = e7Var;
        this.c = new c82();
        this.d = new q21();
        this.i = -1L;
        this.j = new g8(this, (byte) 14);
        this.k = new w21();
    }

    public static boolean c(s61 s61Var) {
        ob1 ob1Var = s61Var.Q;
        return (ob1Var == null || yi.F(((ef0) ob1Var).b())) ? false : true;
    }

    public static long e(dr0 dr0Var) {
        o61 o61Var = dr0Var.J;
        s61 s61Var = (s61) o61Var.e;
        long jC = 0;
        for (s61 s61Var2 = (qk0) o61Var.d; s61Var2 != null && s61Var2 != s61Var; s61Var2 = s61Var2.v) {
            if (c(s61Var2)) {
                return 9223372034707292159L;
            }
            jC = xl0.c(jC, s61Var2.E);
        }
        return jC;
    }

    public static void h(dr0 dr0Var) {
        if (!dr0Var.h || c((s61) dr0Var.J.e)) {
            return;
        }
        dr0Var.h = false;
        if (dr0Var.j) {
            dr0Var.i = e(dr0Var);
            dr0Var.j = false;
        }
        if (xl0.a(dr0Var.i, 9223372034707292159L)) {
            return;
        }
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            h((dr0) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0242  */
    /* JADX WARN: Code duplicated, block: B:103:0x024b A[LOOP:11: B:102:0x0249->B:103:0x024b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0256 A[LOOP:9: B:95:0x0225->B:107:0x0256, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x025d A[ADDED_TO_REGION, LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_START, PHI: r1
  0x025d: PHI (r1v8 b82) = (r1v7 b82), (r1v9 b82) binds: [B:109:0x025b, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x025f A[LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x026a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0259 A[EDGE_INSN: B:136:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0259 A[EDGE_INSN: B:137:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189 A[ADDED_TO_REGION, LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_START, PHI: r3
  0x0189: PHI (r3v6 b82) = (r3v5 b82), (r3v7 b82) binds: [B:72:0x0187, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x018b A[LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:94:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        b82 b82Var;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        b82 b82Var2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        b82 b82Var3;
        long[] jArr4;
        long j9;
        long j10;
        l4 l4Var = this.h;
        if (l4Var != null) {
            this.a.removeCallbacks(l4Var);
            this.h = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.e;
        boolean z3 = z2 || this.f;
        e7 e7Var = this.b;
        boolean z4 = true;
        c82 c82Var = this.c;
        if (z2) {
            this.e = false;
            q21 q21Var = this.d;
            Object[] objArr2 = q21Var.a;
            int i9 = q21Var.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((zc0) objArr2[i10]).a();
            }
            long[] jArr5 = (long[]) e7Var.c;
            int i11 = e7Var.b;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    b82 b82Var4 = (b82) c82Var.a.b(((int) j11) & 33554431);
                    while (b82Var4 != null) {
                        b82 b82Var5 = b82Var4.d;
                        boolean z6 = z3;
                        long j14 = b82Var4.g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        b82Var4.e = j12;
                        b82Var4.f = j13;
                        if (z7) {
                            b82Var4.g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            b82Var4.a(j9, j10, c82Var.d, c82Var.e, c82Var.g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        b82Var4 = b82Var5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) e7Var.c;
            int i14 = e7Var.b;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.f) {
            this.f = false;
            long j15 = c82Var.d;
            long j16 = c82Var.e;
            float[] fArr2 = c82Var.g;
            d21 d21Var = c82Var.a;
            j2 = 128;
            Object[] objArr3 = d21Var.c;
            long[] jArr7 = d21Var.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    e7Var = e7Var;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                b82 b82Var6 = (b82) objArr3[(i17 << 3) + i21];
                                while (b82Var6 != null) {
                                    c82Var.a(b82Var6, j17, j16, fArr2, jCurrentTimeMillis);
                                    b82Var6 = b82Var6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    e7Var = e7Var;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = c82Var.d;
                j8 = c82Var.e;
                fArr = c82Var.g;
                b82Var3 = c82Var.b;
                if (b82Var3 != null) {
                    while (b82Var3 != null) {
                        dr0 dr0VarQ = to1.Q(b82Var3.b);
                        long jB = ((b5) gr0.a(dr0VarQ)).getRectManager().b(dr0VarQ);
                        b82Var3.e = jB;
                        bz0 bz0Var = dr0VarQ.K.p;
                        b82Var3.f = (((long) (bz0Var.f + ((int) (jB >> 32)))) << 32) | (((long) (bz0Var.g + ((int) (jB & 4294967295L)))) & 4294967295L);
                        c82Var.a(b82Var3, j7, j8, fArr, jCurrentTimeMillis);
                        b82Var3 = b82Var3.d;
                    }
                }
            }
            if (this.g) {
                i2 = 0;
                this.g = false;
                e7 e7Var2 = e7Var;
                jArr2 = (long[]) e7Var2.c;
                int i23 = e7Var2.b;
                jArr3 = (long[]) e7Var2.d;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != sl1.a) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                e7Var2.b = i7;
                e7Var2.c = jArr3;
                e7Var2.d = jArr2;
            } else {
                i2 = 0;
            }
            j4 = c82Var.c;
            if (j4 <= jCurrentTimeMillis) {
                d21 d21Var2 = c82Var.a;
                objArr = d21Var2.c;
                jArr = d21Var2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (b82Var2 = (b82) objArr[(i3 << 3) + i5]; b82Var2 != null; b82Var2 = b82Var2.d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                b82Var = c82Var.b;
                if (b82Var != null) {
                    while (b82Var != null) {
                        b82Var = b82Var.d;
                    }
                }
                j4 = -1;
                c82Var.c = -1L;
            }
            if (j4 > j) {
                i();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = c82Var.d;
            j8 = c82Var.e;
            fArr = c82Var.g;
            b82Var3 = c82Var.b;
            if (b82Var3 != null) {
                while (b82Var3 != null) {
                    dr0 dr0VarQ2 = to1.Q(b82Var3.b);
                    long jB2 = ((b5) gr0.a(dr0VarQ2)).getRectManager().b(dr0VarQ2);
                    b82Var3.e = jB2;
                    bz0 bz0Var2 = dr0VarQ2.K.p;
                    b82Var3.f = (((long) (bz0Var2.f + ((int) (jB2 >> 32)))) << 32) | (((long) (bz0Var2.g + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    c82Var.a(b82Var3, j7, j8, fArr, jCurrentTimeMillis);
                    b82Var3 = b82Var3.d;
                }
            }
        }
        if (this.g) {
            i2 = 0;
            this.g = false;
            e7 e7Var3 = e7Var;
            jArr2 = (long[]) e7Var3.c;
            int i24 = e7Var3.b;
            jArr3 = (long[]) e7Var3.d;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != sl1.a) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            e7Var3.b = i7;
            e7Var3.c = jArr3;
            e7Var3.d = jArr2;
        } else {
            i2 = 0;
        }
        j4 = c82Var.c;
        if (j4 <= jCurrentTimeMillis) {
            d21 d21Var3 = c82Var.a;
            objArr = d21Var3.c;
            jArr = d21Var3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (b82Var2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            b82Var = c82Var.b;
            if (b82Var != null) {
                while (b82Var != null) {
                    b82Var = b82Var.d;
                }
            }
            j4 = -1;
            c82Var.c = -1L;
        }
        if (j4 > j) {
            i();
        }
    }

    public final long b(dr0 dr0Var) {
        long j;
        int i = dr0Var.g & 33554431;
        e7 e7Var = this.b;
        long[] jArr = (long[]) e7Var.c;
        int i2 = e7Var.b;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                j = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
            i3 += 3;
        }
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    public final void d(dr0 dr0Var) {
        boolean z;
        dr0 dr0VarU;
        int i;
        boolean z2 = true;
        dr0Var.h = true;
        o61 o61Var = dr0Var.J;
        bz0 bz0Var = dr0Var.K.p;
        int iH0 = bz0Var.h0();
        float fG0 = bz0Var.g0();
        w21 w21Var = this.k;
        w21Var.a = 0.0f;
        w21Var.b = 0.0f;
        w21Var.c = iH0;
        w21Var.d = fG0;
        for (s61 s61Var = (s61) o61Var.e; s61Var != null; s61Var = s61Var.v) {
            dr0 dr0Var2 = s61Var.t;
            if (s61Var == ((s61) dr0Var2.J.e) && !dr0Var2.h) {
                long jB = b(dr0Var2);
                if (!xl0.a(jB, 9223372034707292159L)) {
                    w21Var.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            ob1 ob1Var = s61Var.Q;
            if (ob1Var != null) {
                float[] fArrB = ((ef0) ob1Var).b();
                if (!yi.F(fArrB)) {
                    wy0.c(fArrB, w21Var);
                }
            }
            long j = s61Var.E;
            w21Var.c((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
        }
        int i2 = (int) w21Var.a;
        int i3 = (int) w21Var.b;
        int i4 = (int) w21Var.c;
        int i5 = (int) w21Var.d;
        int i6 = dr0Var.g;
        boolean z3 = dr0Var.l;
        dr0Var.l = true;
        e7 e7Var = this.b;
        if (z3) {
            int i7 = i6 & 33554431;
            long[] jArr = (long[]) e7Var.c;
            int i8 = e7Var.b;
            int i9 = 0;
            while (true) {
                if (i9 >= jArr.length - 2 || i9 >= i8) {
                    z = z2;
                    dr0VarU = dr0Var.u();
                    if (dr0VarU != null) {
                        i = dr0VarU.g;
                    } else {
                        i = -1;
                    }
                    e7Var.c(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, o61Var.d(1024), o61Var.d(16), this.c.a.a(i6), -1);
                } else {
                    int i10 = i9 + 2;
                    long j2 = jArr[i10];
                    z = z2;
                    if ((((int) j2) & 33554431) == i7) {
                        jArr[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
                        jArr[i10] = (((j2 >> 63) & 1) << 60) | j2;
                    } else {
                        i9 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            dr0VarU = dr0Var.u();
            if (dr0VarU != null) {
                i = dr0VarU.g;
            } else {
                i = -1;
            }
            e7Var.c(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, o61Var.d(1024), o61Var.d(16), this.c.a.a(i6), -1);
        }
        dr0Var.k = false;
        this.e = z;
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i11 = f31VarY.h;
        for (int i12 = 0; i12 < i11; i12++) {
            dr0 dr0Var3 = (dr0) objArr[i12];
            if (dr0Var3.I()) {
                d(dr0Var3);
            }
        }
    }

    public final void f(dr0 dr0Var) {
        long j;
        boolean zI = dr0Var.I();
        o61 o61Var = dr0Var.J;
        if (zI && dr0Var.k) {
            dr0 dr0VarU = dr0Var.u();
            if (dr0VarU == null || dr0VarU.h) {
                j = dr0VarU == null ? 0L : 9223372034707292159L;
            } else {
                if (dr0VarU.j) {
                    dr0VarU.j = false;
                    dr0VarU.i = e(dr0VarU);
                }
                j = dr0VarU.i;
            }
            s61 s61Var = (s61) o61Var.e;
            if (xl0.a(j, 9223372034707292159L) || c(s61Var)) {
                d(dr0Var);
            } else if (dr0Var.h) {
                d(dr0Var);
                h(dr0Var);
            } else {
                long jC = xl0.c(j, s61Var.E);
                bz0 bz0Var = dr0Var.K.p;
                int iH0 = bz0Var.h0();
                int iG0 = bz0Var.g0();
                int i = dr0Var.g;
                boolean z = dr0Var.l;
                e7 e7Var = this.b;
                long j2 = 4294967295L;
                if (!z) {
                    dr0Var.l = true;
                    boolean zD = o61Var.d(1024);
                    boolean zD2 = o61Var.d(16);
                    boolean zA = this.c.a.a(i);
                    if (dr0VarU != null) {
                        int i2 = dr0VarU.g;
                        int i3 = (int) (jC >> 32);
                        int i4 = (int) (jC & 4294967295L);
                        int i5 = i & 33554431;
                        long[] jArr = (long[]) e7Var.c;
                        for (int i6 = e7Var.b - 3; i6 >= 0; i6 -= 3) {
                            if ((((int) jArr[i6 + 2]) & 33554431) == i2) {
                                long j3 = jArr[i6];
                                int i7 = ((int) (j3 >> 32)) + i3;
                                int i8 = ((int) j3) + i4;
                                e7Var.c(i5, i7, i8, i7 + iH0, i8 + iG0, i2, zD, zD2, zA, i6);
                                break;
                            }
                        }
                    } else {
                        int i9 = (int) (jC >> 32);
                        int i10 = (int) (jC & 4294967295L);
                        e7Var.c(i, i9, i10, i9 + iH0, i10 + iG0, (512 & 32) != 0 ? -1 : 0, zD, zD2, zA, -1);
                    }
                } else if (dr0VarU != null) {
                    int i11 = dr0VarU.g;
                    int i12 = (int) (jC >> 32);
                    int i13 = (int) (jC & 4294967295L);
                    int i14 = i & 33554431;
                    long[] jArr2 = (long[]) e7Var.c;
                    int i15 = e7Var.b;
                    int i16 = 0;
                    loop0: while (i16 < jArr2.length - 2 && i16 < i15) {
                        long j4 = j2;
                        if ((((int) jArr2[i16 + 2]) & 33554431) == i11) {
                            long j5 = jArr2[i16];
                            int i17 = ((int) (j5 >> 32)) + i12;
                            int i18 = ((int) j5) + i13;
                            int i19 = i17 + iH0;
                            int i20 = i18 + iG0;
                            i16 += 3;
                            while (i16 < jArr2.length - 2 && i16 < i15) {
                                int i21 = i16 + 2;
                                int i22 = i11;
                                int i23 = i12;
                                long j6 = jArr2[i21];
                                int i24 = i13;
                                if ((((int) j6) & 33554431) == i14) {
                                    long j7 = jArr2[i16];
                                    long[] jArr3 = jArr2;
                                    int i25 = i17 - ((int) (j7 >> 32));
                                    int i26 = i18 - ((int) j7);
                                    jArr3[i16] = (((long) i18) & j4) | (((long) i17) << 32);
                                    jArr3[i16 + 1] = (((long) i19) << 32) | (((long) i20) & j4);
                                    jArr3[i21] = j6 | (((j6 >> 63) & 1) << 60);
                                    if (i25 != 0 || i26 != 0) {
                                        int i27 = sl1.b;
                                        e7Var.f(i25, i26, (j6 & (-1125899873288193L)) | (((long) ((i16 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i16 += 3;
                                i11 = i22;
                                i12 = i23;
                                i13 = i24;
                            }
                        }
                        i16 += 3;
                        jArr2 = jArr2;
                        j2 = j4;
                        i11 = i11;
                        i12 = i12;
                        i13 = i13;
                    }
                } else {
                    int i28 = (int) (jC >> 32);
                    int i29 = (int) (jC & 4294967295L);
                    int i30 = iH0 + i28;
                    int i31 = i29 + iG0;
                    int i32 = i & 33554431;
                    long[] jArr4 = (long[]) e7Var.c;
                    int i33 = e7Var.b;
                    for (int i34 = 0; i34 < jArr4.length - 2 && i34 < i33; i34 += 3) {
                        int i35 = i34 + 2;
                        long j8 = jArr4[i35];
                        if ((((int) j8) & 33554431) == i32) {
                            long j9 = jArr4[i34];
                            int i36 = i34;
                            jArr4[i36] = (((long) i28) << 32) | (((long) i29) & 4294967295L);
                            jArr4[i36 + 1] = (((long) i30) << 32) | (((long) i31) & 4294967295L);
                            jArr4[i35] = (((j8 >> 63) & 1) << 60) | j8;
                            int i37 = i28 - ((int) (j9 >> 32));
                            int i38 = i29 - ((int) j9);
                            if (!(i37 != 0) && !(i38 != 0)) {
                                break;
                            }
                            int i39 = sl1.b;
                            e7Var.f(i37, i38, (j8 & (-1125899873288193L)) | (((long) ((i36 + 3) & 33554431)) << 25));
                            break;
                        }
                    }
                }
            }
            dr0Var.k = false;
            this.e = true;
            i();
        }
    }

    public final void g(dr0 dr0Var) {
        if (dr0Var.l) {
            int i = dr0Var.g & 33554431;
            e7 e7Var = this.b;
            long[] jArr = (long[]) e7Var.c;
            int i2 = e7Var.b;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = sl1.a;
                    break;
                }
            }
            dr0Var.l = false;
            dr0Var.k = true;
            this.e = true;
            this.g = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i() {
        l4 l4Var = this.h;
        boolean z = l4Var != null;
        long j = this.c.c;
        if (j >= 0 || !z) {
            if (this.i == j && z) {
                return;
            }
            b5 b5Var = this.a;
            if (l4Var != null) {
                b5Var.removeCallbacks(l4Var);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.i = jMax;
            l4 l4Var2 = new l4(this.j, (byte) 0);
            b5Var.postDelayed(l4Var2, jMax - jCurrentTimeMillis);
            this.h = l4Var2;
        }
    }
}
