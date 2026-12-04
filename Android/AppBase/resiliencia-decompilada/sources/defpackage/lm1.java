package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lm1 extends x implements lw {
    public final /* synthetic */ qs g;
    public final /* synthetic */ mm1 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public lm1(qs qsVar, mm1 mm1Var) {
        o3 o3Var = o3.G;
        this.g = qsVar;
        this.h = mm1Var;
        super(o3Var);
    }

    @Override // defpackage.lw
    public final void v(iw iwVar, Throwable th) throws Throwable {
        qs qsVar = this.g;
        mm1 mm1Var = this.h;
        vy0.W(th, new k9(qsVar, mm1Var, (byte) 4));
        lw lwVar = (lw) mm1Var.f.u(o3.G);
        if (lwVar == null) {
            throw th;
        }
        lwVar.v(iwVar, th);
    }
}
