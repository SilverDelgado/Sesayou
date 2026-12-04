package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tk1 implements Runnable {
    public final c81 f;
    public volatile AtomicInteger g = new AtomicInteger(0);
    public final /* synthetic */ wk1 h;

    public tk1(wk1 wk1Var, c81 c81Var) {
        this.h = wk1Var;
        this.f = c81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i81 i81Var;
        String strConcat = "OkHttp ".concat(((ii0) this.h.g.b).f());
        wk1 wk1Var = this.h;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            wk1Var.i.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.f.n(wk1Var.f());
                        i81Var = wk1Var.f;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            uf1 uf1Var = uf1.a;
                            uf1 uf1Var2 = uf1.a;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            sb.append((wk1Var.r ? "canceled " : "") + "call to " + ((ii0) wk1Var.g.b).f());
                            String string = sb.toString();
                            uf1Var2.getClass();
                            uf1.i(string, 4, e);
                        } else {
                            this.f.i(e);
                        }
                        i81Var = wk1Var.f;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        wk1Var.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            d91.i(iOException, th);
                            this.f.i(iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    wk1Var.f.f.n(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            i81Var.f.n(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
