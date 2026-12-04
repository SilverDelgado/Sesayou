package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vm0 extends hv {
    public byte i;
    public final /* synthetic */ od0 j;
    public final /* synthetic */ gv k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm0(gv gvVar, iw iwVar, od0 od0Var, gv gvVar2) {
        super(gvVar, iwVar);
        this.j = od0Var;
        this.k = gvVar2;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.i;
        if (b != 0) {
            if (b != 1) {
                dk.t("This coroutine had already completed");
                return null;
            }
            this.i = (byte) 2;
            oa1.s(obj);
            return obj;
        }
        this.i = (byte) 1;
        oa1.s(obj);
        od0 od0Var = this.j;
        od0Var.getClass();
        wa2.f(2, od0Var);
        return od0Var.g(this.k, this);
    }
}
