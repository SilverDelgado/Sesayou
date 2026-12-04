package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i12 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ j12 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i12(j12 j12Var, byte b) {
        super(2);
        this.g = b;
        this.h = j12Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        j12 j12Var = this.h;
        switch (b) {
            case 0:
                j12Var.a().g = (ns) obj2;
                break;
            case 1:
                rr0 rr0VarA = j12Var.a();
                ((dr0) obj).c0(new nr0(rr0VarA, (od0) obj2, rr0VarA.u));
                break;
            default:
                dr0 dr0Var = (dr0) obj;
                m12 m12Var = j12Var.a;
                rr0 rr0Var = dr0Var.L;
                if (rr0Var == null) {
                    rr0Var = new rr0(dr0Var, m12Var);
                    dr0Var.L = rr0Var;
                }
                j12Var.b = rr0Var;
                j12Var.a().h();
                rr0 rr0VarA2 = j12Var.a();
                if (rr0VarA2.h != m12Var) {
                    rr0VarA2.h = m12Var;
                    rr0VarA2.i(false);
                    dr0.V(rr0VarA2.f, false, 7);
                }
                break;
        }
        return nc2Var;
    }
}
