package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zh2 {
    public final cj a;
    public final float b;

    public zh2(Rect rect, float f) {
        this.a = new cj(rect);
        this.b = f;
    }

    public final Rect a() {
        cj cjVar = this.a;
        cjVar.getClass();
        return new Rect(cjVar.a, cjVar.b, cjVar.c, cjVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zh2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        zh2 zh2Var = (zh2) obj;
        return sm.d(this.a, zh2Var.a) && this.b == zh2Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics(_bounds=");
        sb.append(this.a);
        sb.append(", density=");
        return hz1.n(sb, this.b, ')');
    }

    public zh2(cj cjVar, float f) {
        this.a = cjVar;
        this.b = f;
    }
}
