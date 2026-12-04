package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i72 {
    public final String a;
    public String b;
    public boolean c = false;
    public sc1 d = null;

    public i72(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i72)) {
            return false;
        }
        i72 i72Var = (i72) obj;
        return sm.d(this.a, i72Var.a) && sm.d(this.b, i72Var.b) && this.c == i72Var.c && sm.d(this.d, i72Var.d);
    }

    public final int hashCode() {
        int iG = hz1.g(hz1.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        sc1 sc1Var = this.d;
        return iG + (sc1Var == null ? 0 : sc1Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ')';
    }
}
