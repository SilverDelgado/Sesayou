package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ex1 extends wr {
    public Object b;
    public Object c;
    public y21 d;
    public y21 e;
    public lv1 f;
    public final rv1 g;
    public final r81 h;

    public ex1() {
        super((byte) 1);
        this.g = new rv1((Object) this, (byte) 2);
        u7 u7Var = new u7(this, (byte) 17);
        dy1.b(dy1.a);
        synchronized (dy1.c) {
            dy1.h = oo.p0(dy1.h, u7Var);
        }
        this.h = new r81(u7Var);
    }

    @Override // defpackage.wr
    public final void c(lv1 lv1Var) {
        this.c = null;
        this.e = null;
    }

    @Override // defpackage.wr
    public final void d() {
        synchronized (this.a) {
            try {
                this.b = this.c;
                if (this.e == null) {
                    this.d = null;
                } else {
                    y21 y21Var = this.d;
                    if (y21Var == null) {
                        y21 y21Var2 = jr1.a;
                        y21Var = new y21();
                        this.d = y21Var;
                    }
                    this.d = this.e;
                    this.e = y21Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wr
    public final void e() {
        this.h.a();
        this.c = null;
        this.e = null;
        synchronized (this.a) {
            this.f = null;
            this.b = null;
            this.d = null;
        }
    }

    @Override // defpackage.wr
    public final kd0 h(lv1 lv1Var) {
        lv1 lv1Var2 = this.f;
        if (lv1Var2 != null && !lv1Var2.equals(lv1Var)) {
            li1.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f = lv1Var;
        return this.g;
    }

    @Override // defpackage.wr
    public final void i(um umVar) {
        this.f = null;
        this.c = null;
        this.e = null;
        d();
    }
}
