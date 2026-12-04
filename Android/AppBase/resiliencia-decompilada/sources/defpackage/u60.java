package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u60 extends p60 implements lz {
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ int o = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = lf.a;
        n = unsafe.objectFieldOffset(u60.class.getDeclaredField("_queue$volatile"));
        l = unsafe.objectFieldOffset(u60.class.getDeclaredField("_delayed$volatile"));
        m = unsafe.objectFieldOffset(u60.class.getDeclaredField("_isCompleted$volatile"));
    }

    public t10 C(long j, Runnable runnable, iw iwVar) {
        return hy.a.C(j, runnable, iwVar);
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        d0(runnable);
    }

    @Override // defpackage.p60
    public final long b0() {
        Unsafe unsafe;
        u60 u60Var;
        Unsafe unsafe2;
        Runnable runnable;
        s60 s60Var;
        l50 l50Var = tm0.p;
        long j = n;
        if (!c0()) {
            e0();
            loop0: while (true) {
                unsafe = lf.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    u60Var = this;
                } else if (objectVolatile instanceof ww0) {
                    ww0 ww0Var = (ww0) objectVolatile;
                    Object objD = ww0Var.d();
                    if (objD != ww0.e) {
                        Runnable runnable2 = (Runnable) objD;
                        u60Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    ww0 ww0VarC = ww0Var.c();
                    while (true) {
                        Unsafe unsafe3 = lf.a;
                        u60Var = this;
                        if (unsafe3.compareAndSwapObject(u60Var, n, objectVolatile, ww0VarC) || unsafe3.getObjectVolatile(u60Var, j) != objectVolatile) {
                            break;
                        }
                        this = u60Var;
                    }
                    this = u60Var;
                } else {
                    u60Var = this;
                    if (objectVolatile != l50Var) {
                        do {
                            unsafe2 = lf.a;
                            if (unsafe2.compareAndSwapObject(u60Var, n, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(u60Var, j) == objectVolatile);
                        this = u60Var;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ze zeVar = u60Var.j;
            if (((zeVar == null || zeVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(u60Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ww0) {
                        long longVolatile = unsafe2.getLongVolatile((ww0) objectVolatile2, ww0.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == l50Var) {
                        return Long.MAX_VALUE;
                    }
                }
                t60 t60Var = (t60) unsafe.getObjectVolatile(u60Var, l);
                if (t60Var != null) {
                    synchronized (t60Var) {
                        s60[] s60VarArr = t60Var.a;
                        s60Var = s60VarArr != null ? s60VarArr[0] : null;
                    }
                    if (s60Var != null) {
                        long jNanoTime = s60Var.f - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void d0(Runnable runnable) {
        e0();
        if (!f0(runnable)) {
            gy.p.d0(runnable);
            return;
        }
        Thread threadG0 = g0();
        if (Thread.currentThread() != threadG0) {
            LockSupport.unpark(threadG0);
        }
    }

    public final void e0() {
        s60 s60VarC;
        t60 t60Var = (t60) lf.a.getObjectVolatile(this, l);
        if (t60Var == null || t60Var.b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (t60Var) {
                try {
                    s60[] s60VarArr = t60Var.a;
                    s60VarC = null;
                    s60 s60Var = s60VarArr != null ? s60VarArr[0] : null;
                    if (s60Var != null) {
                        s60VarC = ((jNanoTime - s60Var.f) > 0L ? 1 : ((jNanoTime - s60Var.f) == 0L ? 0 : -1)) >= 0 ? f0(s60Var) : false ? t60Var.c(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (s60VarC != null);
    }

    public final boolean f0(Runnable runnable) {
        u60 u60Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = lf.a;
            long j = n;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, m) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = lf.a;
                    u60 u60Var2 = this;
                    runnable2 = runnable;
                    u60Var = u60Var2;
                    if (unsafe4.compareAndSwapObject(u60Var2, n, (Object) null, runnable2)) {
                        return true;
                    }
                    if (unsafe4.getObjectVolatile(u60Var, j) != null) {
                        break;
                    }
                    this = u60Var;
                    runnable = runnable2;
                }
                this = u60Var;
                runnable = runnable2;
            } else {
                u60Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof ww0) {
                    ww0 ww0Var = (ww0) objectVolatile;
                    int iA = ww0Var.a(runnable2);
                    if (iA == 0) {
                        return true;
                    }
                    if (iA == 1) {
                        ww0 ww0VarC = ww0Var.c();
                        do {
                            unsafe2 = lf.a;
                            if (unsafe2.compareAndSwapObject(u60Var, n, objectVolatile, ww0VarC)) {
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(u60Var, j) == objectVolatile);
                    } else if (iA == 2) {
                        return false;
                    }
                    this = u60Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == tm0.p) {
                        return false;
                    }
                    ww0 ww0Var2 = new ww0(8, true);
                    ww0Var2.a((Runnable) objectVolatile);
                    ww0Var2.a(runnable2);
                    do {
                        unsafe = lf.a;
                        if (unsafe.compareAndSwapObject(u60Var, n, objectVolatile, ww0Var2)) {
                            return true;
                        }
                    } while (unsafe.getObjectVolatile(u60Var, j) == objectVolatile);
                    this = u60Var;
                    runnable = runnable2;
                }
            }
        }
    }

    public abstract Thread g0();

    public final boolean h0() {
        ze zeVar = this.j;
        if (zeVar != null ? zeVar.isEmpty() : true) {
            Unsafe unsafe = lf.a;
            t60 t60Var = (t60) unsafe.getObjectVolatile(this, l);
            if (t60Var != null && t60Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, n);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ww0) {
                    long longVolatile = unsafe.getLongVolatile((ww0) objectVolatile, ww0.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == tm0.p) {
                }
            }
            return true;
        }
        return false;
    }

    public void i0(long j, s60 s60Var) {
        gy.p.j0(j, s60Var);
    }

    public final void j0(long j, s60 s60Var) {
        u60 u60Var;
        int iB;
        Unsafe unsafe;
        Thread threadG0;
        long j2 = l;
        Unsafe unsafe2 = lf.a;
        if (unsafe2.getIntVolatile(this, m) != 0) {
            u60Var = this;
            iB = 1;
        } else {
            t60 t60Var = (t60) unsafe2.getObjectVolatile(this, j2);
            if (t60Var == null) {
                t60 t60Var2 = new t60();
                t60Var2.c = j;
                while (true) {
                    unsafe = lf.a;
                    u60Var = this;
                    if (unsafe.compareAndSwapObject(u60Var, l, (Object) null, t60Var2) || unsafe.getObjectVolatile(u60Var, j2) != null) {
                        break;
                    } else {
                        this = u60Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(u60Var, j2);
                objectVolatile.getClass();
                t60Var = (t60) objectVolatile;
                unsafe2 = unsafe;
            } else {
                u60Var = this;
            }
            iB = s60Var.b(j, t60Var, u60Var);
        }
        if (iB != 0) {
            if (iB == 1) {
                u60Var.i0(j, s60Var);
                return;
            } else {
                if (iB == 2) {
                    return;
                }
                dk.t("unexpected result");
                return;
            }
        }
        t60 t60Var3 = (t60) unsafe2.getObjectVolatile(u60Var, j2);
        s60 s60Var2 = null;
        if (t60Var3 != null) {
            synchronized (t60Var3) {
                s60[] s60VarArr = t60Var3.a;
                s60Var2 = s60VarArr != null ? s60VarArr[0] : null;
            }
        }
        if (s60Var2 != s60Var || Thread.currentThread() == (threadG0 = u60Var.g0())) {
            return;
        }
        LockSupport.unpark(threadG0);
    }

    @Override // defpackage.lz
    public final void k(long j, zl zlVar) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            q60 q60Var = new q60(this, j2 + jNanoTime, zlVar);
            j0(jNanoTime, q60Var);
            zlVar.y(new ul(q60Var, (byte) 2));
        }
    }

    @Override // defpackage.p60
    public void shutdown() {
        l50 l50Var;
        Unsafe unsafe;
        s60 s60VarC;
        v72.a.set(null);
        lf.a.putIntVolatile(this, m, 1);
        l50 l50Var2 = tm0.p;
        long j = n;
        loop0: while (true) {
            Object objectVolatile = lf.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    l50Var = l50Var2;
                    if (unsafe2.compareAndSwapObject(this, n, (Object) null, l50Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) != null) {
                        break;
                    } else {
                        l50Var2 = l50Var;
                    }
                }
                l50Var2 = l50Var;
            } else {
                l50Var = l50Var2;
                if (objectVolatile instanceof ww0) {
                    ((ww0) objectVolatile).b();
                    break;
                }
                if (objectVolatile == l50Var) {
                    break;
                }
                ww0 ww0Var = new ww0(8, true);
                ww0Var.a((Runnable) objectVolatile);
                do {
                    unsafe = lf.a;
                    if (unsafe.compareAndSwapObject(this, n, objectVolatile, ww0Var)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                l50Var2 = l50Var;
            }
        }
        while (b0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            t60 t60Var = (t60) lf.a.getObjectVolatile(this, l);
            if (t60Var == null) {
                return;
            }
            synchronized (t60Var) {
                s60VarC = t60Var.b() > 0 ? t60Var.c(0) : null;
            }
            if (s60VarC == null) {
                return;
            } else {
                i0(jNanoTime, s60VarC);
            }
        }
    }
}
