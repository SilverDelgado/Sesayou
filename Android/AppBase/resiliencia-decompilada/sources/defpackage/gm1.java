package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gm1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float[] f;
    public final ig g;

    public gm1(long j, long j2, long j3, long j4, long j5, float[] fArr, ig igVar) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = fArr;
        this.g = igVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj != null && gm1.class == obj.getClass()) {
            gm1 gm1Var = (gm1) obj;
            if (this.a == gm1Var.a && this.b == gm1Var.b && this.e == gm1Var.e && xl0.a(this.c, gm1Var.c) && xl0.a(this.d, gm1Var.d)) {
                float[] fArr = gm1Var.f;
                float[] fArr2 = this.f;
                if (fArr2 == null) {
                    if (fArr == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (fArr == null) {
                    zEquals = false;
                } else {
                    zEquals = fArr2.equals(fArr);
                }
                return zEquals && this.g == gm1Var.g;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = hz1.d(hz1.d(hz1.d(hz1.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.e), 31, this.c), 31, this.d);
        float[] fArr = this.f;
        return this.g.hashCode() + ((iD + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
