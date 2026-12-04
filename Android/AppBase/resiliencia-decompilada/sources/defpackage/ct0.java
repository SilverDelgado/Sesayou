package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ct0 extends yj1 implements fp0 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct0(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.m = b;
    }

    @Override // defpackage.zc0
    public final Object a() {
        return get();
    }

    @Override // defpackage.ql
    public final bp0 e() {
        bm1.a.getClass();
        return this;
    }

    @Override // defpackage.fp0
    public final Object get() {
        byte b = this.m;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((wz1) obj).getValue();
            case 1:
                return obj.getClass().getSimpleName();
            case 2:
                return ((wz1) obj).getValue();
            default:
                return ((wz1) obj).getValue();
        }
    }
}
