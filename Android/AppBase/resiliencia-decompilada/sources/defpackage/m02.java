package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m02 implements tb {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof m02) {
            return this.a.equals(((m02) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hz1.l("StringAnnotation(value=", this.a, ')');
    }
}
