package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r61 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ s61 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r61(s61 s61Var, byte b) {
        super(0);
        this.g = b;
        this.h = s61Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        s61 s61Var = this.h;
        switch (b) {
            case 0:
                fm fmVar = s61Var.M;
                fmVar.getClass();
                s61Var.L0(fmVar, s61Var.L);
                break;
            default:
                s61 s61Var2 = s61Var.v;
                if (s61Var2 != null) {
                    s61Var2.Y0();
                }
                break;
        }
        return nc2Var;
    }
}
