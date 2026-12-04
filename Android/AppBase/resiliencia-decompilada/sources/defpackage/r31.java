package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r31 implements xl, dg2 {
    public final zl f;
    public final /* synthetic */ s31 g;

    public r31(s31 s31Var, zl zlVar) {
        this.g = s31Var;
        this.f = zlVar;
    }

    @Override // defpackage.dg2
    public final void a(tt1 tt1Var, int i) {
        this.f.a(tt1Var, i);
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.f.j;
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        this.f.h(obj);
    }

    @Override // defpackage.xl
    public final void i(Object obj, pd0 pd0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s31.n;
        s31 s31Var = this.g;
        atomicReferenceFieldUpdater.set(s31Var, null);
        q qVar = new q(s31Var, this, (byte) 17);
        zl zlVar = this.f;
        zlVar.D(nc2.a, zlVar.h, new yl((Object) qVar, (byte) 0));
    }

    @Override // defpackage.xl
    public final l50 j(Object obj, pd0 pd0Var) {
        s31 s31Var = this.g;
        yl ylVar = new yl(s31Var, this);
        l50 l50VarJ = this.f.j((nc2) obj, ylVar);
        if (l50VarJ != null) {
            s31.n.set(s31Var, null);
        }
        return l50VarJ;
    }

    @Override // defpackage.xl
    public final boolean m(Throwable th) {
        return this.f.m(th);
    }

    @Override // defpackage.xl
    public final void r(Object obj) {
        this.f.r(obj);
    }
}
