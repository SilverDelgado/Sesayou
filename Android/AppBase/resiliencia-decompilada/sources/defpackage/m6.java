package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m6 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ p01 h;
    public final /* synthetic */ od0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m6(p01 p01Var, od0 od0Var, int i, byte b) {
        super(2);
        this.g = b;
        this.h = p01Var;
        this.i = od0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        od0 od0Var = this.i;
        p01 p01Var = this.h;
        he0 he0Var = (he0) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                tx.G(p01Var, od0Var, he0Var, ib1.v(1));
                break;
            default:
                to1.f(p01Var, od0Var, he0Var, ib1.v(1));
                break;
        }
        return nc2Var;
    }
}
