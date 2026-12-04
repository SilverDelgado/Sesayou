package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rg0 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ sg0[] h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg0(sg0[] sg0VarArr, byte b) {
        super(2);
        this.g = b;
        this.h = sg0VarArr;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        sg0[] sg0VarArr = this.h;
        switch (b) {
            case 0:
                return Float.valueOf(ec1.n((of1) obj, true, sg0VarArr, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(ec1.n((of1) obj, false, sg0VarArr, ((Number) obj2).floatValue()));
        }
    }
}
