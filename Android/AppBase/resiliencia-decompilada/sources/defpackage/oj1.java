package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oj1 extends w implements um, lv1 {
    public final ik i;

    public oj1(iw iwVar, ik ikVar) {
        super(iwVar, true);
        this.i = ikVar;
    }

    @Override // defpackage.lv1
    public final Object a(gv gvVar, Object obj) {
        return this.i.a(gvVar, obj);
    }

    @Override // defpackage.lv1
    public final Object c(Object obj) {
        return this.i.c(obj);
    }

    @Override // defpackage.tn0, defpackage.mn0, defpackage.um
    public final void d(CancellationException cancellationException) {
        Object objL = L();
        if (objL instanceof zp) {
            return;
        }
        if ((objL instanceof sn0) && ((sn0) objL).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new nn0(z(), null, this);
        }
        t(cancellationException);
    }

    @Override // defpackage.w
    public final void f0(Throwable th, boolean z) {
        if (this.i.e(th, false) || z) {
            return;
        }
        wi2.t(this.h, th);
    }

    @Override // defpackage.um
    public final Object g() {
        return this.i.g();
    }

    @Override // defpackage.w
    public final void g0(Object obj) {
        this.i.e(null, false);
    }

    @Override // defpackage.um
    public final hk iterator() {
        ik ikVar = this.i;
        ikVar.getClass();
        return new hk(ikVar);
    }

    @Override // defpackage.um
    public final Object l(gv gvVar) {
        return this.i.l(gvVar);
    }

    @Override // defpackage.tn0
    public final void t(CancellationException cancellationException) {
        this.i.e(cancellationException, true);
        s(cancellationException);
    }
}
