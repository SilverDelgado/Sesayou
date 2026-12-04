package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zk0 {
    public static final zk0 e = new zk0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zk0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static zk0 a(zk0 zk0Var, zk0 zk0Var2) {
        return b(Math.max(zk0Var.a, zk0Var2.a), Math.max(zk0Var.b, zk0Var2.b), Math.max(zk0Var.c, zk0Var2.c), Math.max(zk0Var.d, zk0Var2.d));
    }

    public static zk0 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new zk0(i, i2, i3, i4);
    }

    public static zk0 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return le.i(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zk0.class != obj.getClass()) {
            return false;
        }
        zk0 zk0Var = (zk0) obj;
        return this.d == zk0Var.d && this.a == zk0Var.a && this.c == zk0Var.c && this.b == zk0Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return hz1.o(sb, this.d, '}');
    }
}
