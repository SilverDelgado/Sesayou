package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class um0 extends pn1 {
    public byte g;
    public final /* synthetic */ od0 h;
    public final /* synthetic */ gv i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um0(gv gvVar, gv gvVar2, od0 od0Var) {
        super(gvVar);
        this.h = od0Var;
        this.i = gvVar2;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.g;
        if (b != 0) {
            if (b != 1) {
                dk.t("This coroutine had already completed");
                return null;
            }
            this.g = (byte) 2;
            oa1.s(obj);
            return obj;
        }
        this.g = (byte) 1;
        oa1.s(obj);
        od0 od0Var = this.h;
        od0Var.getClass();
        wa2.f(2, od0Var);
        return od0Var.g(this.i, this);
    }
}
