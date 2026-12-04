package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xy1 extends ak {
    public final long a;

    public xy1(long j) {
        this.a = j;
    }

    @Override // defpackage.ak
    public final void a(float f, long j, s7 s7Var) {
        s7Var.e(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = vo.b(vo.c(jB) * f, jB);
        }
        s7Var.g(jB);
        if (((Shader) s7Var.d) != null) {
            s7Var.d = null;
            ((Paint) s7Var.c).setShader(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy1)) {
            return false;
        }
        long j = ((xy1) obj).a;
        int i = vo.h;
        return yb2.a(this.a, j);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) vo.h(this.a)) + ')';
    }
}
