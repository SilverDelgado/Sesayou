package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y4 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y4(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        Object obj;
        o32 o32VarB;
        long jNanoTime;
        k2 k2Var;
        switch (this.f) {
            case 0:
                b5 b5Var = (b5) this.g;
                b5Var.removeCallbacks(this);
                MotionEvent motionEvent = b5Var.A0;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                int i = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i = 2;
                }
                b5Var.H(motionEvent, i, b5Var.B0, false);
                return;
            case 1:
                dw0 dw0Var = (dw0) this.g;
                e40 e40Var = dw0Var.h;
                yf yfVar = dw0Var.f;
                if (dw0Var.s) {
                    if (dw0Var.q) {
                        dw0Var.q = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        yfVar.e = jCurrentAnimationTimeMillis;
                        yfVar.g = -1L;
                        yfVar.f = jCurrentAnimationTimeMillis;
                        yfVar.h = 0.5f;
                    }
                    if ((yfVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > yfVar.g + ((long) yfVar.i)) || !dw0Var.e()) {
                        dw0Var.s = false;
                        return;
                    }
                    if (dw0Var.r) {
                        dw0Var.r = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        e40Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (yfVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = yfVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - yfVar.f;
                    yfVar.f = jCurrentAnimationTimeMillis2;
                    dw0Var.u.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * yfVar.d));
                    WeakHashMap weakHashMap = we2.a;
                    e40Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                gi giVar = ((yh) this.g).a0;
                if (giVar.c == null) {
                    giVar.c = new di();
                    return;
                }
                return;
            case 3:
                q00 q00Var = (q00) this.g;
                q00Var.c0.onDismiss(q00Var.k0);
                return;
            case 4:
                e40 e40Var2 = (e40) this.g;
                e40Var2.r = null;
                e40Var2.drawableStateChanged();
                return;
            case 5:
                w70 w70Var = (w70) this.g;
                Context contextJ = w70Var.j();
                if (contextJ == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                w70Var.r0.f(1);
                gi giVar2 = w70Var.r0;
                String string = contextJ.getString(R.string.fingerprint_dialog_touch_sensor);
                g21 g21Var = giVar2.y;
                if (g21Var == null) {
                    g21Var = new g21();
                    giVar2.y = g21Var;
                }
                gi.h(g21Var, string);
                return;
            case 6:
                ob0 ob0Var = (ob0) this.g;
                if (ob0Var.N != null) {
                    ob0Var.c();
                    return;
                }
                return;
            case 7:
                ((dc0) this.g).z(true);
                return;
            case EstadoUi.Error.$stable /* 8 */:
                synchronized (((g21) this.g).a) {
                    obj = ((g21) this.g).f;
                    ((g21) this.g).f = g21.k;
                    break;
                }
                ((g21) this.g).f(obj);
                return;
            case 9:
                break;
            default:
                ActionMenuView actionMenuView = ((Toolbar) this.g).f;
                if (actionMenuView == null || (k2Var = actionMenuView.y) == null) {
                    return;
                }
                k2Var.l();
                return;
        }
        while (true) {
            s32 s32Var = (s32) this.g;
            synchronized (s32Var) {
                o32VarB = s32Var.b();
            }
            if (o32VarB == null) {
                return;
            }
            r32 r32Var = o32VarB.c;
            r32Var.getClass();
            s32 s32Var2 = (s32) this.g;
            boolean zIsLoggable = s32.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                ra1.l(o32VarB, r32Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                s32Var2.e(o32VarB);
                if (zIsLoggable) {
                    ra1.l(o32VarB, r32Var, "finished run in ".concat(ra1.e(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) s32Var2.a.g).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        ra1.l(o32VarB, r32Var, "failed a run in ".concat(ra1.e(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }
}
