package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l90 extends fq0 implements kd0 {
    public final /* synthetic */ yl1 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l90(yl1 yl1Var, int i) {
        super(1);
        this.g = yl1Var;
        this.h = i;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        Boolean boolValueOf = Boolean.valueOf(((t90) obj).L0(this.h));
        this.g.f = boolValueOf;
        return boolValueOf;
    }
}
