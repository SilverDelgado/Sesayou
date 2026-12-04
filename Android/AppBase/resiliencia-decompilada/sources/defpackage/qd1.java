package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qd1 extends m22 implements kd0 {
    public final /* synthetic */ rd1 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ kd0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd1(rd1 rd1Var, String str, kd0 kd0Var, gv gvVar) {
        super(1, gvVar);
        this.j = rd1Var;
        this.k = str;
        this.l = kd0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        String str = this.k;
        kd0 kd0Var = this.l;
        return new qd1(this.j, str, kd0Var, (gv) obj).s(nc2.a);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        mp1 mp1VarU = this.j.b.U(this.k);
        try {
            Object objK = this.l.k(mp1VarU);
            wi2.l(mp1VarU, null);
            return objK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }
}
