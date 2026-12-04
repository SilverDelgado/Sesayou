package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qs implements ma1, gw {
    public static final wg g = new wg((byte) 7);
    public final he0 f;

    public qs(he0 he0Var) {
        this.f = he0Var;
    }

    @Override // defpackage.iw
    public final /* bridge */ iw F(hw hwVar) {
        return d91.E(this, hwVar);
    }

    @Override // defpackage.ma1
    public final List a(Integer num) {
        return this.f.E();
    }

    @Override // defpackage.ma1
    public final boolean e() {
        return this.f.C;
    }

    @Override // defpackage.gw
    public final hw getKey() {
        return g;
    }

    @Override // defpackage.iw
    public final /* bridge */ iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    @Override // defpackage.iw
    public final /* bridge */ gw u(hw hwVar) {
        return d91.w(this, hwVar);
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }
}
