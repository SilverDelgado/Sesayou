package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class be2 implements xd2 {
    public final c21 f;
    public final d21 g;
    public final short h;
    public final m40 i;
    public int[] j = wd2.a;
    public float[] k;
    public sb l;
    public sb m;
    public sb n;
    public sb o;
    public float[] p;
    public float[] q;
    public p1 r;

    /* JADX WARN: Multi-variable type inference failed */
    public be2(c21 c21Var, d21 d21Var, int i, m40 m40Var) {
        this.f = c21Var;
        this.g = d21Var;
        this.h = i;
        this.i = m40Var;
        float[] fArr = wd2.b;
        this.k = fArr;
        this.p = fArr;
        this.q = fArr;
        this.r = wd2.c;
    }

    public final int c(int i) {
        int i2;
        c21 c21Var = this.f;
        int i3 = c21Var.b;
        int i4 = 0;
        if (i3 <= 0) {
            dk.q("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = c21Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public final float d(int i, int i2, boolean z) {
        m40 m40Var;
        float f;
        c21 c21Var = this.f;
        if (i >= c21Var.b - 1) {
            f = i2;
        } else {
            int iC = c21Var.c(i);
            int iC2 = c21Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                ae2 ae2Var = (ae2) this.g.b(iC);
                if (ae2Var == null || (m40Var = ae2Var.b) == null) {
                    m40Var = this.i;
                }
                float f2 = i3;
                float fB = m40Var.b((i2 - iC) / f2);
                return z ? fB : ((f2 * fB) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public final void e(sb sbVar, sb sbVar2, sb sbVar3) {
        float[] fArr;
        boolean z = this.r != wd2.c;
        sb sbVar4 = this.l;
        d21 d21Var = this.g;
        c21 c21Var = this.f;
        if (sbVar4 == null) {
            this.l = sbVar.c();
            this.m = sbVar3.c();
            int i = c21Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = c21Var.c(i2) / 1000.0f;
            }
            this.k = fArr2;
            int i3 = c21Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.j = iArr;
        }
        if (z) {
            if (this.r != wd2.c && sm.d(this.n, sbVar) && sm.d(this.o, sbVar2)) {
                return;
            }
            this.n = sbVar;
            this.o = sbVar2;
            int iB = sbVar.b() + (sbVar.b() % 2);
            this.p = new float[iB];
            this.q = new float[iB];
            int i5 = c21Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = c21Var.c(i6);
                ae2 ae2Var = (ae2) d21Var.b(iC);
                if (iC == 0 && ae2Var == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = sbVar.a(i7);
                    }
                } else if (iC == this.h && ae2Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = sbVar2.a(i8);
                    }
                } else {
                    ae2Var.getClass();
                    sb sbVar5 = ae2Var.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = sbVar5.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.r = new p1(this.j, this.k, fArr3);
        }
    }

    @Override // defpackage.xd2
    public final int k() {
        return 0;
    }

    @Override // defpackage.vd2
    public final sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        long j2 = j / 1000000;
        int[] iArr = wd2.a;
        long j3 = this.h;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return sbVar3;
        }
        e(sbVar, sbVar2, sbVar3);
        sb sbVar4 = this.m;
        sbVar4.getClass();
        int i = 0;
        if (this.r != wd2.c) {
            int i2 = (int) j4;
            float fD = d(c(i2), i2, false);
            float[] fArr = this.q;
            oe[][] oeVarArr = (oe[][]) this.r.g;
            float f = oeVarArr[0][0].a;
            float f2 = oeVarArr[oeVarArr.length - 1][0].b;
            if (fD < f) {
                fD = f;
            }
            if (fD <= f2) {
                f2 = fD;
            }
            int length = fArr.length;
            boolean z = false;
            for (oe[] oeVarArr2 : oeVarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    oe oeVar = oeVarArr2[i4];
                    if (f2 <= oeVar.b) {
                        if (oeVar.p) {
                            fArr[i3] = oeVar.q;
                            fArr[i3 + 1] = oeVar.r;
                        } else {
                            oeVar.c(f2);
                            fArr[i3] = oeVar.a();
                            fArr[i3 + 1] = oeVar.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                sbVar4.e(i, fArr[i]);
                i++;
            }
        } else {
            sb sbVarP = p((j4 - 1) * 1000000, sbVar, sbVar2, sbVar3);
            sb sbVarP2 = p(j4 * 1000000, sbVar, sbVar2, sbVar3);
            int iB = sbVarP.b();
            while (i < iB) {
                sbVar4.e(i, (sbVarP.a(i) - sbVarP2.a(i)) * 1000.0f);
                i++;
            }
        }
        return sbVar4;
    }

    @Override // defpackage.xd2
    public final int o() {
        return this.h;
    }

    @Override // defpackage.vd2
    public final sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        sb sbVar4;
        sb sbVar5;
        sb sbVar6 = sbVar;
        long j2 = j / 1000000;
        int[] iArr = wd2.a;
        short s = this.h;
        long j3 = s;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i = (int) j3;
        d21 d21Var = this.g;
        ae2 ae2Var = (ae2) d21Var.b(i);
        if (ae2Var != null) {
            return ae2Var.a;
        }
        if (i >= s) {
            return sbVar2;
        }
        if (i <= 0) {
            return sbVar6;
        }
        e(sbVar6, sbVar2, sbVar3);
        sb sbVar7 = this.l;
        sbVar7.getClass();
        int i2 = 0;
        if (this.r != wd2.c) {
            float fD = d(c(i), i, false);
            float[] fArr = this.p;
            oe[][] oeVarArr = (oe[][]) this.r.g;
            int length = oeVarArr.length - 1;
            float f = oeVarArr[0][0].a;
            float f2 = oeVarArr[length][0].b;
            int length2 = fArr.length;
            if (fD < f || fD > f2) {
                if (fD > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fD - f;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length2 - 1) {
                    oe oeVar = oeVarArr[length][i4];
                    boolean z = oeVar.p;
                    float f4 = oeVar.r;
                    float f5 = oeVar.q;
                    if (z) {
                        float f6 = oeVar.a;
                        float f7 = oeVar.k;
                        float f8 = oeVar.c;
                        fArr[i3] = (f5 * f3) + ((oeVar.e - f8) * (f - f6) * f7) + f8;
                        float f9 = (f - f6) * f7;
                        float f10 = oeVar.d;
                        fArr[i3 + 1] = (f4 * f3) + ((oeVar.f - f10) * f9) + f10;
                    } else {
                        oeVar.c(f);
                        fArr[i3] = (oeVar.a() * f3) + (oeVar.n * oeVar.h) + f5;
                        fArr[i3 + 1] = (oeVar.b() * f3) + (oeVar.o * oeVar.i) + f4;
                    }
                    i3 += 2;
                    i4++;
                    oeVarArr = oeVarArr;
                }
            } else {
                int length3 = oeVarArr.length;
                int i5 = 0;
                boolean z2 = false;
                while (i5 < length3) {
                    int i6 = i2;
                    int i7 = i6;
                    while (i6 < length2 - 1) {
                        oe oeVar2 = oeVarArr[i5][i7];
                        if (fD <= oeVar2.b) {
                            if (oeVar2.p) {
                                float f11 = oeVar2.a;
                                float f12 = oeVar2.k;
                                float f13 = oeVar2.c;
                                fArr[i6] = ((oeVar2.e - f13) * (fD - f11) * f12) + f13;
                                float f14 = oeVar2.d;
                                fArr[i6 + 1] = ((oeVar2.f - f14) * (fD - f11) * f12) + f14;
                            } else {
                                oeVar2.c(fD);
                                fArr[i6] = (oeVar2.n * oeVar2.h) + oeVar2.q;
                                fArr[i6 + 1] = (oeVar2.o * oeVar2.i) + oeVar2.r;
                            }
                            z2 = true;
                        }
                        i6 += 2;
                        i7++;
                    }
                    if (z2) {
                        break;
                    }
                    i5++;
                    i2 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i8 = 0; i8 < length4; i8++) {
                sbVar7.e(i8, fArr[i8]);
            }
        } else {
            int iC = c(i);
            float fD2 = d(iC, i, true);
            c21 c21Var = this.f;
            ae2 ae2Var2 = (ae2) d21Var.b(c21Var.c(iC));
            if (ae2Var2 != null && (sbVar5 = ae2Var2.a) != null) {
                sbVar6 = sbVar5;
            }
            ae2 ae2Var3 = (ae2) d21Var.b(c21Var.c(iC + 1));
            if (ae2Var3 == null || (sbVar4 = ae2Var3.a) == null) {
                sbVar4 = sbVar2;
            }
            int iB = sbVar7.b();
            for (int i9 = 0; i9 < iB; i9++) {
                sbVar7.e(i9, (sbVar4.a(i9) * fD2) + ((1.0f - fD2) * sbVar6.a(i9)));
            }
        }
        return sbVar7;
    }
}
