package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 extends dp {
    public static final h81 r = new h81((byte) 4);
    public final ig2 d;
    public final float e;
    public final float f;
    public final f92 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final d20 k;
    public final eo1 l;
    public final bo1 m;
    public final d20 n;
    public final eo1 o;
    public final bo1 p;
    public final boolean q;

    /* JADX WARN: Code duplicated, block: B:41:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0213  */
    /* JADX WARN: Code duplicated, block: B:56:0x021c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0230  */
    /* JADX WARN: Code duplicated, block: B:65:0x0248  */
    /* JADX WARN: Code duplicated, block: B:75:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x020e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public fo1(String str, float[] fArr, ig2 ig2Var, float[] fArr2, d20 d20Var, d20 d20Var2, float f, float f2, f92 f92Var, int i) {
        char c;
        float f3;
        float[] fArr3;
        float f4;
        float[] fArr4;
        fo1 fo1Var;
        double d;
        boolean z;
        int i2;
        super(str, 12884901888L, i);
        this.d = ig2Var;
        this.e = f;
        this.f = f2;
        this.g = f92Var;
        this.k = d20Var;
        byte b = 1;
        this.l = new eo1(this, b);
        byte b2 = 0;
        this.m = new bo1(this, b2);
        this.n = d20Var2;
        this.o = new eo1(this, b2);
        this.p = new bo1(this, b);
        if (fArr.length != 6 && fArr.length != 9) {
            dk.i("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr5 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr5[0] = f5 / f7;
            fArr5[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr5[2] = f8 / f10;
            fArr5[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr5[4] = f11 / f13;
            fArr5[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr5, 0, 6);
        }
        this.h = fArr5;
        if (fArr2 == null) {
            float f14 = fArr5[0];
            float f15 = fArr5[1];
            float f16 = fArr5[2];
            float f17 = fArr5[3];
            float f18 = fArr5[4];
            float f19 = fArr5[5];
            f3 = 1.0f;
            float f20 = ig2Var.a;
            c = 1;
            float f21 = ig2Var.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = (f16 / f17) - f27;
            float f29 = (f20 / f21) - f27;
            float f30 = (f24 / f17) - f23;
            float f31 = (f18 / f19) - f27;
            float f32 = (((f26 - f23) * f28) - (f29 * f30)) / ((((f25 / f19) - f23) * f28) - (f30 * f31));
            float f33 = (f29 - (f31 * f32)) / f28;
            float f34 = (1.0f - f33) - f32;
            float f35 = f34 / f15;
            float f36 = f33 / f17;
            float f37 = f32 / f19;
            fArr3 = new float[]{f14 * f35, f34, (f22 - f15) * f35, f16 * f36, f33, (f24 - f17) * f36, f18 * f37, f32, (f25 - f19) * f37};
            this.i = fArr3;
        } else {
            c = 1;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.i = fArr2;
            fArr3 = fArr2;
        }
        this.j = p5.F(fArr3);
        float fD = qa1.d(fArr5);
        float[] fArr6 = fp.a;
        if (fD / qa1.d(fp.b) > 0.9f) {
            float[] fArr7 = fp.a;
            float f38 = fArr5[0];
            float f39 = fArr7[0];
            float f40 = fArr5[c];
            float f41 = fArr7[c];
            float f42 = fArr5[2];
            float f43 = fArr7[2];
            float f44 = fArr5[3];
            float f45 = fArr7[3];
            float f46 = fArr5[4];
            float f47 = fArr7[4];
            float f48 = fArr5[5];
            float f49 = fArr7[5];
            f4 = 0.0f;
            float[] fArr8 = new float[6];
            fArr8[0] = f38 - f39;
            fArr8[c] = f40 - f41;
            fArr8[2] = f42 - f43;
            fArr8[3] = f44 - f45;
            fArr8[4] = f46 - f47;
            fArr8[5] = f48 - f49;
            float f50 = fArr8[0];
            float f51 = fArr8[c];
            if (((f41 - f49) * f50) - ((f39 - f47) * f51) >= 0.0f && ((f39 - f43) * f51) - ((f41 - f45) * f50) >= 0.0f) {
                float f52 = fArr8[2];
                float f53 = fArr8[3];
                if (((f45 - f41) * f52) - ((f43 - f39) * f53) >= 0.0f && ((f43 - f47) * f53) - ((f45 - f49) * f52) >= 0.0f) {
                    float f54 = fArr8[4];
                    float f55 = fArr8[5];
                    if (((f49 - f45) * f54) - ((f47 - f43) * f55) < 0.0f || ((f47 - f39) * f55) - ((f49 - f41) * f54) < 0.0f) {
                    }
                }
            }
            if (i != 0) {
                fArr4 = fp.a;
                if (fArr5 == fArr4) {
                    i2 = 0;
                    while (true) {
                        if (i2 < 6) {
                            if (Float.compare(fArr5[i2], fArr4[i2]) != 0 || Math.abs(fArr5[i2] - fArr4[i2]) <= 0.001f) {
                                i2++;
                            }
                        } else if (p5.q(ig2Var, tx.n)) {
                            float[] fArr9 = fp.a;
                            fo1Var = fp.e;
                            d = 0.0d;
                            while (true) {
                                if (d <= 1.0d) {
                                    z = c;
                                } else if (Math.abs(d20Var.c(d) - fo1Var.k.c(d)) > 0.001d) {
                                }
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (p5.q(ig2Var, tx.n) && f == f4 && f2 == f3) {
                    float[] fArr10 = fp.a;
                    fo1Var = fp.e;
                    d = 0.0d;
                    while (true) {
                        if (d <= 1.0d) {
                            z = c;
                        } else if (Math.abs(d20Var.c(d) - fo1Var.k.c(d)) > 0.001d && Math.abs(d20Var2.c(d) - fo1Var.n.c(d)) <= 0.001d) {
                            d += 0.00392156862745098d;
                        }
                    }
                }
                z = 0;
            } else {
                z = c;
            }
            this.q = z;
        }
        f4 = 0.0f;
        int i3 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
            fArr4 = fp.a;
            if (fArr5 == fArr4) {
                i2 = 0;
                while (true) {
                    if (i2 < 6) {
                        if (Float.compare(fArr5[i2], fArr4[i2]) != 0) {
                        }
                        i2++;
                    } else if (p5.q(ig2Var, tx.n)) {
                        float[] fArr11 = fp.a;
                        fo1Var = fp.e;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = c;
                            } else if (Math.abs(d20Var.c(d) - fo1Var.k.c(d)) > 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                }
            } else if (p5.q(ig2Var, tx.n)) {
                float[] fArr12 = fp.a;
                fo1Var = fp.e;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z = c;
                    } else if (Math.abs(d20Var.c(d) - fo1Var.k.c(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z = 0;
        } else {
            z = c;
        }
        this.q = z;
    }

    @Override // defpackage.dp
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.dp
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.dp
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.dp
    public final long d(float f, float f2, float f3) {
        double d = f;
        bo1 bo1Var = this.p;
        float fC = (float) bo1Var.c(d);
        float fC2 = (float) bo1Var.c(f2);
        float fC3 = (float) bo1Var.c(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fC3) + ((fArr[3] * fC2) + (fArr[0] * fC)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC))));
    }

    @Override // defpackage.dp
    public final float e(float f, float f2, float f3) {
        double d = f;
        bo1 bo1Var = this.p;
        float fC = (float) bo1Var.c(d);
        float fC2 = (float) bo1Var.c(f2);
        float fC3 = (float) bo1Var.c(f3);
        float[] fArr = this.i;
        return (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
    }

    @Override // defpackage.dp
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fo1.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        fo1 fo1Var = (fo1) obj;
        if (Float.compare(fo1Var.e, this.e) != 0 || Float.compare(fo1Var.f, this.f) != 0 || !sm.d(this.d, fo1Var.d) || !Arrays.equals(this.h, fo1Var.h)) {
            return false;
        }
        f92 f92Var = fo1Var.g;
        f92 f92Var2 = this.g;
        if (f92Var2 != null) {
            return sm.d(f92Var2, f92Var);
        }
        if (f92Var == null) {
            return true;
        }
        if (sm.d(this.k, fo1Var.k)) {
            return sm.d(this.n, fo1Var.n);
        }
        return false;
    }

    @Override // defpackage.dp
    public final long f(float f, float f2, float f3, float f4, dp dpVar) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        bo1 bo1Var = this.m;
        return to1.a((float) bo1Var.c(f5), (float) bo1Var.c(f6), (float) bo1Var.c(f7), f4, dpVar);
    }

    @Override // defpackage.dp
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        f92 f92Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (f92Var != null ? f92Var.hashCode() : 0);
        if (f92Var != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public fo1(String str, float[] fArr, ig2 ig2Var, final f92 f92Var, int i) {
        double d;
        d20 d20Var;
        d20 d20Var2;
        double d2 = f92Var.a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = f92Var.g;
        double d4 = f92Var.f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            d20Var = new d20() { // from class: do1
                @Override // defpackage.d20
                public final double c(double d5) {
                    byte b4 = b3;
                    f92 f92Var2 = f92Var;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = fp.a;
                            return fp.a(f92Var2, d5);
                        case 1:
                            float[] fArr3 = fp.a;
                            return fp.c(f92Var2, d5);
                        case 2:
                            double d6 = f92Var2.b;
                            return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                        case 3:
                            double d7 = f92Var2.b;
                            double d8 = f92Var2.c;
                            double d9 = f92Var2.d;
                            return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                        case 4:
                            float[] fArr4 = fp.a;
                            return fp.b(f92Var2, d5);
                        case 5:
                            float[] fArr5 = fp.a;
                            return fp.d(f92Var2, d5);
                        case 6:
                            double d10 = f92Var2.b;
                            double d11 = f92Var2.c;
                            double d12 = f92Var2.d;
                            return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = f92Var2.b;
                            double d14 = f92Var2.c;
                            double d15 = f92Var2.d;
                            return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                d20Var = new d20() { // from class: do1
                    @Override // defpackage.d20
                    public final double c(double d5) {
                        byte b5 = b4;
                        f92 f92Var2 = f92Var;
                        switch (b5) {
                            case 0:
                                float[] fArr2 = fp.a;
                                return fp.a(f92Var2, d5);
                            case 1:
                                float[] fArr3 = fp.a;
                                return fp.c(f92Var2, d5);
                            case 2:
                                double d6 = f92Var2.b;
                                return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                            case 3:
                                double d7 = f92Var2.b;
                                double d8 = f92Var2.c;
                                double d9 = f92Var2.d;
                                return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                            case 4:
                                float[] fArr4 = fp.a;
                                return fp.b(f92Var2, d5);
                            case 5:
                                float[] fArr5 = fp.a;
                                return fp.d(f92Var2, d5);
                            case 6:
                                double d10 = f92Var2.b;
                                double d11 = f92Var2.c;
                                double d12 = f92Var2.d;
                                return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = f92Var2.b;
                                double d14 = f92Var2.c;
                                double d15 = f92Var2.d;
                                return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                d20Var = new d20() { // from class: do1
                    @Override // defpackage.d20
                    public final double c(double d5) {
                        byte b6 = b5;
                        f92 f92Var2 = f92Var;
                        switch (b6) {
                            case 0:
                                float[] fArr2 = fp.a;
                                return fp.a(f92Var2, d5);
                            case 1:
                                float[] fArr3 = fp.a;
                                return fp.c(f92Var2, d5);
                            case 2:
                                double d6 = f92Var2.b;
                                return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                            case 3:
                                double d7 = f92Var2.b;
                                double d8 = f92Var2.c;
                                double d9 = f92Var2.d;
                                return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                            case 4:
                                float[] fArr4 = fp.a;
                                return fp.b(f92Var2, d5);
                            case 5:
                                float[] fArr5 = fp.a;
                                return fp.d(f92Var2, d5);
                            case 6:
                                double d10 = f92Var2.b;
                                double d11 = f92Var2.c;
                                double d12 = f92Var2.d;
                                return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = f92Var2.b;
                                double d14 = f92Var2.c;
                                double d15 = f92Var2.d;
                                return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                d20Var = new d20() { // from class: do1
                    @Override // defpackage.d20
                    public final double c(double d5) {
                        byte b7 = b6;
                        f92 f92Var2 = f92Var;
                        switch (b7) {
                            case 0:
                                float[] fArr2 = fp.a;
                                return fp.a(f92Var2, d5);
                            case 1:
                                float[] fArr3 = fp.a;
                                return fp.c(f92Var2, d5);
                            case 2:
                                double d6 = f92Var2.b;
                                return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                            case 3:
                                double d7 = f92Var2.b;
                                double d8 = f92Var2.c;
                                double d9 = f92Var2.d;
                                return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                            case 4:
                                float[] fArr4 = fp.a;
                                return fp.b(f92Var2, d5);
                            case 5:
                                float[] fArr5 = fp.a;
                                return fp.d(f92Var2, d5);
                            case 6:
                                double d10 = f92Var2.b;
                                double d11 = f92Var2.c;
                                double d12 = f92Var2.d;
                                return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = f92Var2.b;
                                double d14 = f92Var2.c;
                                double d15 = f92Var2.d;
                                return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            d20Var2 = new d20() { // from class: do1
                @Override // defpackage.d20
                public final double c(double d5) {
                    byte b7 = b;
                    f92 f92Var2 = f92Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = fp.a;
                            return fp.a(f92Var2, d5);
                        case 1:
                            float[] fArr3 = fp.a;
                            return fp.c(f92Var2, d5);
                        case 2:
                            double d6 = f92Var2.b;
                            return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                        case 3:
                            double d7 = f92Var2.b;
                            double d8 = f92Var2.c;
                            double d9 = f92Var2.d;
                            return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                        case 4:
                            float[] fArr4 = fp.a;
                            return fp.b(f92Var2, d5);
                        case 5:
                            float[] fArr5 = fp.a;
                            return fp.d(f92Var2, d5);
                        case 6:
                            double d10 = f92Var2.b;
                            double d11 = f92Var2.c;
                            double d12 = f92Var2.d;
                            return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = f92Var2.b;
                            double d14 = f92Var2.c;
                            double d15 = f92Var2.d;
                            return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            d20Var2 = new d20() { // from class: do1
                @Override // defpackage.d20
                public final double c(double d5) {
                    byte b7 = b2;
                    f92 f92Var2 = f92Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = fp.a;
                            return fp.a(f92Var2, d5);
                        case 1:
                            float[] fArr3 = fp.a;
                            return fp.c(f92Var2, d5);
                        case 2:
                            double d6 = f92Var2.b;
                            return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                        case 3:
                            double d7 = f92Var2.b;
                            double d8 = f92Var2.c;
                            double d9 = f92Var2.d;
                            return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                        case 4:
                            float[] fArr4 = fp.a;
                            return fp.b(f92Var2, d5);
                        case 5:
                            float[] fArr5 = fp.a;
                            return fp.d(f92Var2, d5);
                        case 6:
                            double d10 = f92Var2.b;
                            double d11 = f92Var2.c;
                            double d12 = f92Var2.d;
                            return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = f92Var2.b;
                            double d14 = f92Var2.c;
                            double d15 = f92Var2.d;
                            return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            d20Var2 = new d20() { // from class: do1
                @Override // defpackage.d20
                public final double c(double d5) {
                    byte b8 = b7;
                    f92 f92Var2 = f92Var;
                    switch (b8) {
                        case 0:
                            float[] fArr2 = fp.a;
                            return fp.a(f92Var2, d5);
                        case 1:
                            float[] fArr3 = fp.a;
                            return fp.c(f92Var2, d5);
                        case 2:
                            double d6 = f92Var2.b;
                            return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                        case 3:
                            double d7 = f92Var2.b;
                            double d8 = f92Var2.c;
                            double d9 = f92Var2.d;
                            return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                        case 4:
                            float[] fArr4 = fp.a;
                            return fp.b(f92Var2, d5);
                        case 5:
                            float[] fArr5 = fp.a;
                            return fp.d(f92Var2, d5);
                        case 6:
                            double d10 = f92Var2.b;
                            double d11 = f92Var2.c;
                            double d12 = f92Var2.d;
                            return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = f92Var2.b;
                            double d14 = f92Var2.c;
                            double d15 = f92Var2.d;
                            return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            d20Var2 = new d20() { // from class: do1
                @Override // defpackage.d20
                public final double c(double d5) {
                    byte b9 = b8;
                    f92 f92Var2 = f92Var;
                    switch (b9) {
                        case 0:
                            float[] fArr2 = fp.a;
                            return fp.a(f92Var2, d5);
                        case 1:
                            float[] fArr3 = fp.a;
                            return fp.c(f92Var2, d5);
                        case 2:
                            double d6 = f92Var2.b;
                            return d5 >= f92Var2.e ? Math.pow((d6 * d5) + f92Var2.c, f92Var2.a) : f92Var2.d * d5;
                        case 3:
                            double d7 = f92Var2.b;
                            double d8 = f92Var2.c;
                            double d9 = f92Var2.d;
                            return d5 >= f92Var2.e ? Math.pow((d7 * d5) + d8, f92Var2.a) + f92Var2.f : (d9 * d5) + f92Var2.g;
                        case 4:
                            float[] fArr4 = fp.a;
                            return fp.b(f92Var2, d5);
                        case 5:
                            float[] fArr5 = fp.a;
                            return fp.d(f92Var2, d5);
                        case 6:
                            double d10 = f92Var2.b;
                            double d11 = f92Var2.c;
                            double d12 = f92Var2.d;
                            return d5 >= f92Var2.e * d12 ? (Math.pow(d5, 1.0d / f92Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = f92Var2.b;
                            double d14 = f92Var2.c;
                            double d15 = f92Var2.d;
                            return d5 >= f92Var2.e * d15 ? (Math.pow(d5 - f92Var2.f, 1.0d / f92Var2.a) - d14) / d13 : (d5 - f92Var2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, ig2Var, null, d20Var, d20Var2, 0.0f, 1.0f, f92Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fo1(String str, float[] fArr, ig2 ig2Var, final double d, float f, float f2, int i) {
        d20 d20Var;
        d20 d20Var2 = r;
        if (d == 1.0d) {
            d20Var = d20Var2;
        } else {
            final byte b = 0;
            d20Var = new d20() { // from class: co1
                @Override // defpackage.d20
                public final double c(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final byte b2 = 1;
            d20Var2 = new d20() { // from class: co1
                @Override // defpackage.d20
                public final double c(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, ig2Var, null, d20Var, d20Var2, f, f2, new f92(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
