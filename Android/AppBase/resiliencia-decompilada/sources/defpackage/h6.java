package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h6 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ b10 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h6(b10 b10Var, byte b) {
        super(1);
        this.g = b;
        this.h = b10Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        b10 b10Var = this.h;
        switch (b) {
            case 0:
                b10Var.show();
                return new g6(b10Var, (byte) 0);
            default:
                b10Var.k.getClass();
                b10Var.j.a();
                return nc2.a;
        }
    }
}
