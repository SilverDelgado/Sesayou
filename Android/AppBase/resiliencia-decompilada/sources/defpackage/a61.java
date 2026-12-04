package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 extends hv {
    public /* synthetic */ Object i;
    public final /* synthetic */ a4 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a61(a4 a4Var, hv hvVar) {
        super(hvVar);
        this.j = a4Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.h(0L, 0L, this);
    }
}
