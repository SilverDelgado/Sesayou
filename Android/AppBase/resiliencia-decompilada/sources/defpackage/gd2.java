package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gd2 implements Comparable, Serializable {
    public static final gd2 h = new gd2(0, 0);
    public final long f;
    public final long g;

    public gd2(long j, long j2) {
        this.f = j;
        this.g = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gd2 gd2Var = (gd2) obj;
        gd2Var.getClass();
        long j = gd2Var.f;
        long j2 = this.f;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.g, gd2Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd2)) {
            return false;
        }
        gd2 gd2Var = (gd2) obj;
        return this.f == gd2Var.f && this.g == gd2Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f ^ this.g);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        oa1.d(this.f, bArr, 0, 0, 4);
        bArr[8] = 45;
        oa1.d(this.f, bArr, 9, 4, 6);
        bArr[13] = 45;
        oa1.d(this.f, bArr, 14, 6, 8);
        bArr[18] = 45;
        oa1.d(this.g, bArr, 19, 0, 2);
        bArr[23] = 45;
        oa1.d(this.g, bArr, 24, 2, 8);
        return new String(bArr, in.a);
    }
}
