package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n20 extends fq0 implements kd0 {
    public final /* synthetic */ byte g = 0;
    public final /* synthetic */ ul1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n20(p1 p1Var, o20 o20Var, ul1 ul1Var) {
        super(1);
        this.h = ul1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        z92 z92Var = z92.f;
        ul1 ul1Var = this.h;
        switch (b) {
            case 0:
                o20 o20Var = (o20) obj;
                if (!o20Var.s) {
                    return z92.g;
                }
                if (o20Var.u != null) {
                    kk0.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                o20Var.u = null;
                ul1Var.f = ul1Var.f;
                return z92Var;
            default:
                if (!((wg0) obj).v) {
                    return z92Var;
                }
                ul1Var.f = false;
                return z92.h;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n20(ul1 ul1Var) {
        super(1);
        this.h = ul1Var;
    }
}
