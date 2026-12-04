package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hp implements k62 {
    public final long a;

    public hp(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        lk0.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.k62
    public final float a() {
        return vo.c(this.a);
    }

    @Override // defpackage.k62
    public final long b() {
        return this.a;
    }

    @Override // defpackage.k62
    public final ak c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        long j = ((hp) obj).a;
        int i = vo.h;
        return yb2.a(this.a, j);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) vo.h(this.a)) + ')';
    }
}
