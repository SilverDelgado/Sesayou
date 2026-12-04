package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class io1 {
    public final long a = vo.g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io1)) {
            return false;
        }
        long j = ((io1) obj).a;
        int i = vo.h;
        return yb2.a(this.a, j);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) vo.h(this.a)) + ", rippleAlpha=null)";
    }
}
