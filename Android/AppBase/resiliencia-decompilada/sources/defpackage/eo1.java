package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class eo1 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ fo1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo1(fo1 fo1Var, byte b) {
        super(1);
        this.g = b;
        this.h = fo1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        fo1 fo1Var = this.h;
        switch (b) {
            case 0:
                return Double.valueOf(fo1Var.n.c(za1.k(((Number) obj).doubleValue(), fo1Var.e, fo1Var.f)));
            default:
                return Double.valueOf(za1.k(fo1Var.k.c(((Number) obj).doubleValue()), fo1Var.e, fo1Var.f));
        }
    }
}
