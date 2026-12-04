package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ow extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(ow.class, "workerCtl$volatile");
    public static final /* synthetic */ long o = lf.a.objectFieldOffset(ow.class.getDeclaredField("workerCtl$volatile"));
    public final mi2 f;
    public final yl1 g;
    public pw h;
    public long i;
    private volatile int indexInArray;
    public long j;
    public int k;
    public boolean l;
    public final /* synthetic */ qw m;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public ow(qw qwVar, int i) {
        this.m = qwVar;
        setDaemon(true);
        setContextClassLoader(qw.class.getClassLoader());
        this.f = new mi2();
        this.g = new yl1();
        this.h = pw.i;
        this.nextParkedWorker = qw.p;
        int iNanoTime = (int) System.nanoTime();
        this.k = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final p32 a(boolean z) {
        p32 p32VarE;
        p32 p32VarE2;
        long j;
        Unsafe unsafe;
        pw pwVar = this.h;
        qw qwVar = this.m;
        p32 p32Var = null;
        mi2 mi2Var = this.f;
        pw pwVar2 = pw.f;
        if (pwVar != pwVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qw.n;
            do {
                j = atomicLongFieldUpdater.get(qwVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mi2Var.getClass();
                    long j2 = mi2.f;
                    loop1: while (true) {
                        Unsafe unsafe2 = lf.a;
                        p32 p32Var2 = (p32) unsafe2.getObjectVolatile(mi2Var, j2);
                        if (p32Var2 == null || !p32Var2.g) {
                            int intVolatile = unsafe2.getIntVolatile(mi2Var, mi2.e);
                            int intVolatile2 = unsafe2.getIntVolatile(mi2Var, mi2.g);
                            while (intVolatile != intVolatile2 && lf.a.getIntVolatile(mi2Var, mi2.d) != 0) {
                                intVolatile2--;
                                p32 p32VarD = mi2Var.d(intVolatile2, true);
                                if (p32VarD != null) {
                                    p32Var = p32VarD;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = lf.a;
                            if (unsafe.compareAndSwapObject(mi2Var, mi2.f, p32Var2, (Object) null)) {
                                p32Var = p32Var2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(mi2Var, j2) == p32Var2);
                    }
                    if (p32Var != null) {
                        return p32Var;
                    }
                    p32 p32Var3 = (p32) qwVar.k.d();
                    return p32Var3 == null ? i(1) : p32Var3;
                }
            } while (!qw.n.compareAndSet(qwVar, j, j - 4398046511104L));
            this.h = pwVar2;
        }
        if (z) {
            boolean z2 = d(qwVar.f * 2) == 0;
            if (z2 && (p32VarE2 = e()) != null) {
                return p32VarE2;
            }
            mi2Var.getClass();
            p32 p32VarC = (p32) lf.a.getAndSetObject(mi2Var, mi2.f, (Object) null);
            if (p32VarC == null) {
                p32VarC = mi2Var.c();
            }
            if (p32VarC != null) {
                return p32VarC;
            }
            if (!z2 && (p32VarE = e()) != null) {
                return p32VarE;
            }
        } else {
            p32 p32VarE3 = e();
            if (p32VarE3 != null) {
                return p32VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.k;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.k = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final p32 e() {
        int iD = d(2);
        qw qwVar = this.m;
        re0 re0Var = qwVar.k;
        re0 re0Var2 = qwVar.j;
        if (iD == 0) {
            p32 p32Var = (p32) re0Var2.d();
            return p32Var != null ? p32Var : (p32) re0Var.d();
        }
        p32 p32Var2 = (p32) re0Var.d();
        return p32Var2 != null ? p32Var2 : (p32) re0Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.m.i);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(pw pwVar) {
        pw pwVar2 = this.h;
        boolean z = pwVar2 == pw.f;
        if (z) {
            qw.n.addAndGet(this.m, 4398046511104L);
        }
        if (pwVar2 != pwVar) {
            this.h = pwVar;
        }
        return z;
    }

    public final p32 i(int i) {
        int i2;
        long j;
        p32 p32VarC;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qw.n;
        qw qwVar = this.m;
        int i3 = (int) (atomicLongFieldUpdater.get(qwVar) & 2097151);
        p32 p32Var = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            ow owVar = (ow) qwVar.l.b(iD);
            if (owVar == null || owVar == this) {
                i2 = i3;
            } else {
                mi2 mi2Var = owVar.f;
                if (i != 3) {
                    mi2Var.getClass();
                    Unsafe unsafe2 = lf.a;
                    int intVolatile = unsafe2.getIntVolatile(mi2Var, mi2.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(mi2Var, mi2.g);
                    boolean z = i == 1;
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (lf.a.getIntVolatile(mi2Var, mi2.d) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            p32 p32VarD = mi2Var.d(intVolatile, z);
                            if (p32VarD != null) {
                                p32VarC = p32VarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        p32VarC = p32Var;
                        break;
                    }
                } else {
                    p32VarC = mi2Var.c();
                    i2 = i3;
                    j = 0;
                }
                yl1 yl1Var = this.g;
                if (p32VarC == null) {
                    j2 = -1;
                    long j4 = mi2.f;
                    while (true) {
                        p32 p32Var2 = (p32) lf.a.getObjectVolatile(mi2Var, j4);
                        if (p32Var2 != null) {
                            if (((p32Var2.g ? 1 : 2) & i) != 0) {
                                t32.f.getClass();
                                mi2 mi2Var2 = mi2Var;
                                long jNanoTime = System.nanoTime() - p32Var2.f;
                                long j5 = t32.b;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = lf.a;
                                    if (unsafe.compareAndSwapObject(mi2Var2, mi2.f, p32Var2, (Object) null)) {
                                        yl1Var.f = p32Var2;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(mi2Var2, j4) == p32Var2);
                                mi2Var = mi2Var2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    yl1Var.f = p32VarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    p32 p32Var3 = (p32) yl1Var.f;
                    yl1Var.f = null;
                    return p32Var3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            p32Var = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.j = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (qw.o.get(this.m) == 0) {
                    pw pwVar = this.h;
                    pw pwVar2 = pw.j;
                    if (pwVar == pwVar2) {
                        break loop0;
                    }
                    p32 p32VarA = a(this.l);
                    if (p32VarA != null) {
                        this.j = 0L;
                        qw qwVar = this.m;
                        this.i = 0L;
                        if (this.h == pw.h) {
                            this.h = pw.g;
                        }
                        if (!p32VarA.g) {
                            try {
                                p32VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(pw.g) && !qwVar.u() && !qwVar.q(qw.n.get(qwVar))) {
                            qwVar.u();
                        }
                        try {
                            p32VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        qw.n.addAndGet(qwVar, -2097152L);
                        if (this.h == pwVar2) {
                            break;
                        }
                        this.h = pw.i;
                        break;
                    }
                    this.l = false;
                    if (this.j == 0) {
                        Object obj = this.nextParkedWorker;
                        l50 l50Var = qw.p;
                        if (obj != l50Var) {
                            int i = -1;
                            lf.a.putIntVolatile(this, o, -1);
                            while (this.nextParkedWorker != qw.p) {
                                Unsafe unsafe = lf.a;
                                long j = o;
                                if (unsafe.getIntVolatile(this, j) != i) {
                                    break;
                                }
                                qw qwVar2 = this.m;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = qw.o;
                                if (atomicIntegerFieldUpdater.get(qwVar2) != 0) {
                                    break;
                                }
                                pw pwVar3 = this.h;
                                pw pwVar4 = pw.j;
                                if (pwVar3 == pwVar4) {
                                    break;
                                }
                                h(pw.h);
                                Thread.interrupted();
                                if (this.i == 0) {
                                    this.i = System.nanoTime() + this.m.h;
                                }
                                LockSupport.parkNanos(this.m.h);
                                if (System.nanoTime() - this.i >= 0) {
                                    this.i = 0L;
                                    qw qwVar3 = this.m;
                                    synchronized (qwVar3.l) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater.get(qwVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = qw.n;
                                                if (((int) (atomicLongFieldUpdater.get(qwVar3) & 2097151)) > qwVar3.f) {
                                                    if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                        int i2 = this.indexInArray;
                                                        f(0);
                                                        qwVar3.p(this, i2, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(qwVar3) & 2097151);
                                                        if (andDecrement != i2) {
                                                            Object objB = qwVar3.l.b(andDecrement);
                                                            objB.getClass();
                                                            ow owVar = (ow) objB;
                                                            qwVar3.l.c(i2, owVar);
                                                            owVar.f(i2);
                                                            qwVar3.p(owVar, andDecrement, i2);
                                                        }
                                                        qwVar3.l.c(andDecrement, null);
                                                        this.h = pwVar4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                                i = -1;
                            }
                        } else {
                            qw qwVar4 = this.m;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = qw.m;
                            if (this.nextParkedWorker == l50Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(qwVar4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = qwVar4.l.b((int) (j2 & 2097151));
                                    qw qwVar5 = qwVar4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (atomicLongFieldUpdater3.compareAndSet(qwVar5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    }
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    qwVar4 = qwVar5;
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(pw.h);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.j);
                            this.j = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(pw.j);
    }
}
