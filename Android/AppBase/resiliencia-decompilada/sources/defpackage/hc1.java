package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hc1 extends o01 implements uq0, v30 {
    public fc1 t;
    public boolean u;
    public ph v;
    public wg w;
    public float x;
    public ii y;

    public static boolean F0(long j) {
        return !hx1.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean G0(long j) {
        return !hx1.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!E0()) {
            return xy0Var.e0(i);
        }
        long jH0 = H0(eu.b(i, 0, 13));
        return Math.max(du.i(jH0), xy0Var.e0(i));
    }

    public final boolean E0() {
        return this.u && this.t.d() != 9205357640488583168L;
    }

    public final long H0(long j) {
        boolean z = false;
        boolean z2 = du.d(j) && du.c(j);
        if (du.f(j) && du.e(j)) {
            z = true;
        }
        if ((!E0() && z2) || z) {
            return du.a(j, du.h(j), 0, du.g(j), 0, 10);
        }
        long jD = this.t.d();
        int iRound = G0(jD) ? Math.round(Float.intBitsToFloat((int) (jD >> 32))) : du.j(j);
        int iRound2 = F0(jD) ? Math.round(Float.intBitsToFloat((int) (jD & 4294967295L))) : du.i(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(eu.f(iRound2, j))) & 4294967295L) | (((long) Float.floatToRawIntBits(eu.g(iRound, j))) << 32);
        if (E0()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!G0(this.t.d()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.t.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!F0(this.t.d()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.t.d() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : ab1.p(jFloatToRawIntBits2, this.w.b(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return du.a(j, eu.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, eu.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        hm hmVar = fr0Var.f;
        long jD = this.t.d();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(G0(jD) ? Float.intBitsToFloat((int) (jD >> 32)) : Float.intBitsToFloat((int) (hmVar.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(F0(jD) ? Float.intBitsToFloat((int) (jD & 4294967295L)) : Float.intBitsToFloat((int) (hmVar.d() & 4294967295L)))) & 4294967295L);
        long jP = (Float.intBitsToFloat((int) (hmVar.d() >> 32)) == 0.0f || Float.intBitsToFloat((int) (hmVar.d() & 4294967295L)) == 0.0f) ? 0L : ab1.p(jFloatToRawIntBits, this.w.b(jFloatToRawIntBits, hmVar.d()));
        long jA = this.v.a((((long) Math.round(Float.intBitsToFloat((int) (jP >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jP & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (hmVar.d() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (hmVar.d() & 4294967295L)))) & 4294967295L), fr0Var.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((p1) hmVar.g.g).B(f, f2);
        try {
            this.t.c(fr0Var, jP, this.x, this.y);
            ((p1) hmVar.g.g).B(-f, -f2);
            fr0Var.a();
        } catch (Throwable th) {
            ((p1) hmVar.g.g).B(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!E0()) {
            return xy0Var.U(i);
        }
        long jH0 = H0(eu.b(0, i, 7));
        return Math.max(du.j(jH0), xy0Var.U(i));
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(H0(j));
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new n4(pf1VarE, (byte) 4));
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!E0()) {
            return xy0Var.a0(i);
        }
        long jH0 = H0(eu.b(0, i, 7));
        return Math.max(du.j(jH0), xy0Var.a0(i));
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!E0()) {
            return xy0Var.f(i);
        }
        long jH0 = H0(eu.b(i, 0, 13));
        return Math.max(du.i(jH0), xy0Var.f(i));
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.t + ", sizeToIntrinsics=" + this.u + ", alignment=" + this.v + ", alpha=" + this.x + ", colorFilter=" + this.y + ')';
    }
}
