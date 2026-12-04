package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends fq0 implements kd0 {
    public final /* synthetic */ di1 g;
    public final /* synthetic */ zc0 h;
    public final /* synthetic */ hi1 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ mq0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(di1 di1Var, zc0 zc0Var, hi1 hi1Var, String str, mq0 mq0Var) {
        super(1);
        this.g = di1Var;
        this.h = zc0Var;
        this.i = hi1Var;
        this.j = str;
        this.k = mq0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        di1 di1Var = this.g;
        di1Var.u.addView(di1Var, di1Var.v);
        di1Var.o(this.h, this.i, this.j, this.k);
        return new g6(di1Var, (byte) 1);
    }
}
