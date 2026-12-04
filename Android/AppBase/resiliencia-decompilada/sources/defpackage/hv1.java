package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class hv1 {
    public static final /* synthetic */ AtomicLongFieldUpdater h;
    public static final /* synthetic */ AtomicLongFieldUpdater i;
    public static final /* synthetic */ AtomicIntegerFieldUpdater j;
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    public final int f;
    public final yl g;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = lf.a;
        l = unsafe.objectFieldOffset(hv1.class.getDeclaredField("head$volatile"));
        h = AtomicLongFieldUpdater.newUpdater(hv1.class, "deqIdx$volatile");
        m = unsafe.objectFieldOffset(hv1.class.getDeclaredField("tail$volatile"));
        i = AtomicLongFieldUpdater.newUpdater(hv1.class, "enqIdx$volatile");
        j = AtomicIntegerFieldUpdater.newUpdater(hv1.class, "_availablePermits$volatile");
        k = unsafe.objectFieldOffset(hv1.class.getDeclaredField("_availablePermits$volatile"));
    }

    public hv1(int i2) {
        this.f = i2;
        if (i2 <= 0) {
            dk.e(hz1.k("Semaphore should have at least 1 permit, but had ", i2));
            throw null;
        }
        if (i2 < 0) {
            dk.e(hz1.k("The number of acquired permits should be in 0..", i2));
            throw null;
        }
        kv1 kv1Var = new kv1(0L, null, 2);
        this.head$volatile = kv1Var;
        this.tail$volatile = kv1Var;
        this._availablePermits$volatile = i2;
        this.g = new yl((Object) this, (byte) 5);
    }

    public final boolean a(dg2 dg2Var) {
        Object objT;
        Unsafe unsafe;
        hv1 hv1Var = this;
        Unsafe unsafe2 = lf.a;
        long j2 = m;
        kv1 kv1Var = (kv1) unsafe2.getObjectVolatile(hv1Var, j2);
        long andIncrement = i.getAndIncrement(hv1Var);
        fv1 fv1Var = fv1.m;
        long j3 = andIncrement / ((long) jv1.f);
        loop0: while (true) {
            objT = tm0.t(kv1Var, j3, fv1Var);
            if (t61.k(objT)) {
                break;
            }
            tt1 tt1VarH = t61.h(objT);
            while (true) {
                tt1 tt1Var = (tt1) lf.a.getObjectVolatile(hv1Var, j2);
                if (tt1Var.d >= tt1VarH.d) {
                    hv1Var = this;
                    break loop0;
                }
                if (!tt1VarH.i()) {
                    break;
                }
                do {
                    unsafe = lf.a;
                    hv1Var = this;
                    if (unsafe.compareAndSwapObject(hv1Var, m, tt1Var, tt1VarH)) {
                        if (!tt1Var.e()) {
                            break loop0;
                        }
                        tt1Var.d();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(hv1Var, j2) == tt1Var);
                if (tt1VarH.e()) {
                    tt1VarH.d();
                }
            }
            hv1Var = this;
        }
        kv1 kv1Var2 = (kv1) t61.h(objT);
        AtomicReferenceArray atomicReferenceArray = kv1Var2.g;
        int i2 = (int) (andIncrement % ((long) jv1.f));
        while (!atomicReferenceArray.compareAndSet(i2, null, dg2Var)) {
            if (atomicReferenceArray.get(i2) != null) {
                l50 l50Var = jv1.b;
                l50 l50Var2 = jv1.c;
                while (!atomicReferenceArray.compareAndSet(i2, l50Var, l50Var2)) {
                    if (atomicReferenceArray.get(i2) != l50Var) {
                        return false;
                    }
                }
                ((xl) dg2Var).i(nc2.a, hv1Var.g);
                return true;
            }
        }
        dg2Var.a(kv1Var2, i2);
        return true;
    }

    public final void c() {
        Unsafe unsafe;
        long j2;
        int intVolatile;
        int i2;
        Object objT;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = j.getAndIncrement(this);
            int i3 = this.f;
            if (andIncrement >= i3) {
                do {
                    unsafe = lf.a;
                    j2 = k;
                    intVolatile = unsafe.getIntVolatile(this, j2);
                    i2 = this.f;
                    if (intVolatile <= i2) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j2, intVolatile, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i3).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = lf.a;
            long j3 = l;
            kv1 kv1Var = (kv1) unsafe3.getObjectVolatile(this, j3);
            long andIncrement2 = h.getAndIncrement(this);
            long j4 = andIncrement2 / ((long) jv1.f);
            gv1 gv1Var = gv1.m;
            while (true) {
                objT = tm0.t(kv1Var, j4, gv1Var);
                if (!t61.k(objT)) {
                    tt1 tt1VarH = t61.h(objT);
                    while (true) {
                        tt1 tt1Var = (tt1) lf.a.getObjectVolatile(this, j3);
                        if (tt1Var.d >= tt1VarH.d) {
                            break;
                        }
                        if (!tt1VarH.i()) {
                            break;
                        }
                        do {
                            unsafe2 = lf.a;
                            if (unsafe2.compareAndSwapObject(this, l, tt1Var, tt1VarH)) {
                                if (!tt1Var.e()) {
                                    break;
                                }
                                tt1Var.d();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j3) == tt1Var);
                        if (tt1VarH.e()) {
                            tt1VarH.d();
                        }
                    }
                } else {
                    break;
                }
            }
            kv1 kv1Var2 = (kv1) t61.h(objT);
            AtomicReferenceArray atomicReferenceArray = kv1Var2.g;
            kv1Var2.a();
            z = false;
            if (kv1Var2.d <= j4) {
                int i4 = (int) (andIncrement2 % ((long) jv1.f));
                Object andSet = atomicReferenceArray.getAndSet(i4, jv1.b);
                if (andSet == null) {
                    int i5 = jv1.a;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            l50 l50Var = jv1.b;
                            l50 l50Var2 = jv1.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i4, l50Var, l50Var2)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i4) == l50Var);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i4) == jv1.c) {
                            z = true;
                            break;
                        }
                        i6++;
                    }
                } else if (andSet != jv1.e) {
                    if (!(andSet instanceof xl)) {
                        dk.h(andSet, "unexpected: ");
                        return;
                    }
                    xl xlVar = (xl) andSet;
                    l50 l50VarJ = xlVar.j(nc2.a, this.g);
                    if (l50VarJ != null) {
                        xlVar.r(l50VarJ);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
