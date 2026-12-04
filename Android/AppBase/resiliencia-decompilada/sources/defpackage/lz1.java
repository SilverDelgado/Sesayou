package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lz1 implements y70 {
    public final float a;
    public final float b;
    public final Object c;

    public lz1(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.mb
    public final vd2 a(va2 va2Var) {
        Object obj = this.c;
        return new gh1(this.a, this.b, obj == null ? null : (sb) va2Var.a.k(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lz1) {
            lz1 lz1Var = (lz1) obj;
            if (lz1Var.a == this.a && lz1Var.b == this.b && sm.d(lz1Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + hz1.b(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ lz1(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
