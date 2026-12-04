package defpackage;

import android.view.ActionMode;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o9 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ o9(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                q9 q9Var = (q9) this.g;
                m9 m9Var = (m9) this.h;
                n9 n9Var = (n9) this.i;
                ActionMode actionModeStartActionMode = q9Var.a.startActionMode(new q80(m9Var), 1);
                sm.d(q9Var.h, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    n9Var.close();
                    return;
                }
                return;
            case 1:
                sk0 sk0Var = (sk0) this.g;
                rl rlVar = (rl) this.h;
                mn1 mn1Var = (mn1) this.i;
                zx zxVar = (zx) sk0Var.h;
                if (zxVar.g.k()) {
                    rlVar.e(zxVar, new IOException("Canceled"));
                    return;
                } else {
                    rlVar.b(zxVar, mn1Var);
                    return;
                }
            case 2:
                sk0 sk0Var2 = (sk0) this.g;
                ((rl) this.h).e((zx) sk0Var2.h, (Throwable) this.i);
                return;
            default:
                g50 g50Var = (g50) this.g;
                tm0 tm0Var = (tm0) this.h;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.i;
                try {
                    ka0 ka0VarO = np0.o(g50Var.a);
                    if (ka0VarO == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    ja0 ja0Var = (ja0) ka0VarO.a;
                    synchronized (ja0Var.c) {
                        ja0Var.e = threadPoolExecutor;
                        break;
                    }
                    ka0VarO.a.a(new f50(tm0Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    tm0Var.J(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }
}
