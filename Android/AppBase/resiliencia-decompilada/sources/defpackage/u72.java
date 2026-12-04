package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u72 implements gw {
    public final Object f;
    public final ThreadLocal g;
    public final w72 h;

    public u72(Object obj, ThreadLocal threadLocal) {
        this.f = obj;
        this.g = threadLocal;
        this.h = new w72(threadLocal);
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        return this.h.equals(hwVar) ? r50.f : this;
    }

    public final void a(Object obj) {
        this.g.set(obj);
    }

    public final Object c() {
        ThreadLocal threadLocal = this.g;
        Object obj = threadLocal.get();
        threadLocal.set(this.f);
        return obj;
    }

    @Override // defpackage.gw
    public final hw getKey() {
        return this.h;
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f + ", threadLocal = " + this.g + ')';
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        if (this.h.equals(hwVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }
}
