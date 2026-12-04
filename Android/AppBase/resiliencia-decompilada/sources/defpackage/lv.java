package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lv implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ a62 g;

    public /* synthetic */ lv(a62 a62Var, byte b) {
        this.f = b;
        this.g = a62Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        rl1 rl1Var;
        lq0 lq0VarC;
        char c;
        float fIntBitsToFloat;
        lq0 lq0VarC2;
        lq0 lq0VarC3;
        lq0 lq0VarC4;
        lq0 lq0VarC5;
        byte b = this.f;
        a62 a62Var = this.g;
        switch (b) {
            case 0:
                return new g6(a62Var, (byte) 5);
            case 1:
                a62Var.s();
                return nc2.a;
            default:
                lq0 lq0Var = (lq0) obj;
                bu0 bu0Var = a62Var.d;
                rl1 rl1Var2 = rl1.e;
                if (bu0Var == null) {
                    rl1Var = rl1Var2;
                } else {
                    if (bu0Var.p) {
                        bu0Var = null;
                    }
                    if (bu0Var != null) {
                        z71 z71Var = a62Var.b;
                        long j = a62Var.l().b;
                        int i = d72.c;
                        int iR = z71Var.r((int) (j >> 32));
                        int iR2 = a62Var.b.r((int) (a62Var.l().b & 4294967295L));
                        bu0 bu0Var2 = a62Var.d;
                        long jS = 0;
                        long jS2 = (bu0Var2 == null || (lq0VarC5 = bu0Var2.c()) == null) ? 0L : lq0VarC5.S(a62Var.j(true));
                        bu0 bu0Var3 = a62Var.d;
                        if (bu0Var3 != null && (lq0VarC4 = bu0Var3.c()) != null) {
                            jS = lq0VarC4.S(a62Var.j(false));
                        }
                        bu0 bu0Var4 = a62Var.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (bu0Var4 == null || (lq0VarC3 = bu0Var4.c()) == null) {
                            c = ' ';
                            fIntBitsToFloat = 0.0f;
                        } else {
                            x62 x62VarD = bu0Var.d();
                            c = ' ';
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq0VarC3.S((((long) Float.floatToRawIntBits(x62VarD != null ? x62VarD.a.c(iR).b : 0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & 4294967295L));
                        }
                        bu0 bu0Var5 = a62Var.d;
                        if (bu0Var5 != null && (lq0VarC2 = bu0Var5.c()) != null) {
                            x62 x62VarD2 = bu0Var.d();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (lq0VarC2.S((((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(x62VarD2 != null ? x62VarD2.a.c(iR2).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        int i2 = (int) (jS2 >> c);
                        int i3 = (int) (jS >> c);
                        rl1Var = new rl1(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (bu0Var.a.g.b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jS2 & 4294967295L)), Float.intBitsToFloat((int) (jS & 4294967295L))));
                    } else {
                        rl1Var = rl1Var2;
                    }
                }
                bu0 bu0Var6 = a62Var.d;
                if (bu0Var6 == null || (lq0VarC = bu0Var6.c()) == null) {
                    return null;
                }
                return (lq0VarC.B() && lq0Var.B()) ? u71.d(lq0Var.u(qk.A(lq0VarC), rl1Var.d()), rl1Var.c()) : rl1Var2;
        }
    }
}
