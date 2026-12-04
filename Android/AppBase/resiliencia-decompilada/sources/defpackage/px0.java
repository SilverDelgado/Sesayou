package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class px0 extends of1 {
    public final /* synthetic */ byte g;
    public final Object h;

    public /* synthetic */ px0(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.of1
    public float a(sg0 sg0Var) {
        float fIntBitsToFloat;
        int iM0;
        switch (this.g) {
            case 0:
                od0 od0Var = sg0Var.a;
                if (od0Var != null) {
                    return ((Number) od0Var.g(this, Float.valueOf(Float.NaN))).floatValue();
                }
                ox0 ox0Var = (ox0) this.h;
                if (ox0Var.p) {
                    return Float.NaN;
                }
                ox0 ox0Var2 = ox0Var;
                while (true) {
                    oc ocVar = ox0Var2.r;
                    float f = (ocVar == null || (iM0 = kf.m0((sg0[]) ocVar.c, sg0Var)) < 0) ? Float.NaN : ((float[]) ocVar.d)[iM0];
                    if (!Float.isNaN(f)) {
                        ox0Var2.o0(ox0Var.y0(), sg0Var);
                        lq0 lq0VarW0 = ox0Var2.w0();
                        lq0 lq0VarW1 = ox0Var.w0();
                        switch (sg0Var.b) {
                            case 0:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (lq0VarW1.u(lq0VarW0, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(((int) (lq0VarW0.Q() >> 32)) / 2.0f)) << 32)) & 4294967295L));
                                break;
                            default:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (lq0VarW1.u(lq0VarW0, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(((int) (lq0VarW0.Q() & 4294967295L)) / 2.0f)))) >> 32));
                                break;
                        }
                        return fIntBitsToFloat;
                    }
                    ox0 ox0VarA0 = ox0Var2.A0();
                    if (ox0VarA0 == null) {
                        ox0Var2.o0(ox0Var.y0(), sg0Var);
                        return Float.NaN;
                    }
                    ox0Var2 = ox0VarA0;
                }
                break;
            default:
                return super.a(sg0Var);
        }
    }

    @Override // defpackage.yz
    public final float b() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                return ((ox0) obj).b();
            default:
                return ((b5) obj).getDensity().b();
        }
    }

    @Override // defpackage.of1
    public final mq0 c() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                return ((ox0) obj).getLayoutDirection();
            default:
                return ((b5) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.of1
    public final int e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                return ((ox0) obj).h0();
            default:
                return ((b5) obj).getRoot().K.p.f;
        }
    }

    @Override // defpackage.yz
    public final float l() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                return ((ox0) obj).l();
            default:
                return ((b5) obj).getDensity().l();
        }
    }
}
