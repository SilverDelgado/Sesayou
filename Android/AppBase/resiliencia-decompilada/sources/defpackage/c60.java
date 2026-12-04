package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c60 extends fq0 implements kd0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ zc0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c60(zc0 zc0Var, boolean z) {
        super(1);
        this.g = z;
        this.h = zc0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        ((yn1) obj).f(!this.g && ((Boolean) this.h.a()).booleanValue());
        return nc2.a;
    }
}
