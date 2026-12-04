package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class kh2 extends jh2 {
    public zk0 s;
    public zk0 t;
    public zk0 u;

    public kh2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
        this.s = null;
        this.t = null;
        this.u = null;
    }

    @Override // defpackage.qh2
    public zk0 j() {
        zk0 zk0Var = this.t;
        if (zk0Var != null) {
            return zk0Var;
        }
        zk0 zk0VarC = zk0.c(this.c.getMandatorySystemGestureInsets());
        this.t = zk0VarC;
        return zk0VarC;
    }

    @Override // defpackage.qh2
    public zk0 l() {
        zk0 zk0Var = this.s;
        if (zk0Var != null) {
            return zk0Var;
        }
        zk0 zk0VarC = zk0.c(this.c.getSystemGestureInsets());
        this.s = zk0VarC;
        return zk0VarC;
    }

    @Override // defpackage.qh2
    public zk0 n() {
        zk0 zk0Var = this.u;
        if (zk0Var != null) {
            return zk0Var;
        }
        zk0 zk0VarC = zk0.c(this.c.getTappableElementInsets());
        this.u = zk0VarC;
        return zk0VarC;
    }

    @Override // defpackage.hh2, defpackage.qh2
    public th2 q(int i, int i2, int i3, int i4) {
        return th2.c(this.c.inset(i, i2, i3, i4), null);
    }

    @Override // defpackage.ih2, defpackage.qh2
    public void x(zk0 zk0Var) {
    }
}
