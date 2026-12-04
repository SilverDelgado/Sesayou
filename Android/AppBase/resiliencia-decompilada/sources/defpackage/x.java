package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x implements gw {
    public final hw f;

    public x(hw hwVar) {
        this.f = hwVar;
    }

    @Override // defpackage.iw
    public /* bridge */ iw F(hw hwVar) {
        return d91.E(this, hwVar);
    }

    @Override // defpackage.gw
    public final hw getKey() {
        return this.f;
    }

    @Override // defpackage.iw
    public final /* bridge */ iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    @Override // defpackage.iw
    public /* bridge */ gw u(hw hwVar) {
        return d91.w(this, hwVar);
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }
}
