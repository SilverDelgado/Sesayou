package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gv0 implements LineHeightSpan {
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final float j;
    public final int k;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;
    public int n = Integer.MIN_VALUE;
    public int o = Integer.MIN_VALUE;
    public int p;
    public int q;

    public gv0(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.f = f;
        this.g = i;
        this.h = z;
        this.i = z2;
        this.j = f2;
        this.k = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            lk0.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.g;
        int i7 = this.k;
        boolean z3 = this.i;
        boolean z4 = this.h;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.l == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int iCeil = (int) Math.ceil(this.f);
            int i9 = iCeil - i8;
            if (i7 != 1 || i9 > 0) {
                float fAbs = this.j;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i9 <= 0) {
                    dCeil = Math.ceil(i9 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i9);
                }
                int i10 = (int) dCeil;
                int i11 = fontMetricsInt.descent;
                int i12 = i10 + i11;
                this.n = i12;
                int i13 = i12 - iCeil;
                this.m = i13;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i13 = fontMetricsInt.ascent;
                    }
                    this.l = i13;
                    if (z3) {
                        i12 = i11;
                    }
                    this.o = i12;
                    this.p = fontMetricsInt.ascent - i13;
                    this.q = i12 - i11;
                } else if (i7 == 2) {
                    int i14 = fontMetricsInt.ascent;
                    this.l = z4 ? Math.max(i14, i13) : Math.min(i14, i13);
                    int i15 = fontMetricsInt.descent;
                    int i16 = this.n;
                    this.o = z3 ? Math.min(i15, i16) : Math.max(i15, i16);
                    this.p = 0;
                    this.q = 0;
                }
            } else {
                int i17 = fontMetricsInt.ascent;
                this.m = i17;
                int i18 = fontMetricsInt.descent;
                this.n = i18;
                this.l = i17;
                this.o = i18;
                this.p = 0;
                this.q = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.l : this.m;
        fontMetricsInt.descent = z2 ? this.o : this.n;
    }
}
