package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class li extends w {
    public final Thread i;
    public final p60 j;

    public li(iw iwVar, Thread thread, p60 p60Var) {
        super(iwVar, true);
        this.i = thread;
        this.j = p60Var;
    }

    @Override // defpackage.tn0
    public final void n(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.i;
        if (sm.d(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
