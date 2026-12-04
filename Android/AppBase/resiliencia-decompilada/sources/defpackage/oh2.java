package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class oh2 extends nh2 {
    public static final th2 w = th2.c(WindowInsets.CONSUMED, null);

    public oh2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
    }

    @Override // defpackage.mh2, defpackage.hh2, defpackage.qh2
    public zk0 h(int i) {
        return zk0.c(this.c.getInsets(sh2.a(i)));
    }

    @Override // defpackage.mh2, defpackage.hh2, defpackage.qh2
    public zk0 i(int i) {
        return zk0.c(this.c.getInsetsIgnoringVisibility(sh2.a(i)));
    }

    @Override // defpackage.mh2, defpackage.hh2, defpackage.qh2
    public boolean t(int i) {
        return this.c.isVisible(sh2.a(i));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public void o(View view) {
    }
}
