package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s31 extends hv1 implements q31 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(s31.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long o = lf.a.objectFieldOffset(s31.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public s31() {
        super(1);
        this.owner$volatile = to1.e;
    }

    @Override // defpackage.q31
    public final void b(Object obj) {
        while (this.e()) {
            Unsafe unsafe = lf.a;
            long j = o;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            l50 l50Var = to1.e;
            if (objectVolatile != l50Var) {
                if (objectVolatile != obj && obj != null) {
                    dk.s("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    s31 s31Var = this;
                    if (lf.a.compareAndSwapObject(s31Var, o, objectVolatile, l50Var)) {
                        s31Var.c();
                        return;
                    } else {
                        if (lf.a.getObjectVolatile(s31Var, j) != objectVolatile) {
                            this = s31Var;
                            break;
                        }
                        this = s31Var;
                    }
                }
            }
        }
        dk.t("This mutex is not locked");
    }

    @Override // defpackage.q31
    public final Object d(hv hvVar) {
        boolean zF = f();
        nc2 nc2Var = nc2.a;
        if (!zF) {
            zl zlVarS = sm.s(p5.E(hvVar));
            try {
                r31 r31Var = new r31(this, zlVarS);
                while (true) {
                    int andDecrement = hv1.j.getAndDecrement(this);
                    if (andDecrement <= this.f) {
                        if (andDecrement > 0) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
                            s31 s31Var = r31Var.g;
                            atomicReferenceFieldUpdater.set(s31Var, null);
                            zl zlVar = r31Var.f;
                            zlVar.D(nc2Var, zlVar.h, new yl((Object) new q(s31Var, r31Var, (byte) 17), (byte) 0));
                            break;
                        }
                        if (a(r31Var)) {
                            break;
                        }
                    }
                }
                Object objU = zlVarS.u();
                sw swVar = sw.f;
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
        }
        return nc2Var;
    }

    public final boolean e() {
        return Math.max(lf.a.getIntVolatile(this, hv1.k), 0) == 0;
    }

    public final boolean f() {
        s31 s31Var;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = hv1.k;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.f) {
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    long j2 = hv1.k;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.f;
                    if (intVolatile2 <= i) {
                        s31Var = this;
                        break;
                    }
                    s31 s31Var2 = this;
                    s31Var = s31Var2;
                    if (unsafe2.compareAndSwapInt(s31Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = s31Var;
                }
            } else {
                s31Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(s31Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(s31Var, o, (Object) null);
                    return true;
                }
            }
            this = s31Var;
        }
    }

    public final String toString() {
        return "Mutex@" + tx.a0(this) + "[isLocked=" + e() + ",owner=" + lf.a.getObjectVolatile(this, o) + ']';
    }
}
