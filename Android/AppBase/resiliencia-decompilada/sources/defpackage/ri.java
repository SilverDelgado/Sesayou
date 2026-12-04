package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ri {
    public d7 a = null;
    public f4 b = null;
    public hm c = null;
    public a8 d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri)) {
            return false;
        }
        ri riVar = (ri) obj;
        return sm.d(this.a, riVar.a) && sm.d(this.b, riVar.b) && sm.d(this.c, riVar.c) && sm.d(this.d, riVar.d);
    }

    public final int hashCode() {
        d7 d7Var = this.a;
        int iHashCode = (d7Var == null ? 0 : d7Var.hashCode()) * 31;
        f4 f4Var = this.b;
        int iHashCode2 = (iHashCode + (f4Var == null ? 0 : f4Var.hashCode())) * 31;
        hm hmVar = this.c;
        int iHashCode3 = (iHashCode2 + (hmVar == null ? 0 : hmVar.hashCode())) * 31;
        a8 a8Var = this.d;
        return iHashCode3 + (a8Var != null ? a8Var.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}
