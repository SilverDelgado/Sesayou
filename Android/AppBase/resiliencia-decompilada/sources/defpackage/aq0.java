package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class aq0 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ ml h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq0(ml mlVar, byte b) {
        super(1);
        this.g = b;
        this.h = mlVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        ml mlVar = this.h;
        switch (b) {
            case 0:
                mlVar.cancel();
                break;
            case 1:
                mlVar.cancel();
                break;
            default:
                mlVar.cancel();
                break;
        }
        return nc2Var;
    }
}
