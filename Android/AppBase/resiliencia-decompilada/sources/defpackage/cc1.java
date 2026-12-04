package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cc1 implements ac1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public cc1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            ik0.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.ac1
    public final float a(mq0 mq0Var) {
        return mq0Var == mq0.f ? this.a : this.c;
    }

    @Override // defpackage.ac1
    public final float b(mq0 mq0Var) {
        return mq0Var == mq0.f ? this.c : this.a;
    }

    @Override // defpackage.ac1
    public final float c() {
        return this.d;
    }

    @Override // defpackage.ac1
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cc1)) {
            return false;
        }
        cc1 cc1Var = (cc1) obj;
        return h20.b(this.a, cc1Var.a) && h20.b(this.b, cc1Var.b) && h20.b(this.c, cc1Var.c) && h20.b(this.d, cc1Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + hz1.b(this.c, hz1.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) h20.c(this.a)) + ", top=" + ((Object) h20.c(this.b)) + ", end=" + ((Object) h20.c(this.c)) + ", bottom=" + ((Object) h20.c(this.d)) + ')';
    }
}
