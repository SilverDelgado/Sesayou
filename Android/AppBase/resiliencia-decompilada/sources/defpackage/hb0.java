package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hb0 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ib0 g;

    public /* synthetic */ hb0(ib0 ib0Var, byte b) {
        this.f = b;
        this.g = ib0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        ib0 ib0Var = this.g;
        switch (b) {
            case 0:
                ViewParent parent = ib0Var.i.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ib0Var.a();
                View view = ib0Var.i;
                if (view.isEnabled() && !view.isLongClickable() && ib0Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    ib0Var.l = true;
                    break;
                }
                break;
        }
    }
}
