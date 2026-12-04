package defpackage;

import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class as extends v {
    public final jd1 o;
    public boolean p;

    public as(MainActivity mainActivity) {
        super(mainActivity);
        this.o = u71.m(null);
    }

    @Override // defpackage.v
    public final void b(he0 he0Var, int i) {
        he0Var.X(420213850);
        int i2 = (he0Var.h(this) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            od0 od0Var = (od0) this.o.getValue();
            if (od0Var == null) {
                he0Var.W(-1238823553);
            } else {
                he0Var.W(98585282);
                od0Var.g(he0Var, 0);
            }
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u(this, i, (byte) 3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return as.class.getName();
    }

    @Override // defpackage.v
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.p;
    }

    public final void setContent(od0 od0Var) {
        this.p = true;
        this.o.setValue(od0Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            e();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
