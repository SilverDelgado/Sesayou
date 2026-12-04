package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v62 {
    public final xb a;
    public final k72 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final yz g;
    public final mq0 h;
    public final aa0 i;
    public final long j;

    public v62(xb xbVar, k72 k72Var, List list, int i, boolean z, int i2, yz yzVar, mq0 mq0Var, aa0 aa0Var, long j) {
        this.a = xbVar;
        this.b = k72Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = yzVar;
        this.h = mq0Var;
        this.i = aa0Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v62)) {
            return false;
        }
        v62 v62Var = (v62) obj;
        return sm.d(this.a, v62Var.a) && sm.d(this.b, v62Var.b) && sm.d(this.c, v62Var.c) && this.d == v62Var.d && this.e == v62Var.e && this.f == v62Var.f && sm.d(this.g, v62Var.g) && this.h == v62Var.h && sm.d(this.i, v62Var.i) && du.b(this.j, v62Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + hz1.c(this.f, hz1.g((((this.c.hashCode() + hz1.e(this.a.hashCode() * 31, 31, this.b)) * 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", placeholders=");
        sb.append(this.c);
        sb.append(", maxLines=");
        sb.append(this.d);
        sb.append(", softWrap=");
        sb.append(this.e);
        sb.append(", overflow=");
        int i = this.f;
        if (i == 1) {
            str = "Clip";
        } else if (i == 2) {
            str = "Ellipsis";
        } else if (i == 5) {
            str = "MiddleEllipsis";
        } else if (i == 3) {
            str = "Visible";
        } else {
            str = i == 4 ? "StartEllipsis" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.g);
        sb.append(", layoutDirection=");
        sb.append(this.h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.i);
        sb.append(", constraints=");
        sb.append((Object) du.k(this.j));
        sb.append(')');
        return sb.toString();
    }
}
