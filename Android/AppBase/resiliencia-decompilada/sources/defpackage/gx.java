package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gx {
    public final b5 a;
    public final ke b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public i62 j;
    public w62 k;
    public z71 l;
    public rl1 n;
    public rl1 o;
    public final Object c = new Object();
    public kd0 m = u4.v;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = wy0.a();
    public final Matrix r = new Matrix();

    public gx(b5 b5Var, ke keVar) {
        this.a = b5Var;
        this.b = keVar;
    }

    public final void a() {
        ke keVar = this.b;
        Lazy lazy = (Lazy) keVar.h;
        InputMethodManager inputMethodManager = (InputMethodManager) lazy.getValue();
        View view = (View) keVar.g;
        if (inputMethodManager.isActive(view)) {
            kd0 kd0Var = this.m;
            float[] fArr = this.q;
            kd0Var.k(new wy0(fArr));
            this.a.s(fArr);
            Matrix matrix = this.r;
            np0.J(matrix, fArr);
            i62 i62Var = this.j;
            i62Var.getClass();
            long j = i62Var.b;
            z71 z71Var = this.l;
            z71Var.getClass();
            w62 w62Var = this.k;
            w62Var.getClass();
            p11 p11Var = w62Var.b;
            rl1 rl1Var = this.n;
            rl1Var.getClass();
            float f = rl1Var.d;
            float f2 = rl1Var.b;
            rl1 rl1Var2 = this.o;
            rl1Var2.getClass();
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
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
                boolean zP = tx.P(rl1Var, fL, rl1VarC.b);
                boolean zP2 = tx.P(rl1Var, fL, rl1VarC.d);
                boolean z5 = w62Var.a(iR) == gn1Var;
                int i = (zP || zP2) ? 1 : 0;
                if (!zP || !zP2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = rl1VarC.b;
                float f4 = rl1VarC.d;
                builder.setInsertionMarkerLocation(fL, f3, f4, f4, i);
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
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = iE;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = iF2;
                        int i5 = (rl1Var.a < f7 ? 1 : 0) & (f5 < rl1Var.c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!tx.P(rl1Var, f5, f6) || !tx.P(rl1Var, f7, f8)) {
                            i5 |= 2;
                        }
                        if (w62Var.a(iR4) == gn1Var) {
                            i5 |= 4;
                        }
                        builder3.addCharacterBounds(i4, f5, f6, f7, f8, i5);
                        builder2 = builder3;
                        iF2 = i4 + 1;
                        iE = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                k1.h(builder2, rl1Var2);
            }
            if (i6 >= 34 && z4 && !rl1Var.f()) {
                int i7 = p11Var.f - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                int iM = za1.m(p11Var.e(f2), 0, i7);
                int iM2 = za1.m(p11Var.e(f), 0, i7);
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
            ((InputMethodManager) lazy.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.e = false;
        }
    }
}
