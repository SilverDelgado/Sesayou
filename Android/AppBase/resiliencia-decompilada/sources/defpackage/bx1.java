package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bx1 extends o01 implements uq0, ru1 {
    public boolean A;
    public long B;
    public long C;
    public byte D;
    public u3 E;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public long y;
    public jw1 z;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(j);
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new h8(pf1VarE, this, (byte) 7));
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        if (this.A) {
            zu1.c(bv1Var, this.z);
        }
    }

    @Override // defpackage.ru1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.t);
        sb.append(", scaleY=");
        sb.append(this.u);
        sb.append(", alpha = ");
        sb.append(this.v);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.w);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb.append(this.x);
        sb.append(", transformOrigin=");
        sb.append((Object) g92.b(this.y));
        sb.append(", shape=");
        sb.append(this.z);
        sb.append(", clip=");
        sb.append(this.A);
        sb.append(", renderEffect=null, ambientShadowColor=");
        hz1.t(this.B, sb, ", spotShadowColor=");
        hz1.t(this.C, sb, ", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb.append((Object) vy0.U(this.D));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
