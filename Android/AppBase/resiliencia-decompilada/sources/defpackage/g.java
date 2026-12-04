package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ao g;

    public /* synthetic */ g(ao aoVar, byte b) {
        this.f = b;
        this.g = aoVar;
    }

    @Override // defpackage.zc0
    public final Object a() {
        nz nzVar;
        byte b = this.f;
        ao aoVar = this.g;
        switch (b) {
            case 0:
                jj0 jj0Var = (jj0) wa2.i(aoVar, gj0.a);
                if (jj0Var == null) {
                    nk0.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + jj0Var);
                }
                jj0 jj0Var2 = aoVar.C;
                aoVar.C = jj0Var;
                if (jj0Var2 != null && !sm.d(jj0Var, jj0Var2) && ((nzVar = aoVar.D) != null || !aoVar.K)) {
                    if (nzVar != null) {
                        aoVar.F0(nzVar);
                    }
                    aoVar.D = null;
                    aoVar.L0();
                }
                return nc2.a;
            default:
                aoVar.A.a();
                return Boolean.TRUE;
        }
    }
}
