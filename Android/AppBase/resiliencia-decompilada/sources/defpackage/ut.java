package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ut extends vt {
    public final fo1 e;
    public final fo1 f;
    public final float[] g;

    public ut(fo1 fo1Var, fo1 fo1Var2) {
        float[] fArrM;
        super(fo1Var2, fo1Var, fo1Var2, null);
        this.e = fo1Var;
        this.f = fo1Var2;
        float[] fArr = b3.c.b;
        ig2 ig2Var = fo1Var.d;
        float[] fArr2 = fo1Var.i;
        ig2 ig2Var2 = fo1Var2.d;
        float[] fArr3 = fo1Var2.j;
        if (p5.q(ig2Var, ig2Var2)) {
            fArrM = p5.M(fArr3, fArr2);
        } else {
            float[] fArrA = ig2Var.a();
            float[] fArrA2 = ig2Var2.a();
            ig2 ig2Var3 = tx.l;
            fArrM = p5.M(p5.q(ig2Var2, ig2Var3) ? fArr3 : p5.F(p5.M(p5.o(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), fo1Var2.i)), p5.q(ig2Var, ig2Var3) ? fArr2 : p5.M(p5.o(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrM;
    }

    @Override // defpackage.vt
    public final long a(long j) {
        float fG = vo.g(j);
        float f = vo.f(j);
        float fD = vo.d(j);
        float fC = vo.c(j);
        bo1 bo1Var = this.e.p;
        float fC2 = (float) bo1Var.c(fG);
        float fC3 = (float) bo1Var.c(f);
        float fC4 = (float) bo1Var.c(fD);
        float[] fArr = this.g;
        float f2 = (fArr[6] * fC4) + (fArr[3] * fC3) + (fArr[0] * fC2);
        float f3 = (fArr[7] * fC4) + (fArr[4] * fC3) + (fArr[1] * fC2);
        float f4 = (fArr[8] * fC4) + (fArr[5] * fC3) + (fArr[2] * fC2);
        fo1 fo1Var = this.f;
        bo1 bo1Var2 = fo1Var.m;
        return to1.a((float) bo1Var2.c(f2), (float) bo1Var2.c(f3), (float) bo1Var2.c(f4), fC, fo1Var);
    }
}
