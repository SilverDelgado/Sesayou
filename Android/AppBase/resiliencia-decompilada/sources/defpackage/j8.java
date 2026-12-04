package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j8 implements ch1 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public j8(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j8.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((j8) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return hz1.o(new StringBuilder("AndroidPointerIcon(type="), this.b, ')');
    }
}
