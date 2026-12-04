package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class aw0 implements View.OnTouchListener {
    public final /* synthetic */ bw0 f;

    public aw0(bw0 bw0Var) {
        this.f = bw0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        bw0 bw0Var = this.f;
        yv0 yv0Var = bw0Var.v;
        Handler handler = bw0Var.z;
        kd kdVar = bw0Var.D;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && kdVar != null && kdVar.isShowing() && x >= 0 && x < kdVar.getWidth() && y >= 0 && y < kdVar.getHeight()) {
            handler.postDelayed(yv0Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(yv0Var);
        return false;
    }
}
