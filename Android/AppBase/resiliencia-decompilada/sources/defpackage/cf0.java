package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class cf0 extends t01 {
    public final float a;
    public final float b;
    public final long c;
    public final jw1 d;
    public final boolean e;
    public final long f;
    public final long g;

    public cf0(float f, float f2, long j, jw1 jw1Var, boolean z, long j2, long j3) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = jw1Var;
        this.e = z;
        this.f = j2;
        this.g = j3;
    }

    @Override // defpackage.t01
    public final o01 d() {
        bx1 bx1Var = new bx1();
        bx1Var.t = 1.0f;
        bx1Var.u = 1.0f;
        bx1Var.v = this.a;
        bx1Var.w = this.b;
        bx1Var.x = 8.0f;
        bx1Var.y = this.c;
        bx1Var.z = this.d;
        bx1Var.A = this.e;
        bx1Var.B = this.f;
        bx1Var.C = this.g;
        bx1Var.D = (byte) 3;
        bx1Var.E = new u3(bx1Var, (byte) 20);
        return bx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf0)) {
            return false;
        }
        cf0 cf0Var = (cf0) obj;
        if (Float.compare(1.0f, 1.0f) != 0 || Float.compare(1.0f, 1.0f) != 0 || Float.compare(this.a, cf0Var.a) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.b, cf0Var.b) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(8.0f, 8.0f) != 0 || !g92.a(this.c, cf0Var.c) || !sm.d(this.d, cf0Var.d) || this.e != cf0Var.e) {
            return false;
        }
        long j = cf0Var.f;
        int i = vo.h;
        return yb2.a(this.f, j) && yb2.a(this.g, cf0Var.g);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        s61 s61Var;
        bx1 bx1Var = (bx1) o01Var;
        bx1Var.t = 1.0f;
        bx1Var.u = 1.0f;
        bx1Var.v = this.a;
        bx1Var.w = this.b;
        bx1Var.x = 8.0f;
        bx1Var.y = this.c;
        bx1Var.z = this.d;
        bx1Var.A = this.e;
        bx1Var.B = this.f;
        bx1Var.C = this.g;
        bx1Var.D = (byte) 3;
        u3 u3Var = bx1Var.E;
        if (bx1Var.f.s && (s61Var = to1.O(bx1Var, 2).u) != null) {
            s61Var.q1(u3Var, true);
        }
    }

    public final int hashCode() {
        int iB = hz1.b(8.0f, hz1.b(0.0f, hz1.b(0.0f, hz1.b(0.0f, hz1.b(this.b, hz1.b(0.0f, hz1.b(0.0f, hz1.b(this.a, hz1.b(1.0f, Float.hashCode(1.0f) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = g92.c;
        int iG = hz1.g((this.d.hashCode() + hz1.d(iB, 31, this.c)) * 31, 961, this.e);
        int i2 = vo.h;
        return hz1.c(3, hz1.c(0, hz1.d(hz1.d(iG, 31, this.f), 31, this.g), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=1.0, scaleY=1.0, alpha=");
        sb.append(this.a);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.b);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        sb.append((Object) g92.b(this.c));
        sb.append(", shape=");
        sb.append(this.d);
        sb.append(", clip=");
        sb.append(this.e);
        sb.append(", renderEffect=null, ambientShadowColor=");
        hz1.t(this.f, sb, ", spotShadowColor=");
        sb.append((Object) vo.h(this.g));
        sb.append(", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb.append((Object) vy0.U(3));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
