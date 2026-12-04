package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gl extends o01 implements t71, pk, v30 {
    public final hl t;
    public boolean u;
    public kd0 v;

    public gl(hl hlVar, kd0 kd0Var) {
        this.t = hlVar;
        this.v = kd0Var;
        hlVar.f = this;
    }

    public final void E0() {
        this.u = false;
        this.t.g = null;
        d91.B(this);
    }

    @Override // defpackage.t71
    public final void J() {
        E0();
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        boolean z = this.u;
        hl hlVar = this.t;
        if (!z) {
            hlVar.g = null;
            u71.n(this, new s4(this, hlVar, (byte) 3));
            if (hlVar.g == null) {
                throw hz1.h("DrawResult not defined, did you forget to call onDraw?");
            }
            this.u = true;
        }
        p1 p1Var = hlVar.g;
        p1Var.getClass();
        ((kd0) p1Var.g).k(fr0Var);
    }

    @Override // defpackage.nz
    public final void a() {
        E0();
    }

    @Override // defpackage.pk
    public final yz b() {
        return to1.Q(this).C;
    }

    @Override // defpackage.pk
    public final long d() {
        return wa2.G(to1.O(this, 4).h);
    }

    @Override // defpackage.pk
    public final mq0 getLayoutDirection() {
        return to1.Q(this).D;
    }

    @Override // defpackage.v30
    public final void k0() {
        E0();
    }

    @Override // defpackage.nz
    public final void o0() {
        E0();
    }

    @Override // defpackage.o01
    public final void y0() {
        E0();
    }

    @Override // defpackage.o01
    public final void x0() {
    }
}
