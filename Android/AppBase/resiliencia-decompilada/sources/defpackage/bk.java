package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bk extends ak {
    public gh1 a;
    public long b = 9205357640488583168L;
    public final /* synthetic */ Shader c;

    public bk(Shader shader) {
        this.c = shader;
    }

    @Override // defpackage.ak
    public final void a(float f, long j, s7 s7Var) {
        Paint paint = (Paint) s7Var.c;
        gh1 gh1Var = this.a;
        if (gh1Var == null || !hx1.a(this.b, j)) {
            if (hx1.c(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                gh1Var = null;
            } else {
                gh1Var = this.a;
                if (gh1Var == null) {
                    gh1Var = new gh1((byte) 16, false);
                    this.a = gh1Var;
                }
                gh1Var.g = this.c;
                this.a = gh1Var;
                this.b = j;
            }
        }
        long jB = to1.b(paint.getColor());
        long j2 = vo.b;
        if (!yb2.a(jB, j2)) {
            s7Var.g(j2);
        }
        if (!sm.d((Shader) s7Var.d, gh1Var != null ? (Shader) gh1Var.g : null)) {
            Shader shader = gh1Var != null ? (Shader) gh1Var.g : null;
            s7Var.d = shader;
            paint.setShader(shader);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        s7Var.e(f);
    }
}
