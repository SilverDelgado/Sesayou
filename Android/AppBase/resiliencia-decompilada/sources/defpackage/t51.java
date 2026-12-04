package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t51 extends wa2 {
    public final m51 l;

    public t51(m51 m51Var) {
        m51Var.getClass();
        this.l = m51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && t51.class == obj.getClass() && sm.d(this.l, ((t51) obj).l);
    }

    public final int hashCode() {
        return this.l.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.l + ", direction=-1)";
    }
}
