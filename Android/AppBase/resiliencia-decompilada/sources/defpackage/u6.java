package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u6 {
    public final Context a;
    public final yz b;
    public final long c;
    public final cc1 d;

    public u6(Context context, yz yzVar, long j, cc1 cc1Var) {
        this.a = context;
        this.b = yzVar;
        this.c = j;
        this.d = cc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!u6.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        u6 u6Var = (u6) obj;
        if (!sm.d(this.a, u6Var.a) || !sm.d(this.b, u6Var.b)) {
            return false;
        }
        long j = u6Var.c;
        int i = vo.h;
        return yb2.a(this.c, j) && this.d.equals(u6Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        int i = vo.h;
        return this.d.hashCode() + hz1.d(iHashCode, 31, this.c);
    }
}
