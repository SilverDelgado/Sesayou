package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f4 implements fm {
    public Canvas a = g4.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.fm
    public final void a(d7 d7Var, s7 s7Var) {
        this.a.drawBitmap(sm.e(d7Var), Float.intBitsToFloat(0), Float.intBitsToFloat(0), (Paint) s7Var.c);
    }

    @Override // defpackage.fm
    public final void b(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.fm
    public final void c(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.fm
    public final void d(float f, long j, s7 s7Var) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) s7Var.c);
    }

    @Override // defpackage.fm
    public final void e(d7 d7Var, long j, long j2, long j3, s7 s7Var) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapE = sm.e(d7Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapE, rect, rect2, (Paint) s7Var.c);
    }

    @Override // defpackage.fm
    public final void f(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.fm
    public final void g(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.fm
    public final void h(a8 a8Var, s7 s7Var) {
        Canvas canvas = this.a;
        if (!(a8Var instanceof a8)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(a8Var.a, d91.A(s7Var));
    }

    @Override // defpackage.fm
    public final void i() {
        this.a.restore();
    }

    @Override // defpackage.fm
    public final void j(float f, float f2, float f3, float f4, float f5, float f6, s7 s7Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) s7Var.c);
    }

    @Override // defpackage.fm
    public final void l() {
        this.a.save();
    }

    @Override // defpackage.fm
    public final void m(long j, long j2, s7 s7Var) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) s7Var.c);
    }

    @Override // defpackage.fm
    public final void n() {
        vy0.q(this.a, false);
    }

    @Override // defpackage.fm
    public final void o(rl1 rl1Var, s7 s7Var) {
        this.a.saveLayer(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d, (Paint) s7Var.c, 31);
    }

    @Override // defpackage.fm
    public final void p(float f, float f2, float f3, float f4, s7 s7Var) {
        this.a.drawRect(f, f2, f3, f4, d91.A(s7Var));
    }

    @Override // defpackage.fm
    public final void q(float[] fArr) {
        if (yi.F(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        np0.J(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.fm
    public final void r() {
        vy0.q(this.a, true);
    }

    @Override // defpackage.fm
    public final void s(a8 a8Var) {
        Canvas canvas = this.a;
        if (!(a8Var instanceof a8)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(a8Var.a, Region.Op.INTERSECT);
    }

    @Override // defpackage.fm
    public final void t(float f, float f2, float f3, float f4, float f5, float f6, s7 s7Var) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) s7Var.c);
    }
}
