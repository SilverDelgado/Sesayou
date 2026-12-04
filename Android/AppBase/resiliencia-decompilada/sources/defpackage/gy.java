package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gy extends u60 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final gy p;
    public static final long q;

    static {
        Long l;
        gy gyVar = new gy();
        p = gyVar;
        gyVar.a0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        q = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.u60, defpackage.lz
    public final t10 C(long j, Runnable runnable, iw iwVar) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return a71.f;
        }
        long jNanoTime = System.nanoTime();
        r60 r60Var = new r60(j2 + jNanoTime, runnable);
        j0(jNanoTime, r60Var);
        return r60Var;
    }

    @Override // defpackage.u60
    public final void d0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.d0(runnable);
    }

    @Override // defpackage.u60
    public final Thread g0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(p.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.u60
    public final void i0(long j, s60 s60Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void k0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = lf.a;
            unsafe.putObjectVolatile(this, u60.n, (Object) null);
            unsafe.putObjectVolatile(this, u60.l, (Object) null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        v72.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    k0();
                    if (h0()) {
                        return;
                    }
                    g0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jB0 = b0();
                    if (jB0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = q + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            k0();
                            if (h0()) {
                                return;
                            }
                            g0();
                            return;
                        }
                        if (jB0 > j2) {
                            jB0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jB0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            k0();
                            if (h0()) {
                                return;
                            }
                            g0();
                            return;
                        }
                        LockSupport.parkNanos(this, jB0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            k0();
            if (!h0()) {
                g0();
            }
            throw th;
        }
    }

    @Override // defpackage.u60, defpackage.p60
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.kw
    public final String toString() {
        return "DefaultExecutor";
    }
}
