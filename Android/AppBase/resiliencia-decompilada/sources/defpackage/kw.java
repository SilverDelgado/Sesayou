package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kw extends x implements gw {
    public static final jw g = new jw(o3.F, new q2(13));

    public kw() {
        super(o3.F);
    }

    @Override // defpackage.x, defpackage.iw
    public final iw F(hw hwVar) {
        hwVar.getClass();
        if (hwVar instanceof jw) {
            jw jwVar = (jw) hwVar;
            hw hwVar2 = this.f;
            if ((hwVar2 != jwVar && jwVar.g != hwVar2) || ((gw) jwVar.f.k(this)) == null) {
                return this;
            }
        } else if (o3.F != hwVar) {
            return this;
        }
        return r50.f;
    }

    public void V(iw iwVar, Runnable runnable) {
        oy.i.V(iwVar, runnable);
    }

    public boolean W(iw iwVar) {
        return !(this instanceof jc2);
    }

    public kw X(int i) {
        vy0.j(i);
        return new zu0(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + tx.a0(this);
    }

    @Override // defpackage.x, defpackage.iw
    public final gw u(hw hwVar) {
        gw gwVar;
        hwVar.getClass();
        if (hwVar instanceof jw) {
            jw jwVar = (jw) hwVar;
            hw hwVar2 = this.f;
            if ((hwVar2 == jwVar || jwVar.g == hwVar2) && (gwVar = (gw) jwVar.f.k(this)) != null) {
                return gwVar;
            }
        } else if (o3.F == hwVar) {
            return this;
        }
        return null;
    }
}
