package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l20 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l20) && h20.b(10.0f, 10.0f) && h20.b(40.0f, 40.0f) && h20.b(10.0f, 10.0f) && h20.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + hz1.b(40.0f, hz1.b(10.0f, hz1.b(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) h20.c(10.0f)) + ", top=" + ((Object) h20.c(40.0f)) + ", end=" + ((Object) h20.c(10.0f)) + ", bottom=" + ((Object) h20.c(40.0f)) + ", isLayoutDirectionAware=true)";
    }
}
