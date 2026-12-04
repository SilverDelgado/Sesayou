package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c92 implements Executor {
    public final Executor f;
    public final ArrayDeque g;
    public Runnable h;
    public final Object i;

    public c92(Executor executor) {
        executor.getClass();
        this.f = executor;
        this.g = new ArrayDeque();
        this.i = new Object();
    }

    public final void a() {
        synchronized (this.i) {
            Object objPoll = this.g.poll();
            Runnable runnable = (Runnable) objPoll;
            this.h = runnable;
            if (objPoll != null) {
                this.f.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.i) {
            this.g.offer(new t5(runnable, this, (byte) 3));
            if (this.h == null) {
                a();
            }
        }
    }
}
