package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class vt {
    public final dp a;
    public final dp b;
    public final dp c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public vt(dp dpVar, dp dpVar2, int i) {
        dp dpVarI = wa2.k(dpVar.b, 12884901888L) ? p5.i(dpVar) : dpVar;
        dp dpVarI2 = wa2.k(dpVar2.b, 12884901888L) ? p5.i(dpVar2) : dpVar2;
        float[] fArrA = tx.o;
        float[] fArr = null;
        if (i == 3) {
            boolean zK = wa2.k(dpVar.b, 12884901888L);
            boolean zK2 = wa2.k(dpVar2.b, 12884901888L);
            if ((!zK || !zK2) && (zK || zK2)) {
                ig2 ig2Var = ((fo1) (zK ? dpVar : dpVar2)).d;
                float[] fArrA2 = zK ? ig2Var.a() : fArrA;
                fArrA = zK2 ? ig2Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(dpVar2, dpVarI, dpVarI2, fArr);
    }

    public long a(long j) {
        float fG = vo.g(j);
        float f = vo.f(j);
        float fD = vo.d(j);
        float fC = vo.c(j);
        dp dpVar = this.b;
        long jD = dpVar.d(fG, f, fD);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = dpVar.e(fG, f, fD);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f2 = fIntBitsToFloat;
        float f3 = fIntBitsToFloat2;
        return this.c.f(f2, f3, fE, fC, this.a);
    }

    public vt(dp dpVar, dp dpVar2, dp dpVar3, float[] fArr) {
        this.a = dpVar;
        this.b = dpVar2;
        this.c = dpVar3;
        this.d = fArr;
    }
}
