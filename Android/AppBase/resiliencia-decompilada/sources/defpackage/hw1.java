package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hw1 extends t01 {
    public final jw1 a;
    public final boolean b;
    public final long c;
    public final long d;

    public hw1(jw1 jw1Var, boolean z, long j, long j2) {
        this.a = jw1Var;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new ki(new u3(this, (byte) 19));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw1)) {
            return false;
        }
        hw1 hw1Var = (hw1) obj;
        if (!h20.b(3.0f, 3.0f) || !sm.d(this.a, hw1Var.a) || this.b != hw1Var.b) {
            return false;
        }
        long j = hw1Var.c;
        int i = vo.h;
        return yb2.a(this.c, j) && yb2.a(this.d, hw1Var.d);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        s61 s61Var;
        ki kiVar = (ki) o01Var;
        u3 u3Var = new u3(this, (byte) 19);
        kiVar.t = u3Var;
        if (kiVar.f.s && (s61Var = to1.O(kiVar, 2).u) != null) {
            s61Var.q1(u3Var, true);
        }
    }

    public final int hashCode() {
        int iG = hz1.g((this.a.hashCode() + (Float.hashCode(3.0f) * 31)) * 31, 31, this.b);
        int i = vo.h;
        return Long.hashCode(this.d) + hz1.d(iG, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) h20.c(3.0f));
        sb.append(", shape=");
        sb.append(this.a);
        sb.append(", clip=");
        sb.append(this.b);
        sb.append(", ambientColor=");
        hz1.t(this.c, sb, ", spotColor=");
        sb.append((Object) vo.h(this.d));
        sb.append(')');
        return sb.toString();
    }
}
