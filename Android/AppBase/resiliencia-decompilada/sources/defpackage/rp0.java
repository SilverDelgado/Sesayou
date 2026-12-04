package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rp0 extends o01 implements qp0 {
    public kd0 t;
    public kd0 u;

    @Override // defpackage.qp0
    public final boolean S(KeyEvent keyEvent) {
        kd0 kd0Var = this.t;
        if (kd0Var != null) {
            return ((Boolean) kd0Var.k(new lp0(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.qp0
    public final boolean k(KeyEvent keyEvent) {
        kd0 kd0Var = this.u;
        if (kd0Var != null) {
            return ((Boolean) kd0Var.k(new lp0(keyEvent))).booleanValue();
        }
        return false;
    }
}
