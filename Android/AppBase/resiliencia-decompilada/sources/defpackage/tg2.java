package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import es.uma.seguridad.appbase.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tg2 extends wg2 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final j70 f = new j70();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(xg2 xg2Var, View view) {
        pg2 pg2VarJ = j(view);
        if (pg2VarJ != null) {
            pg2VarJ.b(xg2Var);
            if (pg2VarJ.g == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(xg2Var, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, xg2 xg2Var, th2 th2Var, boolean z) {
        pg2 pg2VarJ = j(view);
        if (pg2VarJ != null) {
            pg2VarJ.f = th2Var;
            if (!z) {
                pg2VarJ.c();
                z = pg2VarJ.g == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), xg2Var, th2Var, z);
            }
        }
    }

    public static void h(View view, th2 th2Var, List list) {
        pg2 pg2VarJ = j(view);
        if (pg2VarJ != null) {
            th2Var = pg2VarJ.d(th2Var, list);
            if (pg2VarJ.g == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), th2Var, list);
            }
        }
    }

    public static void i(View view, xg2 xg2Var, c81 c81Var) {
        pg2 pg2VarJ = j(view);
        if (pg2VarJ != null) {
            pg2VarJ.e(xg2Var, c81Var);
            if (pg2VarJ.g == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), xg2Var, c81Var);
            }
        }
    }

    public static pg2 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof sg2) {
            return ((sg2) tag).a;
        }
        return null;
    }
}
