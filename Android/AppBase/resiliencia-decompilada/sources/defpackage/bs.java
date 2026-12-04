package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bs extends fq0 implements od0 {
    public final /* synthetic */ byte g = 0;
    public final /* synthetic */ ds h;
    public final /* synthetic */ b5 i;
    public final /* synthetic */ uq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(b5 b5Var, ds dsVar, uq uqVar) {
        super(2);
        this.i = b5Var;
        this.h = dsVar;
        this.j = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        uq uqVar = this.j;
        b5 b5Var = this.i;
        ds dsVar = this.h;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    he0Var.W(866651995);
                    xs.a(b5Var, dsVar.k, uqVar, he0Var, 0);
                    he0Var.p(false);
                }
                break;
            default:
                ((Number) obj2).intValue();
                dsVar.a(b5Var, uqVar, (he0) obj, ib1.v(1));
                break;
        }
        return nc2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(ds dsVar, b5 b5Var, uq uqVar, int i) {
        super(2);
        this.h = dsVar;
        this.i = b5Var;
        this.j = uqVar;
    }
}
