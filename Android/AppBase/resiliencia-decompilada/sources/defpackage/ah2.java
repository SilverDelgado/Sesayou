package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ah2 extends gh2 {
    public final WindowInsets.Builder e;

    public ah2(th2 th2Var) {
        super(th2Var);
        WindowInsets windowInsetsB = th2Var.b();
        this.e = windowInsetsB != null ? zg2.c(windowInsetsB) : zg2.b();
    }

    @Override // defpackage.gh2
    public th2 b() {
        a();
        th2 th2VarC = th2.c(this.e.build(), null);
        zk0[] zk0VarArr = this.b;
        qh2 qh2Var = th2VarC.a;
        qh2Var.v(zk0VarArr);
        qh2Var.u(null);
        qh2Var.z(this.c);
        qh2Var.A(this.d);
        return th2VarC;
    }

    @Override // defpackage.gh2
    public void e(zk0 zk0Var) {
        this.e.setMandatorySystemGestureInsets(zk0Var.d());
    }

    @Override // defpackage.gh2
    public void f(zk0 zk0Var) {
        this.e.setStableInsets(zk0Var.d());
    }

    @Override // defpackage.gh2
    public void g(zk0 zk0Var) {
        this.e.setSystemGestureInsets(zk0Var.d());
    }

    @Override // defpackage.gh2
    public void h(zk0 zk0Var) {
        this.e.setSystemWindowInsets(zk0Var.d());
    }

    @Override // defpackage.gh2
    public void i(zk0 zk0Var) {
        this.e.setTappableElementInsets(zk0Var.d());
    }

    public ah2() {
        this.e = zg2.b();
    }
}
