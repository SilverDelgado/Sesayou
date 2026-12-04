package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wt0 {
    public final k7 a;
    public final sk0 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public i62 j;
    public w62 k;
    public z71 l;
    public rl1 m;
    public rl1 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = wy0.a();
    public final Matrix q = new Matrix();

    public wt0(k7 k7Var, sk0 sk0Var) {
        this.a = k7Var;
        this.b = sk0Var;
    }

    public final void a() {
        sk0 sk0Var = this.b;
        InputMethodManager inputMethodManagerD = sk0Var.D();
        View view = (View) sk0Var.g;
        if (!inputMethodManagerD.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        wy0.d(fArr);
        lq0 lq0Var = (lq0) this.a.m.w.getValue();
        if (lq0Var != null) {
            if (!lq0Var.B()) {
                lq0Var = null;
            }
            if (lq0Var != null) {
                lq0Var.D(fArr);
            }
        }
        rl1 rl1Var = this.n;
        rl1Var.getClass();
        float f = -rl1Var.a;
        rl1 rl1Var2 = this.n;
        rl1Var2.getClass();
        wy0.f(fArr, f, -rl1Var2.b);
        Matrix matrix = this.q;
        np0.J(matrix, fArr);
        i62 i62Var = this.j;
        i62Var.getClass();
        long j = i62Var.b;
        z71 z71Var = this.l;
        z71Var.getClass();
        w62 w62Var = this.k;
        w62Var.getClass();
        p11 p11Var = w62Var.b;
        rl1 rl1Var3 = this.m;
        rl1Var3.getClass();
        float f2 = rl1Var3.d;
        float f3 = rl1Var3.b;
        rl1 rl1Var4 = this.n;
        rl1Var4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        d72 d72Var = i62Var.c;
        int iF = d72.f(j);
        builder.setSelectionRange(iF, d72.e(j));
        gn1 gn1Var = gn1.g;
        if (z && iF >= 0) {
            int iR = z71Var.r(iF);
            rl1 rl1VarC = w62Var.c(iR);
            float fL = za1.l(rl1VarC.a, 0.0f, (int) (w62Var.c >> 32));
            boolean zN = tm0.n(rl1Var3, fL, rl1VarC.b);
            boolean zN2 = tm0.n(rl1Var3, fL, rl1VarC.d);
            boolean z5 = w62Var.a(iR) == gn1Var;
            int i = (zN || zN2) ? 1 : 0;
            if (!zN || !zN2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f4 = rl1VarC.b;
            float f5 = rl1VarC.d;
            builder.setInsertionMarkerLocation(fL, f4, f5, f5, i);
        }
        CursorAnchorInfo.Builder builder2 = builder;
        if (z2) {
            int iF2 = d72Var != null ? d72.f(d72Var.a) : -1;
            int iE = d72Var != null ? d72.e(d72Var.a) : -1;
            if (iF2 >= 0 && iF2 < iE) {
                builder2.setComposingText(iF2, i62Var.a.g.subSequence(iF2, iE));
                int iR2 = z71Var.r(iF2);
                int iR3 = z71Var.r(iE);
                float[] fArr2 = new float[(iR3 - iR2) * 4];
                p11Var.a(qa1.c(iR2, iR3), fArr2);
                while (iF2 < iE) {
                    int iR4 = z71Var.r(iF2);
                    int i2 = (iR4 - iR2) * 4;
                    float f6 = fArr2[i2];
                    CursorAnchorInfo.Builder builder3 = builder2;
                    float f7 = fArr2[i2 + 1];
                    int i3 = iR2;
                    float f8 = fArr2[i2 + 2];
                    float f9 = fArr2[i2 + 3];
                    int i4 = iE;
                    int i5 = (rl1Var3.a < f8 ? 1 : 0) & (f6 < rl1Var3.c ? 1 : 0) & (f3 < f9 ? 1 : 0) & (f7 < f2 ? 1 : 0);
                    if (!tm0.n(rl1Var3, f6, f7) || !tm0.n(rl1Var3, f8, f9)) {
                        i5 |= 2;
                    }
                    if (w62Var.a(iR4) == gn1Var) {
                        i5 |= 4;
                    }
                    int i6 = iF2;
                    builder3.addCharacterBounds(i6, f6, f7, f8, f9, i5);
                    builder2 = builder3;
                    iF2 = i6 + 1;
                    iR2 = i3;
                    iE = i4;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            k1.i(builder2, rl1Var4);
        }
        if (i7 >= 34 && z4 && !rl1Var3.f()) {
            int i8 = p11Var.f - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            int iM = za1.m(p11Var.e(f3), 0, i8);
            int iM2 = za1.m(p11Var.e(f2), 0, i8);
            if (iM <= iM2) {
                while (true) {
                    builder2.addVisibleLineBounds(w62Var.d(iM), p11Var.f(iM), w62Var.e(iM), p11Var.b(iM));
                    if (iM == iM2) {
                        break;
                    } else {
                        iM++;
                    }
                }
            }
        }
        sk0Var.D().updateCursorAnchorInfo(view, builder2.build());
        this.e = false;
    }
}
