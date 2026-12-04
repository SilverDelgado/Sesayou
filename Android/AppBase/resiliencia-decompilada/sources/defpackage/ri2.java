package defpackage;

import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ri2 implements ms, nu0 {
    public final b5 f;
    public final ss g;
    public boolean h;
    public su0 i;
    public uq j = gr.a;

    public ri2(b5 b5Var, ss ssVar) {
        this.f = b5Var;
        this.g = ssVar;
    }

    public final void a() {
        if (!this.h) {
            this.h = true;
            this.f.getView().setTag(R.id.wrapped_composition_tag, null);
            su0 su0Var = this.i;
            if (su0Var != null) {
                su0Var.f(this);
            }
            this.i = null;
        }
        this.g.m();
    }

    public final void c(od0 od0Var) {
        this.f.setOnReadyForComposition(new h8(this, (uq) od0Var, (byte) 8));
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        if (hu0Var == hu0.ON_DESTROY) {
            a();
        } else {
            if (hu0Var != hu0.ON_CREATE || this.h) {
                return;
            }
            c(this.j);
        }
    }
}
