package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h20 implements Comparable {
    public final float f;

    public static int a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this.f, ((h20) obj).f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h20) {
            return Float.compare(this.f, ((h20) obj).f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f);
    }

    public final String toString() {
        return c(this.f);
    }
}
