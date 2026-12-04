package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mi2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = lf.a;
        f = unsafe.objectFieldOffset(mi2.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(mi2.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(mi2.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(mi2.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(mi2.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(mi2.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final p32 a(p32 p32Var) {
        if (b() == 127) {
            return p32Var;
        }
        if (p32Var.g) {
            c.incrementAndGet(this);
        }
        int intVolatile = lf.a.getIntVolatile(this, g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, p32Var);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return lf.a.getIntVolatile(this, g) - lf.a.getIntVolatile(this, e);
    }

    public final p32 c() {
        p32 p32Var;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            mi2 mi2Var = this;
            if (unsafe.compareAndSwapInt(mi2Var, j, intVolatile, intVolatile + 1) && (p32Var = (p32) mi2Var.a.getAndSet(i, null)) != null) {
                if (p32Var.g) {
                    c.decrementAndGet(mi2Var);
                }
                return p32Var;
            }
            this = mi2Var;
        }
    }

    public final p32 d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        p32 p32Var = (p32) atomicReferenceArray.get(i2);
        if (p32Var != null && p32Var.g == z) {
            while (!atomicReferenceArray.compareAndSet(i2, p32Var, null)) {
                if (atomicReferenceArray.get(i2) != p32Var) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return p32Var;
        }
        return null;
    }
}
