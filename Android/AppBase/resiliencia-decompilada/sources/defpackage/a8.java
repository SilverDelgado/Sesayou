package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a8 {
    public final Path a;
    public RectF b;
    public float[] c;

    public a8(Path path) {
        this.a = path;
    }

    public static void a(a8 a8Var, a8 a8Var2) {
        a8Var.a.addPath(a8Var2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    public static void b(a8 a8Var, yo1 yo1Var) {
        RectF rectF = a8Var.b;
        if (rectF == null) {
            rectF = new RectF();
            a8Var.b = rectF;
        }
        float f = yo1Var.a;
        long j = yo1Var.h;
        long j2 = yo1Var.g;
        long j3 = yo1Var.f;
        long j4 = yo1Var.e;
        rectF.set(f, yo1Var.b, yo1Var.c, yo1Var.d);
        float[] fArr = a8Var.c;
        if (fArr == null) {
            fArr = new float[8];
            a8Var.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = a8Var.a;
        RectF rectF2 = a8Var.b;
        rectF2.getClass();
        float[] fArr2 = a8Var.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final rl1 c() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new rl1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean d(a8 a8Var, a8 a8Var2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(a8Var instanceof a8)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = a8Var.a;
        if (a8Var2 instanceof a8) {
            return this.a.op(path, a8Var2.a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.a.reset();
    }
}
