package defpackage;

import android.app.Application;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i2 implements Runnable {
    public final /* synthetic */ byte f;
    public Object g;
    public final Object h;

    public i2(yh yhVar, int i, CharSequence charSequence) {
        this.f = (byte) 4;
        this.h = yhVar;
        this.g = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kz0 kz0Var;
        byte b = this.f;
        int i = 0;
        Object obj = this.h;
        switch (b) {
            case 0:
                g2 g2Var = (g2) this.g;
                k2 k2Var = (k2) obj;
                mz0 mz0Var = k2Var.h;
                if (mz0Var != null && (kz0Var = mz0Var.e) != null) {
                    kz0Var.i(mz0Var);
                }
                View view = (View) k2Var.m;
                if (view != null && view.getWindowToken() != null) {
                    if (g2Var.b()) {
                        k2Var.x = g2Var;
                    } else if (g2Var.e != null) {
                        g2Var.d(0, 0, false, false);
                        k2Var.x = g2Var;
                    }
                }
                k2Var.z = null;
                return;
            case 1:
                ((t2) this.g).a = obj;
                return;
            case 2:
                ((Application) this.g).unregisterActivityLifecycleCallbacks((t2) obj);
                return;
            case 3:
                Object obj2 = this.g;
                try {
                    Method method = u2.d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        u2.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                gi giVar = ((yh) obj).a0;
                np0 diVar = giVar.c;
                if (diVar == null) {
                    diVar = new di();
                    giVar.c = diVar;
                }
                diVar.D((CharSequence) this.g);
                return;
            case 5:
                gi giVar2 = ((yh) obj).a0;
                np0 diVar2 = giVar2.c;
                if (diVar2 == null) {
                    diVar2 = new di();
                    giVar2.c = diVar2;
                }
                diVar2.E((bi) this.g);
                return;
            case 6:
                Typeface typeface = (Typeface) obj;
                ae aeVar = (ae) ((gh1) this.g).g;
                if (aeVar != null) {
                    aeVar.k(typeface);
                    return;
                }
                return;
            case 7:
                ((zl) this.g).E((vf0) obj);
                return;
            case EstadoUi.Error.$stable /* 8 */:
                p5.E((cq0) this.g).h(oa1.a((Throwable) obj));
                return;
            case 9:
                zu0 zu0Var = (zu0) obj;
                kw kwVar = zu0Var.i;
                while (true) {
                    try {
                        ((Runnable) this.g).run();
                    } catch (Throwable th2) {
                        wi2.t(r50.f, th2);
                    }
                    Runnable runnableY = zu0Var.Y();
                    if (runnableY == null) {
                        return;
                    }
                    this.g = runnableY;
                    i++;
                    if (i >= 16 && kwVar.W(zu0Var)) {
                        kwVar.V(zu0Var, this);
                        return;
                    }
                    break;
                }
                break;
            case 10:
                ((ma0) this.g).accept(obj);
                return;
            default:
                ((zl) obj).E((c70) this.g);
                return;
        }
    }

    public /* synthetic */ i2(Object obj, Object obj2, byte b, boolean z) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    public /* synthetic */ i2(Object obj, Object obj2, byte b) {
        this.f = b;
        this.h = obj;
        this.g = obj2;
    }
}
