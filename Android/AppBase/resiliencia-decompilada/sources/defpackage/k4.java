package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k4 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ b5 g;

    public /* synthetic */ k4(b5 b5Var, byte b) {
        this.f = b;
        this.g = b5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        b5 b5Var = this.g;
        switch (b) {
            case 0:
                ze zeVar = b5Var.n;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!zeVar.isEmpty()) {
                    try {
                        ((zc0) zeVar.removeLast()).a();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            case 1:
                b5Var.I0 = false;
                MotionEvent motionEvent = b5Var.A0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    b5Var.G(motionEvent);
                    return;
                } else {
                    dk.t("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                b5.l(b5Var.getRoot());
                return;
            default:
                b5.l(b5Var.getRoot());
                return;
        }
    }
}
