package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lb1 {
    public final long a;
    public final cc1 b;

    public lb1() {
        long jC = to1.c(4284900966L);
        cc1 cc1Var = new cc1(0.0f, 0.0f, 0.0f, 0.0f);
        this.a = jC;
        this.b = cc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!lb1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        lb1 lb1Var = (lb1) obj;
        long j = lb1Var.a;
        int i = vo.h;
        return yb2.a(this.a, j) && this.b.equals(lb1Var.b);
    }

    public final int hashCode() {
        int i = vo.h;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        hz1.t(this.a, sb, ", drawPadding=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
