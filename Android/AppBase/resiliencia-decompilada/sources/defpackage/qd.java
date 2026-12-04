package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qd extends ib0 {
    public final /* synthetic */ wd o;
    public final /* synthetic */ zd p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(zd zdVar, zd zdVar2, wd wdVar) {
        super(zdVar2);
        this.p = zdVar;
        this.o = wdVar;
    }

    @Override // defpackage.ib0
    public final zw1 b() {
        return this.o;
    }

    @Override // defpackage.ib0
    public final boolean c() {
        zd zdVar = this.p;
        if (zdVar.getInternalPopup().a()) {
            return true;
        }
        zdVar.k.m(zdVar.getTextDirection(), zdVar.getTextAlignment());
        return true;
    }
}
