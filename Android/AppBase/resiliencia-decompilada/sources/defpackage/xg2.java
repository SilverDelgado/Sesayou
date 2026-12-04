package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xg2 {
    public wg2 a;

    public xg2(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new vg2(h1.i(i, interpolator, j));
        } else {
            this.a = new tg2(i, interpolator, j);
        }
    }

    public static void a(View view, pg2 pg2Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(pg2Var != null ? new ug2(pg2Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = tg2.e;
        View.OnApplyWindowInsetsListener sg2Var = pg2Var != null ? new sg2(view, pg2Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, sg2Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(sg2Var);
        }
    }
}
