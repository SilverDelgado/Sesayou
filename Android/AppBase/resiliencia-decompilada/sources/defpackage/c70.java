package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c70 extends b70 implements lz {
    public final Executor h;

    public c70(Executor executor) {
        this.h = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // defpackage.lz
    public final t10 C(long j, Runnable runnable, iw iwVar) {
        Executor executor = this.h;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                qk.p(iwVar, cancellationException);
            }
        }
        return scheduledFutureSchedule != null ? new s10(scheduledFutureSchedule) : gy.p.C(j, runnable, iwVar);
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        try {
            this.h.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            qk.p(iwVar, cancellationException);
            uy uyVar = l10.a;
            oy.h.V(iwVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.h;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c70) && ((c70) obj).h == this.h;
    }

    public final int hashCode() {
        return System.identityHashCode(this.h);
    }

    @Override // defpackage.lz
    public final void k(long j, zl zlVar) {
        Executor executor = this.h;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            i2 i2Var = new i2(this, zlVar, (byte) 11, false);
            iw iwVar = zlVar.j;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(i2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                qk.p(iwVar, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            zlVar.y(new ul(scheduledFutureSchedule, (byte) 0));
        } else {
            gy.p.k(j, zlVar);
        }
    }

    @Override // defpackage.kw
    public final String toString() {
        return this.h.toString();
    }
}
