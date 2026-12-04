package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class mh2 extends kh2 {
    public static final th2 v = th2.c(WindowInsets.CONSUMED, null);

    public mh2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
    }

    @Override // defpackage.hh2, defpackage.qh2
    public zk0 h(int i) {
        return zk0.c(this.c.getInsets(rh2.a(i)));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public zk0 i(int i) {
        return zk0.c(this.c.getInsetsIgnoringVisibility(rh2.a(i)));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public boolean t(int i) {
        return this.c.isVisible(rh2.a(i));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public final void d(View view) {
    }
}
