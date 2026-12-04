package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a91 extends fq0 implements kd0 {
    public final /* synthetic */ t90 g;
    public final /* synthetic */ t90 h;
    public final /* synthetic */ t90 i;
    public final /* synthetic */ byte j;
    public final /* synthetic */ qa k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a91(t90 t90Var, t90 t90Var2, t90 t90Var3, int i, qa qaVar) {
        super(1);
        this.g = t90Var;
        this.h = t90Var2;
        this.i = t90Var3;
        this.j = i;
        this.k = qaVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        lh lhVar = (lh) obj;
        t90 t90Var = this.h;
        if (this.g != ((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f()) {
            return Boolean.TRUE;
        }
        boolean zY = dw1.y(t90Var, this.i, this.j, this.k);
        Boolean boolValueOf = Boolean.valueOf(zY);
        if (zY || !lhVar.a()) {
            return boolValueOf;
        }
        return null;
    }
}
