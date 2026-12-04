package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yu0 implements og2 {
    public final mc2 a;
    public final int b;

    public yu0(mc2 mc2Var, int i) {
        this.a = mc2Var;
        this.b = i;
    }

    @Override // defpackage.og2
    public final int a(yz yzVar) {
        if ((this.b & 32) != 0) {
            return this.a.a(yzVar);
        }
        return 0;
    }

    @Override // defpackage.og2
    public final int b(yz yzVar) {
        if ((this.b & 16) != 0) {
            return this.a.b(yzVar);
        }
        return 0;
    }

    @Override // defpackage.og2
    public final int c(yz yzVar, mq0 mq0Var) {
        if (((mq0Var == mq0.f ? 4 : 1) & this.b) != 0) {
            return this.a.c(yzVar, mq0Var);
        }
        return 0;
    }

    @Override // defpackage.og2
    public final int d(yz yzVar, mq0 mq0Var) {
        if (((mq0Var == mq0.f ? 8 : 2) & this.b) != 0) {
            return this.a.d(yzVar, mq0Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu0)) {
            return false;
        }
        yu0 yu0Var = (yu0) obj;
        return this.a.equals(yu0Var.a) && this.b == yu0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i = this.b;
        int i2 = ab1.b;
        if ((i & i2) == i2) {
            ab1.r(sb3, "Start");
        }
        int i3 = ab1.d;
        if ((i & i3) == i3) {
            ab1.r(sb3, "Left");
        }
        if ((i & 16) == 16) {
            ab1.r(sb3, "Top");
        }
        int i4 = ab1.c;
        if ((i & i4) == i4) {
            ab1.r(sb3, "End");
        }
        int i5 = ab1.e;
        if ((i & i5) == i5) {
            ab1.r(sb3, "Right");
        }
        if ((i & 32) == 32) {
            ab1.r(sb3, "Bottom");
        }
        sb2.append(sb3.toString());
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
