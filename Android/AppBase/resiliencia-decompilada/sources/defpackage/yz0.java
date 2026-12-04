package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yz0 extends bw0 implements oz0 {
    public static final Method H;
    public p1 G;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                H = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.oz0
    public final void e(mz0 mz0Var, MenuItem menuItem) {
        p1 p1Var = this.G;
        if (p1Var != null) {
            p1Var.e(mz0Var, menuItem);
        }
    }

    @Override // defpackage.oz0
    public final void i(mz0 mz0Var, pz0 pz0Var) {
        p1 p1Var = this.G;
        if (p1Var != null) {
            p1Var.i(mz0Var, pz0Var);
        }
    }

    @Override // defpackage.bw0
    public final e40 q(Context context, boolean z) {
        xz0 xz0Var = new xz0(context, z);
        xz0Var.setHoverListener(this);
        return xz0Var;
    }
}
