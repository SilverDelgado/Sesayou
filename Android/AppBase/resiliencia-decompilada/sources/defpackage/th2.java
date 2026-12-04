package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class th2 {
    public static final th2 b;
    public final qh2 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = oh2.w;
        } else if (i >= 30) {
            b = mh2.v;
        } else {
            b = qh2.b;
        }
    }

    public th2(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new ph2(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new oh2(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new nh2(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new mh2(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new kh2(this, windowInsets);
        } else if (i >= 28) {
            this.a = new jh2(this, windowInsets);
        } else {
            this.a = new ih2(this, windowInsets);
        }
    }

    public static zk0 a(zk0 zk0Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, zk0Var.a - i);
        int iMax2 = Math.max(0, zk0Var.b - i2);
        int iMax3 = Math.max(0, zk0Var.c - i3);
        int iMax4 = Math.max(0, zk0Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? zk0Var : zk0.b(iMax, iMax2, iMax3, iMax4);
    }

    public static th2 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        th2 th2Var = new th2(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = we2.a;
            th2 th2VarA = re2.a(view);
            qh2 qh2Var = th2Var.a;
            qh2Var.w(th2VarA);
            View rootView = view.getRootView();
            qh2Var.d(rootView);
            qh2Var.o(rootView);
            qh2Var.p();
            qh2Var.y(view.getWindowSystemUiVisibility());
        }
        return th2Var;
    }

    public final WindowInsets b() {
        qh2 qh2Var = this.a;
        if (qh2Var instanceof hh2) {
            return ((hh2) qh2Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof th2) {
            return Objects.equals(this.a, ((th2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        qh2 qh2Var = this.a;
        if (qh2Var == null) {
            return 0;
        }
        return qh2Var.hashCode();
    }

    public th2() {
        this.a = new qh2(this);
    }
}
