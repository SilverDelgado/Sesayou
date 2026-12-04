package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import es.uma.seguridad.appbase.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class wz0 {
    public final Context a;
    public final mz0 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public zz0 h;
    public uz0 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final vz0 k = new vz0(this);

    public wz0(Context context, mz0 mz0Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = mz0Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final uz0 a() {
        uz0 rz1Var = this.i;
        if (rz1Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                rz1Var = new qm(context2, this.e, this.d, this.c);
            } else {
                rz1Var = new rz1(context2, this.b, this.e, this.d, this.c);
            }
            rz1Var.l(this.b);
            rz1Var.r(this.k);
            rz1Var.n(this.e);
            rz1Var.e(this.h);
            rz1Var.o(this.g);
            rz1Var.p(this.f);
            this.i = rz1Var;
        }
        return rz1Var;
    }

    public final boolean b() {
        uz0 uz0Var = this.i;
        return uz0Var != null && uz0Var.a();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        uz0 uz0VarA = a();
        uz0VarA.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = we2.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            uz0VarA.q(i);
            uz0VarA.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            uz0VarA.f = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        uz0VarA.c();
    }
}
