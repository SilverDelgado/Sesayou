package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class is1 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ms1 g;

    public /* synthetic */ is1(ms1 ms1Var, byte b) {
        this.f = b;
        this.g = ms1Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        ms1 ms1Var = this.g;
        switch (b) {
            case 0:
                return Boolean.valueOf(ms1Var.s);
            default:
                t90 t90Var = ms1Var.U;
                if (!t90Var.f.s) {
                    return null;
                }
                s90 s90VarJ0 = t90Var.J0();
                int iOrdinal = s90VarJ0.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return null;
                    }
                    dk.n();
                    return null;
                }
                if (s90VarJ0.a()) {
                    return t90Var.H0(null);
                }
                t90 t90VarF = ((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f();
                if (t90VarF != null) {
                    return t90VarF.H0(to1.P(t90Var));
                }
                return null;
        }
    }
}
