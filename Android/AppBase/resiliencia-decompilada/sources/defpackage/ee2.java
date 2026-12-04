package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ee2 {
    public final boolean a;
    public final de2 b;
    public final int c;
    public final px[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public ee2(boolean z, de2 de2Var) {
        int i;
        this.a = z;
        this.b = de2Var;
        if (z && de2Var.equals(de2.f)) {
            dk.t("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = de2Var.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                dk.n();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new px[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.e + 1) % 20;
        this.e = i;
        px[] pxVarArr = this.d;
        px pxVar = pxVarArr[i];
        if (pxVar != null) {
            pxVar.a = j;
            pxVar.b = f;
        } else {
            px pxVar2 = new px();
            pxVar2.a = j;
            pxVar2.b = f;
            pxVarArr[i] = pxVar2;
        }
    }

    public final float b(float f) {
        de2 de2Var;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            kk0.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.e;
        px[] pxVarArr = this.d;
        px pxVar = pxVarArr[i2];
        if (pxVar == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            px pxVar2 = pxVar;
            while (true) {
                px pxVar3 = pxVarArr[i2];
                boolean z2 = this.a;
                de2Var = this.b;
                fArr = this.f;
                fArr2 = this.g;
                if (pxVar3 == null) {
                    f2 = f4;
                    z = z2;
                    i = 1;
                    break;
                }
                long j = pxVar.a;
                f2 = f4;
                int i4 = i2;
                long j2 = pxVar3.a;
                float f5 = j - j2;
                z = z2;
                i = 1;
                float fAbs = Math.abs(j2 - pxVar2.a);
                pxVar2 = (de2Var == de2.f || z) ? pxVar3 : pxVar;
                if (f5 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i3] = pxVar3.b;
                fArr2[i3] = -f5;
                i2 = (i4 == 0 ? 20 : i4) - 1;
                i3++;
                if (i3 >= 20) {
                    break;
                }
                f4 = f2;
            }
            if (i3 >= this.c) {
                int iOrdinal = de2Var.ordinal();
                if (iOrdinal == 0) {
                    try {
                        float[] fArr3 = this.h;
                        ab1.m(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                } else {
                    if (iOrdinal != i) {
                        dk.n();
                        return f2;
                    }
                    int i5 = i3 - i;
                    float f6 = fArr2[i5];
                    int i6 = i5;
                    float fAbs2 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f7 = fArr2[i7];
                        if (f6 != f7) {
                            float f8 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i6 == i5) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i6--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    public /* synthetic */ ee2() {
        this(false, de2.f);
    }

    public ee2(int i) {
        this(true, de2.g);
    }
}
