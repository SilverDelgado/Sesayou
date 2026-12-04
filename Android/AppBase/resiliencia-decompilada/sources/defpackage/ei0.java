package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ei0 extends gi0 {
    public final /* synthetic */ byte d;
    public final ol e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ei0(dn1 dn1Var, i81 i81Var, jv jvVar, ol olVar, byte b) {
        super(dn1Var, i81Var, jvVar);
        this.d = b;
        this.e = olVar;
    }

    @Override // defpackage.gi0
    public final Object a(g81 g81Var, Object[] objArr) {
        byte b = this.d;
        ol olVar = this.e;
        switch (b) {
            case 0:
                return olVar.i(g81Var);
            default:
                ml mlVar = (ml) olVar.i(g81Var);
                gv gvVar = (gv) objArr[objArr.length - 1];
                try {
                    zl zlVar = new zl(1, p5.E(gvVar));
                    zlVar.v();
                    zlVar.x(new aq0(mlVar, (byte) 2));
                    mlVar.b(new bq0(zlVar, (byte) 2));
                    return zlVar.u();
                } catch (Exception e) {
                    p5.Z(e, gvVar);
                    return sw.f;
                }
        }
    }
}
