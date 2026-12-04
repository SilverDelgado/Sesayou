package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ yl1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4(yl1 yl1Var, byte b) {
        super(1);
        this.g = b;
        this.h = yl1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        boolean z;
        byte b = this.g;
        yl1 yl1Var = this.h;
        switch (b) {
            case 0:
                yl1Var.f = (t90) obj;
                return Boolean.TRUE;
            case 1:
                wg0 wg0Var = (wg0) obj;
                Object obj2 = yl1Var.f;
                if (obj2 == null && wg0Var.v) {
                    yl1Var.f = wg0Var;
                } else if (obj2 != null) {
                    wg0Var.getClass();
                }
                return Boolean.TRUE;
            default:
                Object obj3 = (aa2) obj;
                if (((o01) obj3).f.s) {
                    yl1Var.f = obj3;
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
