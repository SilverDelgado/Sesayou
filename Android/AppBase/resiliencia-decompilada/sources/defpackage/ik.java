package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ik implements um {
    public static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(ik.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater h;
    public static final /* synthetic */ AtomicLongFieldUpdater i;
    public static final /* synthetic */ AtomicLongFieldUpdater j;
    public static final /* synthetic */ AtomicReferenceFieldUpdater k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long o;
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long t;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int f;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = lf.a;
        t = unsafe.objectFieldOffset(ik.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        h = AtomicLongFieldUpdater.newUpdater(ik.class, "receivers$volatile");
        r = unsafe.objectFieldOffset(ik.class.getDeclaredField("receivers$volatile"));
        i = AtomicLongFieldUpdater.newUpdater(ik.class, "bufferEnd$volatile");
        m = unsafe.objectFieldOffset(ik.class.getDeclaredField("bufferEnd$volatile"));
        j = AtomicLongFieldUpdater.newUpdater(ik.class, "completedExpandBuffersAndPauseFlag$volatile");
        p = unsafe.objectFieldOffset(ik.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        s = unsafe.objectFieldOffset(ik.class.getDeclaredField("sendSegment$volatile"));
        k = AtomicReferenceFieldUpdater.newUpdater(ik.class, Object.class, "receiveSegment$volatile");
        q = unsafe.objectFieldOffset(ik.class.getDeclaredField("receiveSegment$volatile"));
        n = unsafe.objectFieldOffset(ik.class.getDeclaredField("bufferEndSegment$volatile"));
        l = unsafe.objectFieldOffset(ik.class.getDeclaredField("_closeCause$volatile"));
        o = unsafe.objectFieldOffset(ik.class.getDeclaredField("closeHandler$volatile"));
    }

    public ik(int i2) {
        this.f = i2;
        if (i2 < 0) {
            dk.e(hz1.j(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        bn bnVar = kk.a;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = m();
        bn bnVar2 = new bn(0L, null, this, 3);
        this.sendSegment$volatile = bnVar2;
        this.receiveSegment$volatile = bnVar2;
        if (y()) {
            bnVar2 = kk.a;
            bnVar2.getClass();
        }
        this.bufferEndSegment$volatile = bnVar2;
        this._closeCause$volatile = kk.s;
    }

    public static boolean E(Object obj) {
        if (!(obj instanceof xl)) {
            dk.h(obj, "Unexpected waiter: ");
            return false;
        }
        xl xlVar = (xl) obj;
        bn bnVar = kk.a;
        l50 l50VarJ = xlVar.j(nc2.a, null);
        if (l50VarJ == null) {
            return false;
        }
        xlVar.r(l50VarJ);
        return true;
    }

    public final Object A(gv gvVar, Object obj) {
        zl zlVar = new zl(1, p5.E(gvVar));
        zlVar.v();
        zlVar.h(new rn1(q()));
        Object objU = zlVar.u();
        return objU == sw.f ? objU : nc2.a;
    }

    public final void B(Object obj, zl zlVar) {
        zlVar.h(new rn1(q()));
    }

    public final void C(dg2 dg2Var, boolean z) {
        if (dg2Var instanceof xl) {
            ((gv) dg2Var).h(new rn1(z ? o() : q()));
            return;
        }
        if (!(dg2Var instanceof hk)) {
            dk.h(dg2Var, "Unexpected waiter: ");
            return;
        }
        hk hkVar = (hk) dg2Var;
        zl zlVar = hkVar.g;
        zlVar.getClass();
        hkVar.g = null;
        hkVar.f = kk.l;
        Throwable thN = hkVar.h.n();
        if (thN == null) {
            zlVar.h(Boolean.FALSE);
        } else {
            zlVar.h(new rn1(thN));
        }
    }

    public final boolean D(Object obj, Object obj2) {
        if (!(obj instanceof hk)) {
            if (!(obj instanceof xl)) {
                dk.h(obj, "Unexpected receiver type: ");
                return false;
            }
            xl xlVar = (xl) obj;
            bn bnVar = kk.a;
            l50 l50VarJ = xlVar.j(obj2, null);
            if (l50VarJ == null) {
                return false;
            }
            xlVar.r(l50VarJ);
            return true;
        }
        hk hkVar = (hk) obj;
        zl zlVar = hkVar.g;
        zlVar.getClass();
        hkVar.g = null;
        hkVar.f = obj2;
        Boolean bool = Boolean.TRUE;
        hkVar.h.getClass();
        bn bnVar2 = kk.a;
        l50 l50VarJ2 = zlVar.j(bool, null);
        if (l50VarJ2 == null) {
            return false;
        }
        zlVar.r(l50VarJ2);
        return true;
    }

    public final Object F(bn bnVar, int i2, long j2, Object obj) {
        AtomicReferenceArray atomicReferenceArray = bnVar.h;
        Object objK = bnVar.k(i2);
        long j3 = t;
        if (objK == null) {
            if (j2 >= (lf.a.getLongVolatile(this, j3) & 1152921504606846975L)) {
                if (obj == null) {
                    return kk.n;
                }
                if (bnVar.j(i2, objK, obj)) {
                    i();
                    return kk.m;
                }
            }
        } else if (objK == kk.d && bnVar.j(i2, objK, kk.i)) {
            i();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            bnVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = bnVar.k(i2);
            if (objK2 == null || objK2 == kk.e) {
                if (j2 < (lf.a.getLongVolatile(this, j3) & 1152921504606846975L)) {
                    if (bnVar.j(i2, objK2, kk.h)) {
                        i();
                        return kk.o;
                    }
                } else {
                    if (obj == null) {
                        return kk.n;
                    }
                    if (bnVar.j(i2, objK2, obj)) {
                        i();
                        return kk.m;
                    }
                }
            } else if (objK2 != kk.d) {
                l50 l50Var = kk.j;
                if (objK2 == l50Var) {
                    return kk.o;
                }
                if (objK2 == kk.h) {
                    return kk.o;
                }
                if (objK2 == kk.l) {
                    i();
                    return kk.o;
                }
                if (objK2 != kk.g && bnVar.j(i2, objK2, kk.f)) {
                    boolean z = objK2 instanceof eg2;
                    if (z) {
                        objK2 = ((eg2) objK2).a;
                    }
                    if (E(objK2)) {
                        bnVar.n(i2, kk.i);
                        i();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        bnVar.m(i2, null);
                        return obj3;
                    }
                    bnVar.n(i2, l50Var);
                    bnVar.h();
                    if (z) {
                        i();
                    }
                    return kk.o;
                }
            } else if (bnVar.j(i2, objK2, kk.i)) {
                i();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                bnVar.m(i2, null);
                return obj4;
            }
        }
    }

    public final int G(bn bnVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        bnVar.m(i2, obj);
        if (z) {
            return H(bnVar, i2, obj, j2, obj2, z);
        }
        Object objK = bnVar.k(i2);
        if (objK == null) {
            if (b(j2)) {
                if (bnVar.j(i2, null, kk.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (bnVar.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof dg2) {
            bnVar.m(i2, null);
            if (D(objK, obj)) {
                bnVar.n(i2, kk.i);
                return 0;
            }
            l50 l50Var = kk.k;
            if (bnVar.h.getAndSet((i2 * 2) + 1, l50Var) == l50Var) {
                return 5;
            }
            bnVar.l(i2, true);
            return 5;
        }
        return H(bnVar, i2, obj, j2, obj2, z);
    }

    public final int H(bn bnVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objK = bnVar.k(i2);
            if (objK == null) {
                if (!b(j2) || z) {
                    if (z) {
                        if (bnVar.j(i2, null, kk.j)) {
                            bnVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (bnVar.j(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (bnVar.j(i2, null, kk.d)) {
                    break;
                }
            } else {
                if (objK != kk.e) {
                    l50 l50Var = kk.k;
                    if (objK == l50Var) {
                        bnVar.m(i2, null);
                        return 5;
                    }
                    if (objK == kk.h) {
                        bnVar.m(i2, null);
                        return 5;
                    }
                    if (objK == kk.l) {
                        bnVar.m(i2, null);
                        w();
                        return 4;
                    }
                    bnVar.m(i2, null);
                    if (objK instanceof eg2) {
                        objK = ((eg2) objK).a;
                    }
                    if (D(objK, obj)) {
                        bnVar.n(i2, kk.i);
                        return 0;
                    }
                    if (bnVar.h.getAndSet((i2 * 2) + 1, l50Var) != l50Var) {
                        bnVar.l(i2, true);
                    }
                    return 5;
                }
                if (bnVar.j(i2, objK, kk.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void I(long j2) {
        ik ikVar = this;
        if (ikVar.y()) {
            return;
        }
        while (ikVar.m() <= j2) {
            ikVar = this;
        }
        int i2 = kk.c;
        int i3 = 0;
        while (true) {
            long j3 = p;
            if (i3 < i2) {
                long jM = ikVar.m();
                if (jM == (lf.a.getLongVolatile(ikVar, j3) & 4611686018427387903L) && jM == ikVar.m()) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = lf.a;
                    long longVolatile = unsafe.getLongVolatile(ikVar, j3);
                    if (unsafe.compareAndSwapLong(ikVar, p, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        ikVar = this;
                    }
                }
                while (true) {
                    long jM2 = ikVar.m();
                    Unsafe unsafe2 = lf.a;
                    long longVolatile2 = unsafe2.getLongVolatile(ikVar, j3);
                    long j4 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (jM2 == j4 && jM2 == ikVar.m()) {
                        break;
                    }
                    if (z) {
                        ikVar = this;
                    } else {
                        ikVar = this;
                        unsafe2.compareAndSwapLong(ikVar, p, longVolatile2, j4 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = lf.a;
                    long longVolatile3 = unsafe3.getLongVolatile(ikVar, j3);
                    if (unsafe3.compareAndSwapLong(ikVar, p, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        ikVar = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165 A[RETURN] */
    @Override // defpackage.lv1
    public Object a(gv gvVar, Object obj) {
        nc2 nc2Var;
        Object objU;
        sw swVar;
        int i2;
        ik ikVar = this;
        Unsafe unsafe = lf.a;
        long j2 = s;
        bn bnVar = (bn) unsafe.getObjectVolatile(ikVar, j2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = g;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(ikVar);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zU = ikVar.u(andIncrement, false);
            int i3 = kk.b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            long j6 = bnVar.d;
            sw swVar2 = sw.f;
            nc2Var = nc2.a;
            if (j6 != j5) {
                bn bnVarK = ikVar.k(j5, bnVar);
                if (bnVarK != null) {
                    bnVar = bnVarK;
                } else if (zU) {
                    Object objA = A(gvVar, obj);
                    if (objA == swVar2) {
                        return objA;
                    }
                }
            }
            int iG = ikVar.G(bnVar, i4, obj, j3, null, zU);
            if (iG == 0) {
                bnVar.a();
                return nc2Var;
            }
            if (iG != 1) {
                if (iG == 2) {
                    if (!zU) {
                        break;
                    }
                    bnVar.h();
                    Object objA2 = A(gvVar, obj);
                    if (objA2 == swVar2) {
                        return objA2;
                    }
                } else if (iG == 3) {
                    zl zlVarS = sm.s(p5.E(gvVar));
                    try {
                        int iG2 = G(bnVar, i4, obj, j3, zlVarS, false);
                        if (iG2 != 0) {
                            if (iG2 == 1) {
                                swVar2 = swVar2;
                                zlVarS.h(nc2Var);
                            } else if (iG2 != 2) {
                                if (iG2 != 4) {
                                    String str = "unexpected";
                                    if (iG2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    bnVar.a();
                                    bn bnVar2 = (bn) lf.a.getObjectVolatile(this, j2);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j7 = andIncrement2 & 1152921504606846975L;
                                        boolean zU2 = u(andIncrement2, false);
                                        int i5 = kk.b;
                                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                                        long j8 = i5;
                                        swVar2 = swVar2;
                                        long j9 = j7 / j8;
                                        int i6 = (int) (j7 % j8);
                                        if (bnVar2.d != j9) {
                                            bn bnVarK2 = k(j9, bnVar2);
                                            if (bnVarK2 != null) {
                                                i2 = i6;
                                                bnVar2 = bnVarK2;
                                            } else if (zU2) {
                                            }
                                        } else {
                                            i2 = i6;
                                        }
                                        int iG3 = G(bnVar2, i2, obj, j7, zlVarS, zU2);
                                        if (iG3 == 0) {
                                            bnVar2.a();
                                        } else if (iG3 != 1) {
                                            if (iG3 == 2) {
                                                if (!zU2) {
                                                    zlVarS.a(bnVar2, i2 + i5);
                                                    break;
                                                }
                                                bnVar2.h();
                                            } else {
                                                if (iG3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iG3 != 4) {
                                                    if (iG3 == 5) {
                                                        bnVar2.a();
                                                    }
                                                    str = str;
                                                } else if (j7 < p()) {
                                                    bnVar2.a();
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    swVar2 = swVar2;
                                    if (j3 < p()) {
                                        bnVar.a();
                                    }
                                }
                                B(obj, zlVarS);
                                break;
                            } else {
                                swVar2 = swVar2;
                                zlVarS.a(bnVar, i4 + i3);
                            }
                            objU = zlVarS.u();
                            swVar = swVar2;
                            if (objU != swVar) {
                                objU = nc2Var;
                            }
                            if (objU == swVar) {
                                return objU;
                            }
                        } else {
                            swVar2 = swVar2;
                            bnVar.a();
                        }
                        zlVarS.h(nc2Var);
                        objU = zlVarS.u();
                        swVar = swVar2;
                        if (objU != swVar) {
                            objU = nc2Var;
                        }
                        if (objU == swVar) {
                            return objU;
                        }
                    } catch (Throwable th) {
                        zlVarS.C();
                        throw th;
                    }
                } else if (iG != 4) {
                    if (iG == 5) {
                        bnVar.a();
                    }
                    ikVar = this;
                } else {
                    if (j3 < p()) {
                        bnVar.a();
                    }
                    Object objA3 = A(gvVar, obj);
                    if (objA3 == swVar2) {
                        return objA3;
                    }
                }
            } else {
                break;
            }
        }
        return nc2Var;
    }

    public final boolean b(long j2) {
        return j2 < m() || j2 < p() + ((long) this.f);
    }

    @Override // defpackage.lv1
    public Object c(Object obj) {
        ik ikVar = this;
        an anVar = np0.a;
        Unsafe unsafe = lf.a;
        long longVolatile = unsafe.getLongVolatile(ikVar, t);
        long j2 = 1152921504606846975L;
        if (ikVar.u(longVolatile, false) ? false : !ikVar.b(longVolatile & 1152921504606846975L)) {
            return anVar;
        }
        Object obj2 = kk.j;
        bn bnVar = (bn) unsafe.getObjectVolatile(ikVar, s);
        while (true) {
            long andIncrement = g.getAndIncrement(ikVar);
            long j3 = andIncrement & j2;
            boolean zU = ikVar.u(andIncrement, false);
            int i2 = kk.b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (bnVar.d != j5) {
                bn bnVarK = ikVar.k(j5, bnVar);
                if (bnVarK != null) {
                    bnVar = bnVarK;
                } else {
                    if (zU) {
                        return new zm(ikVar.q());
                    }
                    j2 = 1152921504606846975L;
                }
            }
            int iG = ikVar.G(bnVar, i3, obj, j3, obj2, zU);
            nc2 nc2Var = nc2.a;
            if (iG == 0) {
                bnVar.a();
                return nc2Var;
            }
            if (iG == 1) {
                return nc2Var;
            }
            if (iG == 2) {
                if (zU) {
                    bnVar.h();
                    return new zm(q());
                }
                dg2 dg2Var = obj2 instanceof dg2 ? (dg2) obj2 : null;
                if (dg2Var != null) {
                    dg2Var.a(bnVar, i3 + i2);
                }
                bnVar.h();
                return anVar;
            }
            if (iG == 3) {
                dk.t("unexpected");
                return null;
            }
            if (iG == 4) {
                if (j3 < p()) {
                    bnVar.a();
                }
                return new zm(q());
            }
            if (iG == 5) {
                bnVar.a();
            }
            j2 = 1152921504606846975L;
            ikVar = this;
        }
    }

    @Override // defpackage.um
    public final void d(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        e(cancellationException, true);
    }

    public final boolean e(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        long j3;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j4;
        long longVolatile2;
        Unsafe unsafe4;
        long j5;
        long longVolatile3;
        if (z) {
            do {
                unsafe4 = lf.a;
                j5 = t;
                longVolatile3 = unsafe4.getLongVolatile(this, j5);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                bn bnVar = kk.a;
            } while (!unsafe4.compareAndSwapLong(this, j5, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        l50 l50Var = kk.s;
        while (true) {
            Unsafe unsafe5 = lf.a;
            long j6 = l;
            if (unsafe5.compareAndSwapObject(this, j6, l50Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j6) != l50Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = lf.a;
                j4 = t;
                longVolatile2 = unsafe3.getLongVolatile(this, j4);
            } while (!unsafe3.compareAndSwapLong(this, j4, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = lf.a;
                j2 = t;
                longVolatile = unsafe.getLongVolatile(this, j2);
                int i2 = (int) (longVolatile >> 60);
                if (i2 == 0) {
                    j3 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j3));
        }
        w();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = lf.a;
                long j7 = o;
                objectVolatile = unsafe6.getObjectVolatile(this, j7);
                l50 l50Var2 = objectVolatile == null ? kk.q : kk.r;
                do {
                    unsafe2 = lf.a;
                    if (unsafe2.compareAndSwapObject(this, o, objectVolatile, l50Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j7) == objectVolatile);
            }
            if (objectVolatile != null) {
                wa2.f(1, objectVolatile);
                ((kd0) objectVolatile).k(n());
                return z2;
            }
        }
        return z2;
    }

    public final bn f(long j2) {
        ct ctVar;
        long j3;
        Unsafe unsafe;
        long j4;
        Unsafe unsafe2 = lf.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, n);
        bn bnVar = (bn) unsafe2.getObjectVolatile(this, s);
        if (bnVar.d > ((bn) objectVolatile).d) {
            objectVolatile = bnVar;
        }
        bn bnVar2 = (bn) unsafe2.getObjectVolatile(this, q);
        if (bnVar2.d > ((bn) objectVolatile).d) {
            objectVolatile = bnVar2;
        }
        ct ctVar2 = (ct) objectVolatile;
        loop0: while (true) {
            ctVar = ctVar2;
            while (true) {
                int i2 = ct.c;
                ctVar.getClass();
                Object objectVolatile2 = lf.a.getObjectVolatile(ctVar, ct.a);
                l50 l50Var = tm0.n;
                if (objectVolatile2 == l50Var) {
                    break loop0;
                }
                ctVar2 = (ct) objectVolatile2;
                if (ctVar2 == null) {
                    do {
                        unsafe = lf.a;
                        j4 = ct.a;
                        if (unsafe.compareAndSwapObject(ctVar, j4, (Object) null, l50Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(ctVar, j4) == null);
                }
            }
        }
        bn bnVar3 = (bn) ctVar;
        if (x()) {
            bn bnVar4 = bnVar3;
            loop3: while (true) {
                int i3 = kk.b - 1;
                while (true) {
                    if (-1 < i3) {
                        j3 = (bnVar4.d * ((long) kk.b)) + ((long) i3);
                        if (j3 >= p()) {
                            while (true) {
                                Object objK = bnVar4.k(i3);
                                if (objK != null && objK != kk.e) {
                                    if (objK != kk.d) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (bnVar4.j(i3, objK, kk.l)) {
                                    bnVar4.h();
                                    break;
                                }
                            }
                            i3--;
                        }
                    } else {
                        bnVar4 = (bn) ((ct) lf.a.getObjectVolatile(bnVar4, ct.b));
                        if (bnVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                h(j3);
            }
        }
        Object objF = null;
        loop6: for (bn bnVar5 = bnVar3; bnVar5 != null; bnVar5 = (bn) ((ct) lf.a.getObjectVolatile(bnVar5, ct.b))) {
            for (int i4 = kk.b - 1; -1 < i4; i4--) {
                if ((bnVar5.d * ((long) kk.b)) + ((long) i4) < j2) {
                    break loop6;
                }
                while (true) {
                    Object objK2 = bnVar5.k(i4);
                    if (objK2 != null && objK2 != kk.e) {
                        if (!(objK2 instanceof eg2)) {
                            if (!(objK2 instanceof dg2)) {
                                break;
                            }
                            if (bnVar5.j(i4, objK2, kk.l)) {
                                objF = np0.F(objF, objK2);
                                bnVar5.l(i4, true);
                                break;
                            }
                        } else {
                            if (bnVar5.j(i4, objK2, kk.l)) {
                                objF = np0.F(objF, ((eg2) objK2).a);
                                bnVar5.l(i4, true);
                                break;
                            }
                        }
                    } else {
                        if (bnVar5.j(i4, objK2, kk.l)) {
                            bnVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (!(objF instanceof ArrayList)) {
                C((dg2) objF, true);
                return bnVar3;
            }
            ArrayList arrayList = (ArrayList) objF;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                C((dg2) arrayList.get(size), true);
            }
        }
        return bnVar3;
    }

    @Override // defpackage.um
    public final Object g() {
        bn bnVar;
        an anVar = np0.a;
        Unsafe unsafe = lf.a;
        long longVolatile = unsafe.getLongVolatile(this, r);
        long longVolatile2 = unsafe.getLongVolatile(this, t);
        if (u(longVolatile2, true)) {
            return new zm(n());
        }
        if (longVolatile >= (longVolatile2 & 1152921504606846975L)) {
            return anVar;
        }
        j50 j50Var = kk.k;
        bn bnVar2 = (bn) unsafe.getObjectVolatile(this, q);
        while (!this.v()) {
            long andIncrement = h.getAndIncrement(this);
            long j2 = kk.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (bnVar2.d != j3) {
                bn bnVarJ = this.j(j3, bnVar2);
                if (bnVarJ == null) {
                    continue;
                } else {
                    bnVar = bnVarJ;
                }
            } else {
                bnVar = bnVar2;
            }
            Object objF = this.F(bnVar, i2, andIncrement, j50Var);
            bnVar2 = bnVar;
            if (objF == kk.m) {
                dg2 dg2Var = j50Var instanceof dg2 ? (dg2) j50Var : null;
                if (dg2Var != null) {
                    dg2Var.a(bnVar2, i2);
                }
                this.I(andIncrement);
                bnVar2.h();
                return anVar;
            }
            if (objF != kk.o) {
                if (objF != kk.n) {
                    bnVar2.a();
                    return objF;
                }
                dk.t("unexpected");
                return null;
            }
            if (andIncrement < this.r()) {
                bnVar2.a();
            }
            this = this;
        }
        return new zm(this.n());
    }

    public final void h(long j2) {
        bn bnVar = (bn) lf.a.getObjectVolatile(this, q);
        while (true) {
            Unsafe unsafe = lf.a;
            long j3 = r;
            long longVolatile = unsafe.getLongVolatile(this, j3);
            if (j2 < Math.max(((long) this.f) + longVolatile, this.m())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j3, longVolatile, 1 + longVolatile)) {
                long j4 = kk.b;
                long j5 = longVolatile / j4;
                int i2 = (int) (longVolatile % j4);
                if (bnVar.d != j5) {
                    bn bnVarJ = this.j(j5, bnVar);
                    if (bnVarJ != null) {
                        bnVar = bnVarJ;
                    }
                }
                bn bnVar2 = bnVar;
                if (this.F(bnVar2, i2, longVolatile, null) != kk.o || longVolatile < this.r()) {
                    bnVar2.a();
                }
                bnVar = bnVar2;
            }
        }
    }

    public final void i() {
        Object objT;
        Unsafe unsafe;
        if (y()) {
            return;
        }
        Unsafe unsafe2 = lf.a;
        long j2 = n;
        bn bnVar = (bn) unsafe2.getObjectVolatile(this, j2);
        while (true) {
            long andIncrement = i.getAndIncrement(this);
            long j3 = andIncrement / ((long) kk.b);
            if (r() <= andIncrement) {
                if (bnVar.d < j3 && bnVar.b() != null) {
                    z(j3, bnVar);
                }
                s(1L);
                return;
            }
            if (bnVar.d != j3) {
                jk jkVar = jk.m;
                while (true) {
                    objT = tm0.t(bnVar, j3, jkVar);
                    if (!t61.k(objT)) {
                        tt1 tt1VarH = t61.h(objT);
                        while (true) {
                            tt1 tt1Var = (tt1) lf.a.getObjectVolatile(this, j2);
                            if (tt1Var.d >= tt1VarH.d) {
                                break;
                            }
                            if (!tt1VarH.i()) {
                                break;
                            }
                            do {
                                unsafe = lf.a;
                                if (unsafe.compareAndSwapObject(this, n, tt1Var, tt1VarH)) {
                                    if (!tt1Var.e()) {
                                        break;
                                    }
                                    tt1Var.d();
                                    break;
                                }
                            } while (unsafe.getObjectVolatile(this, j2) == tt1Var);
                            if (tt1VarH.e()) {
                                tt1VarH.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                bn bnVar2 = null;
                if (t61.k(objT)) {
                    w();
                    z(j3, bnVar);
                    s(1L);
                } else {
                    bn bnVar3 = (bn) t61.h(objT);
                    long j4 = bnVar3.d;
                    if (j4 > j3) {
                        long j5 = ((long) kk.b) * j4;
                        if (lf.a.compareAndSwapLong(this, m, 1 + andIncrement, j5)) {
                            s(j5 - andIncrement);
                        } else {
                            s(1L);
                        }
                    } else {
                        bnVar2 = bnVar3;
                    }
                }
                if (bnVar2 == null) {
                    continue;
                } else {
                    bnVar = bnVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) kk.b));
            Object objK = bnVar.k(i2);
            boolean z = objK instanceof dg2;
            long j6 = r;
            if (!z || andIncrement < lf.a.getLongVolatile(this, j6) || !bnVar.j(i2, objK, kk.g)) {
                while (true) {
                    Object objK2 = bnVar.k(i2);
                    if (objK2 instanceof dg2) {
                        if (andIncrement < lf.a.getLongVolatile(this, j6)) {
                            if (bnVar.j(i2, objK2, new eg2((dg2) objK2))) {
                                s(1L);
                                return;
                            }
                        } else if (bnVar.j(i2, objK2, kk.g)) {
                            if (!E(objK2)) {
                                bnVar.n(i2, kk.j);
                                bnVar.h();
                                break;
                            } else {
                                bnVar.n(i2, kk.d);
                                s(1L);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == kk.j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (bnVar.j(i2, objK2, kk.e)) {
                                s(1L);
                                return;
                            }
                        } else if (objK2 == kk.d || objK2 == kk.h || objK2 == kk.i || objK2 == kk.k || objK2 == kk.l) {
                            s(1L);
                            return;
                        } else if (objK2 != kk.f) {
                            dk.h(objK2, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                s(1L);
            } else if (E(objK)) {
                bnVar.n(i2, kk.d);
                s(1L);
                return;
            } else {
                bnVar.n(i2, kk.j);
                bnVar.h();
                s(1L);
            }
        }
    }

    @Override // defpackage.um
    public final hk iterator() {
        return new hk(this);
    }

    public final bn j(long j2, bn bnVar) {
        Object objT;
        bn bnVar2;
        Unsafe unsafe;
        long j3;
        long longVolatile;
        Unsafe unsafe2;
        bn bnVar3 = kk.a;
        jk jkVar = jk.m;
        loop0: while (true) {
            objT = tm0.t(bnVar, j2, jkVar);
            if (!t61.k(objT)) {
                tt1 tt1VarH = t61.h(objT);
                while (true) {
                    Unsafe unsafe3 = lf.a;
                    long j4 = q;
                    tt1 tt1Var = (tt1) unsafe3.getObjectVolatile(this, j4);
                    if (tt1Var.d >= tt1VarH.d) {
                        break loop0;
                    }
                    if (!tt1VarH.i()) {
                        break;
                    }
                    do {
                        unsafe2 = lf.a;
                        if (unsafe2.compareAndSwapObject(this, q, tt1Var, tt1VarH)) {
                            if (!tt1Var.e()) {
                                break loop0;
                            }
                            tt1Var.d();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j4) == tt1Var);
                    if (tt1VarH.e()) {
                        tt1VarH.d();
                    }
                }
            } else {
                break;
            }
        }
        if (t61.k(objT)) {
            w();
            if (bnVar.d * ((long) kk.b) < r()) {
                bnVar.a();
                return null;
            }
        } else {
            bn bnVar4 = (bn) t61.h(objT);
            long j5 = bnVar4.d;
            if (y() || j2 > m() / ((long) kk.b)) {
                bnVar2 = bnVar4;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = lf.a;
                long j6 = n;
                tt1 tt1Var2 = (tt1) unsafe4.getObjectVolatile(this, j6);
                if (tt1Var2.d >= j5 || !bnVar4.i()) {
                    bnVar2 = bnVar4;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = lf.a;
                    bnVar2 = bnVar4;
                    if (unsafe5.compareAndSwapObject(this, n, tt1Var2, bnVar4)) {
                        if (!tt1Var2.e()) {
                            break loop3;
                        }
                        tt1Var2.d();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j6) != tt1Var2) {
                        break;
                    }
                    bnVar4 = bnVar2;
                }
                if (bnVar2.e()) {
                    bnVar2.d();
                }
                bnVar4 = bnVar2;
            }
            if (j5 <= j2) {
                return bnVar2;
            }
            long j7 = j5 * ((long) kk.b);
            do {
                unsafe = lf.a;
                j3 = r;
                longVolatile = unsafe.getLongVolatile(this, j3);
                if (longVolatile >= j7) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j3, longVolatile, j7));
            if (j5 * ((long) kk.b) < r()) {
                bnVar2.a();
            }
        }
        return null;
    }

    public final bn k(long j2, bn bnVar) {
        Object objT;
        bn bnVar2;
        long j3;
        Unsafe unsafe;
        ik ikVar = this;
        bn bnVar3 = kk.a;
        jk jkVar = jk.m;
        loop0: while (true) {
            objT = tm0.t(bnVar, j2, jkVar);
            if (!t61.k(objT)) {
                tt1 tt1VarH = t61.h(objT);
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    long j4 = s;
                    tt1 tt1Var = (tt1) unsafe2.getObjectVolatile(ikVar, j4);
                    if (tt1Var.d >= tt1VarH.d) {
                        break loop0;
                    }
                    if (!tt1VarH.i()) {
                        break;
                    }
                    do {
                        unsafe = lf.a;
                        if (unsafe.compareAndSwapObject(ikVar, s, tt1Var, tt1VarH)) {
                            if (!tt1Var.e()) {
                                break loop0;
                            }
                            tt1Var.d();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(ikVar, j4) == tt1Var);
                    if (tt1VarH.e()) {
                        tt1VarH.d();
                    }
                }
            } else {
                break;
            }
        }
        bn bnVar4 = null;
        if (t61.k(objT)) {
            ikVar.w();
            if (bnVar.d * ((long) kk.b) >= ikVar.p()) {
                return null;
            }
            bnVar.a();
            return null;
        }
        bn bnVar5 = (bn) t61.h(objT);
        long j5 = bnVar5.d;
        if (j5 <= j2) {
            return bnVar5;
        }
        long j6 = j5 * ((long) kk.b);
        while (true) {
            Unsafe unsafe3 = lf.a;
            long j7 = t;
            long longVolatile = unsafe3.getLongVolatile(ikVar, j7);
            long j8 = 1152921504606846975L & longVolatile;
            if (j8 >= j6) {
                bnVar2 = bnVar4;
                j3 = j5;
                break;
            }
            bnVar2 = bnVar4;
            j3 = j5;
            if (unsafe3.compareAndSwapLong(ikVar, j7, longVolatile, j8 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            ikVar = this;
            bnVar4 = bnVar2;
            j5 = j3;
        }
        if (j3 * ((long) kk.b) >= p()) {
            return bnVar2;
        }
        bnVar5.a();
        return bnVar2;
    }

    @Override // defpackage.um
    public final Object l(gv gvVar) throws Throwable {
        bn bnVar;
        Throwable th;
        bn bnVar2;
        Unsafe unsafe = lf.a;
        long j2 = q;
        bn bnVar3 = (bn) unsafe.getObjectVolatile(this, j2);
        while (!this.v()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = kk.b;
            long j4 = andIncrement / j3;
            int i2 = (int) (andIncrement % j3);
            if (bnVar3.d != j4) {
                bn bnVarJ = this.j(j4, bnVar3);
                if (bnVarJ == null) {
                    continue;
                } else {
                    bnVar = bnVarJ;
                }
            } else {
                bnVar = bnVar3;
            }
            ik ikVar = this;
            Object objF = ikVar.F(bnVar, i2, andIncrement, null);
            l50 l50Var = kk.m;
            if (objF == l50Var) {
                dk.t("unexpected");
                return null;
            }
            l50 l50Var2 = kk.o;
            if (objF == l50Var2) {
                if (andIncrement < ikVar.r()) {
                    bnVar.a();
                }
                this = ikVar;
                bnVar3 = bnVar;
            } else {
                if (objF != kk.n) {
                    bnVar.a();
                    return objF;
                }
                zl zlVarS = sm.s(p5.E(gvVar));
                try {
                    Object objF2 = ikVar.F(bnVar, i2, andIncrement, zlVarS);
                    if (objF2 != l50Var) {
                        if (objF2 == l50Var2) {
                            if (andIncrement < ikVar.r()) {
                                bnVar.a();
                            }
                            bn bnVar4 = (bn) lf.a.getObjectVolatile(ikVar, j2);
                            while (true) {
                                if (ikVar.v()) {
                                    zlVarS.h(new rn1(ikVar.o()));
                                    break;
                                }
                                zl zlVar = zlVarS;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(ikVar);
                                    long j5 = kk.b;
                                    long j6 = andIncrement2 / j5;
                                    int i3 = (int) (andIncrement2 % j5);
                                    if (bnVar4.d != j6) {
                                        try {
                                            bn bnVarJ2 = ikVar.j(j6, bnVar4);
                                            if (bnVarJ2 == null) {
                                                zlVarS = zlVar;
                                            } else {
                                                bnVar2 = bnVarJ2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            zlVarS = zlVar;
                                            zlVarS.C();
                                            throw th;
                                        }
                                    } else {
                                        bnVar2 = bnVar4;
                                    }
                                    ik ikVar2 = ikVar;
                                    objF2 = ikVar2.F(bnVar2, i3, andIncrement2, zlVar);
                                    ikVar = ikVar2;
                                    bn bnVar5 = bnVar2;
                                    zlVarS = zlVar;
                                    if (objF2 == kk.m) {
                                        zlVarS.a(bnVar5, i3);
                                        break;
                                    }
                                    if (objF2 == kk.o) {
                                        if (andIncrement2 < ikVar.r()) {
                                            bnVar5.a();
                                        }
                                        bnVar4 = bnVar5;
                                    } else {
                                        if (objF2 == kk.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        bnVar5.a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    zlVarS = zlVar;
                                    th = th;
                                    zlVarS.C();
                                    throw th;
                                }
                            }
                        } else {
                            bnVar.a();
                        }
                        zlVarS.i(objF2, null);
                        break;
                    }
                    zlVarS.a(bnVar, i2);
                    return zlVarS.u();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thO = this.o();
        int i4 = nz1.a;
        throw thO;
    }

    public final long m() {
        return lf.a.getLongVolatile(this, m);
    }

    public final Throwable n() {
        return (Throwable) lf.a.getObjectVolatile(this, l);
    }

    public final Throwable o() {
        Throwable thN = n();
        return thN == null ? new jo("Channel was closed") : thN;
    }

    public final long p() {
        return lf.a.getLongVolatile(this, r);
    }

    public final Throwable q() {
        Throwable thN = n();
        return thN == null ? new ko("Channel was closed") : thN;
    }

    public final long r() {
        return lf.a.getLongVolatile(this, t) & 1152921504606846975L;
    }

    public final void s(long j2) {
        if ((j.addAndGet(this, j2) & 4611686018427387904L) != 0) {
            while ((lf.a.getLongVolatile(this, p) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = lf.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, t) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f + ',');
        sb.append("data=[");
        int i2 = 0;
        boolean z = true;
        List listD = d91.D(unsafe.getObjectVolatile(this, q), unsafe.getObjectVolatile(this, s), unsafe.getObjectVolatile(this, n));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (((bn) obj) != kk.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            h81.b();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((bn) next).d;
            do {
                Object next2 = it.next();
                long j3 = ((bn) next2).d;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        bn bnVar = (bn) next;
        long jP = p();
        long jR = r();
        loop2: while (true) {
            int i3 = kk.b;
            int i4 = i2;
            while (i4 < i3) {
                str = null;
                long j4 = (bnVar.d * ((long) kk.b)) + ((long) i4);
                if (j4 >= jR && j4 >= jP) {
                    break loop2;
                }
                Object objK = bnVar.k(i4);
                boolean z2 = z;
                Object obj2 = bnVar.h.get(i4 * 2);
                if (objK instanceof xl) {
                    string = (j4 >= jP || j4 < jR) ? (j4 >= jR || j4 < jP) ? "cont" : "send" : "receive";
                } else if (objK instanceof eg2) {
                    string = "EB(" + objK + ')';
                } else if (sm.d(objK, kk.f) || sm.d(objK, kk.g)) {
                    string = "resuming_sender";
                } else {
                    if (objK != null && !objK.equals(kk.e) && !objK.equals(kk.i) && !objK.equals(kk.h) && !objK.equals(kk.k) && !objK.equals(kk.j) && !objK.equals(kk.l)) {
                        string = objK.toString();
                    }
                    i4++;
                    z = z2;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i4++;
                z = z2;
            }
            boolean z3 = z;
            str = null;
            bnVar = (bn) bnVar.b();
            if (bnVar == null) {
                break;
            }
            z = z3;
            i2 = 0;
        }
        if (sb.length() == 0) {
            h81.h("Char sequence is empty.");
            return str;
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                f(j2 & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = lf.a;
                        long j3 = q;
                        bn bnVarJ = (bn) unsafe.getObjectVolatile(this, j3);
                        long jP = p();
                        if (r() <= jP) {
                            break;
                        }
                        long j4 = kk.b;
                        long j5 = jP / j4;
                        if (bnVarJ.d != j5 && (bnVarJ = j(j5, bnVarJ)) == null) {
                            if (((bn) unsafe.getObjectVolatile(this, j3)).d < j5) {
                                break;
                            }
                        } else {
                            bnVarJ.a();
                            int i3 = (int) (jP % j4);
                            while (true) {
                                Object objK = bnVarJ.k(i3);
                                if (objK != null && objK != kk.e) {
                                    if (objK != kk.d && (objK == kk.j || objK == kk.l || objK == kk.i || objK == kk.h || (objK != kk.g && (objK == kk.f || jP != p())))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (bnVarJ.j(i3, objK, kk.h)) {
                                    i();
                                    break;
                                }
                            }
                            lf.a.compareAndSwapLong(this, r, jP, jP + 1);
                        }
                    }
                }
            } else {
                if (i2 != 3) {
                    h81.e(hz1.k("unexpected close status: ", i2));
                    return false;
                }
                bn bnVarF = f(j2 & 1152921504606846975L);
                Object objF = null;
                loop0: do {
                    for (int i4 = kk.b - 1; -1 < i4; i4--) {
                        long j6 = (bnVarF.d * ((long) kk.b)) + ((long) i4);
                        while (true) {
                            Object objK2 = bnVarF.k(i4);
                            if (objK2 == kk.i) {
                                break loop0;
                            }
                            if (objK2 != kk.d) {
                                if (objK2 != kk.e && objK2 != null) {
                                    if (!(objK2 instanceof dg2) && !(objK2 instanceof eg2)) {
                                        l50 l50Var = kk.g;
                                        if (objK2 == l50Var || objK2 == kk.f) {
                                            break loop0;
                                        }
                                        if (objK2 != l50Var) {
                                            break;
                                        }
                                    } else {
                                        if (j6 < p()) {
                                            break loop0;
                                        }
                                        dg2 dg2Var = objK2 instanceof eg2 ? ((eg2) objK2).a : (dg2) objK2;
                                        if (bnVarF.j(i4, objK2, kk.l)) {
                                            objF = np0.F(objF, dg2Var);
                                            bnVarF.m(i4, null);
                                            bnVarF.h();
                                            break;
                                        }
                                    }
                                } else {
                                    if (bnVarF.j(i4, objK2, kk.l)) {
                                        bnVarF.h();
                                        break;
                                    }
                                }
                            } else {
                                if (j6 < p()) {
                                    break loop0;
                                }
                                if (bnVarF.j(i4, objK2, kk.l)) {
                                    bnVarF.m(i4, null);
                                    bnVarF.h();
                                    break;
                                }
                            }
                        }
                    }
                    bnVarF = (bn) ((ct) lf.a.getObjectVolatile(bnVarF, ct.b));
                } while (bnVarF != null);
                if (objF != null) {
                    if (objF instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objF;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            C((dg2) arrayList.get(size), false);
                        }
                    } else {
                        C((dg2) objF, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean v() {
        return u(lf.a.getLongVolatile(this, t), true);
    }

    public final boolean w() {
        return u(lf.a.getLongVolatile(this, t), false);
    }

    public boolean x() {
        return false;
    }

    public final boolean y() {
        long jM = m();
        return jM == 0 || jM == Long.MAX_VALUE;
    }

    public final void z(long j2, bn bnVar) {
        ik ikVar;
        bn bnVar2;
        bn bnVar3;
        while (bnVar.d < j2 && (bnVar3 = (bn) bnVar.b()) != null) {
            bnVar = bnVar3;
        }
        while (true) {
            bn bnVar4 = bnVar;
            while (bnVar4.c() && (bnVar2 = (bn) bnVar4.b()) != null) {
                bnVar4 = bnVar2;
            }
            while (true) {
                Unsafe unsafe = lf.a;
                long j3 = n;
                tt1 tt1Var = (tt1) unsafe.getObjectVolatile(this, j3);
                if (tt1Var.d >= bnVar4.d) {
                    return;
                }
                if (!bnVar4.i()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    ikVar = this;
                    if (unsafe2.compareAndSwapObject(ikVar, n, tt1Var, bnVar4)) {
                        if (tt1Var.e()) {
                            tt1Var.d();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(ikVar, j3) != tt1Var) {
                        break;
                    } else {
                        this = ikVar;
                    }
                }
                if (bnVar4.e()) {
                    bnVar4.d();
                }
                this = ikVar;
            }
            bnVar = bnVar4;
        }
    }
}
