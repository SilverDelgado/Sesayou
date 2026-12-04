package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hq0 implements jm1, lw {
    public final iw f;
    public final od0 g;
    public final ev h;
    public pz1 i;

    public hq0(iw iwVar, od0 od0Var) {
        this.f = iwVar;
        this.g = od0Var;
        this.h = p5.b(iwVar.q(this));
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        return d91.E(this, hwVar);
    }

    @Override // defpackage.jm1
    public final void a() {
        pz1 pz1Var = this.i;
        if (pz1Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            pz1Var.d(cancellationException);
        }
        this.i = wi2.v(this.h, null, this.g, 3);
    }

    @Override // defpackage.jm1
    public final void c() {
        pz1 pz1Var = this.i;
        if (pz1Var != null) {
            pz1Var.t(new eb0((byte) 1));
        }
        this.i = null;
    }

    @Override // defpackage.jm1
    public final void e() {
        pz1 pz1Var = this.i;
        if (pz1Var != null) {
            pz1Var.t(new eb0((byte) 1));
        }
        this.i = null;
    }

    @Override // defpackage.gw
    public final hw getKey() {
        return o3.G;
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        return d91.w(this, hwVar);
    }

    @Override // defpackage.lw
    public final void v(iw iwVar, Throwable th) throws Throwable {
        qs qsVar = (qs) iwVar.u(qs.g);
        if (qsVar != null) {
            vy0.W(th, new k9(qsVar, this, (byte) 4));
        }
        lw lwVar = (lw) this.f.u(o3.G);
        if (lwVar == null) {
            throw th;
        }
        lwVar.v(iwVar, th);
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }
}
