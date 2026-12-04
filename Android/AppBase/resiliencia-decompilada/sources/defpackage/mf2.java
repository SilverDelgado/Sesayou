package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mf2 {
    public final Object a;
    public final kf2 b;
    public boolean c;

    public mf2(Object obj) {
        kf2 kf2Var = new kf2();
        this.a = obj;
        this.b = kf2Var;
        this.c = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mf2) {
            mf2 mf2Var = (mf2) obj;
            if (this.a.equals(mf2Var.a) && this.b == mf2Var.b && this.c == mf2Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + hz1.c(0, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Entry(key=" + this.a + ", store=" + this.b + ", refCount=0, isDisposable=" + this.c + ")";
    }
}
