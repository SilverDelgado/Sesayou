package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k40 extends ak1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k40(zc0 zc0Var, byte b) {
        super(zc0Var);
        this.b = b;
    }

    @Override // defpackage.ak1
    public final sc a(Object obj) {
        switch (this.b) {
            case 0:
                return new sc(this, obj, obj == null, v01.w, true);
            default:
                return new sc(this, obj, obj == null, null, false);
        }
    }
}
