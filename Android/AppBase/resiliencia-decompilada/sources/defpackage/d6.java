package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d6 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ long g;

    public /* synthetic */ d6(long j, byte b) {
        this.f = b;
        this.g = j;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        zl zlVar;
        Object rn1Var;
        byte b = this.f;
        long j = this.g;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                hl hlVar = (hl) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (hlVar.f.d() >> 32)) / 2.0f;
                return hlVar.a(new e6(fIntBitsToFloat, wa2.h(hlVar, fIntBitsToFloat), new ii(5, j)));
            case 1:
                yj yjVar = (yj) obj;
                kd0 kd0Var = yjVar.b;
                if (kd0Var != null && (zlVar = yjVar.a) != null) {
                    try {
                        rn1Var = kd0Var.k(Long.valueOf(j));
                    } catch (Throwable th) {
                        rn1Var = new rn1(th);
                    }
                    zlVar.h(rn1Var);
                    break;
                }
                return nc2Var;
            default:
                ((bv1) obj).a(lu1.a, new ku1(rf0.f, this.g, ju1.g, true));
                return nc2Var;
        }
    }
}
