package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qw implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(qw.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(qw.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater o = AtomicIntegerFieldUpdater.newUpdater(qw.class, "_isTerminated$volatile");
    public static final l50 p = new l50("NOT_IN_STACK", (byte) 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int f;
    public final int g;
    public final long h;
    public final String i;
    public final re0 j;
    public final re0 k;
    public final en1 l;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public qw(int i, int i2, long j, String str) {
        this.f = i;
        this.g = i2;
        this.h = j;
        this.i = str;
        if (i < 1) {
            dk.e(hz1.j(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            dk.e(hz1.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            dk.e(hz1.j(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.j = new re0();
        this.k = new re0();
        this.l = new en1((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void k(qw qwVar, Runnable runnable, int i) {
        qwVar.d(runnable, false, (i & 4) == 0);
    }

    public final int b() {
        synchronized (this.l) {
            try {
                if (o.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = n;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.f) {
                    return 0;
                }
                if (i >= this.g) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.l.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ow owVar = new ow(this, i3);
                this.l.c(i3, owVar);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                owVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        p32 p32VarA;
        if (o.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            ow owVar = threadCurrentThread instanceof ow ? (ow) threadCurrentThread : null;
            if (owVar == null || owVar.m != this) {
                owVar = null;
            }
            synchronized (this.l) {
                i = (int) (n.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.l.b(i2);
                    objB.getClass();
                    ow owVar2 = (ow) objB;
                    if (owVar2 != owVar) {
                        while (owVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(owVar2);
                            owVar2.join(10000L);
                        }
                        mi2 mi2Var = owVar2.f;
                        re0 re0Var = this.k;
                        mi2Var.getClass();
                        p32 p32Var = (p32) lf.a.getAndSetObject(mi2Var, mi2.f, (Object) null);
                        if (p32Var != null) {
                            re0Var.a(p32Var);
                        }
                        while (true) {
                            p32 p32VarC = mi2Var.c();
                            if (p32VarC == null) {
                                break;
                            } else {
                                re0Var.a(p32VarC);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.k.b();
            this.j.b();
            while (true) {
                if (owVar != null) {
                    p32VarA = owVar.a(true);
                    if (p32VarA == null) {
                        p32VarA = (p32) this.j.d();
                        if (p32VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    p32VarA = (p32) this.j.d();
                    if (p32VarA == null && (p32VarA = (p32) this.k.d()) == null) {
                        break;
                    }
                }
                try {
                    p32VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (owVar != null) {
                owVar.h(pw.j);
            }
            m.set(this, 0L);
            n.set(this, 0L);
        }
    }

    public final void d(Runnable runnable, boolean z, boolean z2) {
        p32 q32Var;
        pw pwVar;
        t32.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof p32) {
            q32Var = (p32) runnable;
            q32Var.f = jNanoTime;
            q32Var.g = z;
        } else {
            q32Var = new q32(runnable, jNanoTime, z);
        }
        boolean z3 = q32Var.g;
        AtomicLongFieldUpdater atomicLongFieldUpdater = n;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        ow owVar = threadCurrentThread instanceof ow ? (ow) threadCurrentThread : null;
        if (owVar == null || owVar.m != this) {
            owVar = null;
        }
        if (owVar != null && (pwVar = owVar.h) != pw.j && (q32Var.g || pwVar != pw.g)) {
            owVar.l = true;
            mi2 mi2Var = owVar.f;
            if (z2) {
                q32Var = mi2Var.a(q32Var);
            } else {
                mi2Var.getClass();
                p32 p32Var = (p32) lf.a.getAndSetObject(mi2Var, mi2.f, q32Var);
                q32Var = p32Var == null ? null : mi2Var.a(p32Var);
            }
        }
        if (q32Var != null) {
            if (!(q32Var.g ? this.k.a(q32Var) : this.j.a(q32Var))) {
                throw new RejectedExecutionException(hz1.p(new StringBuilder(), this.i, " was terminated"));
            }
        }
        boolean z4 = z2 && owVar != null;
        if (z3) {
            if (z4 || u() || q(jAddAndGet)) {
                return;
            }
            u();
            return;
        }
        if (z4 || u() || q(atomicLongFieldUpdater.get(this))) {
            return;
        }
        u();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        k(this, runnable, 6);
    }

    public final void p(ow owVar, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = m;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = owVar.c();
                    while (true) {
                        if (objC == p) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        ow owVar2 = (ow) objC;
                        int iB = owVar2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = owVar2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | ((long) i3);
                qw qwVar = this;
                if (atomicLongFieldUpdater.compareAndSet(qwVar, j, j3)) {
                    return;
                } else {
                    this = qwVar;
                }
            }
        }
    }

    public final boolean q(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f;
        if (i < i2) {
            int iB = b();
            if (iB == 1 && i2 > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        en1 en1Var = this.l;
        int iA = en1Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            ow owVar = (ow) en1Var.b(i6);
            if (owVar != null) {
                mi2 mi2Var = owVar.f;
                mi2Var.getClass();
                Object objectVolatile = lf.a.getObjectVolatile(mi2Var, mi2.f);
                int iB = mi2Var.b();
                if (objectVolatile != null) {
                    iB++;
                }
                int iOrdinal = owVar.h.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        dk.n();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = n.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.i);
        sb4.append('@');
        sb4.append(tx.a0(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.f;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.g);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.j.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.k.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean u() {
        qw qwVar;
        l50 l50Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = m;
            long j = atomicLongFieldUpdater.get(this);
            ow owVar = (ow) this.l.b((int) (2097151 & j));
            if (owVar == null) {
                owVar = null;
                qwVar = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = owVar.c();
                while (true) {
                    l50Var = p;
                    if (objC == l50Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    ow owVar2 = (ow) objC;
                    iB = owVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = owVar2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    qw qwVar2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(qwVar2, j, j2 | ((long) iB));
                    qwVar = qwVar2;
                    if (zCompareAndSet) {
                        owVar.g(l50Var);
                    }
                    this = qwVar;
                } else {
                    continue;
                }
            }
            if (owVar == null) {
                return false;
            }
            if (ow.n.compareAndSet(owVar, -1, 0)) {
                LockSupport.unpark(owVar);
                return true;
            }
            this = qwVar;
        }
    }
}
