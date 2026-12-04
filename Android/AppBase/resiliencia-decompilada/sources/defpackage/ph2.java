package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ph2 extends oh2 {
    public ph2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
    }

    @Override // defpackage.hh2, defpackage.qh2
    public List<Rect> e(int i) {
        return this.c.getBoundingRects(sh2.a(i));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public List<Rect> f(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(sh2.a(i));
    }

    @Override // defpackage.hh2, defpackage.qh2
    public void p() {
    }
}
