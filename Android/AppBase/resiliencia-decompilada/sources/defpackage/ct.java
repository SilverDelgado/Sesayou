package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ct {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = lf.a;
        a = unsafe.objectFieldOffset(ct.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ct.class.getDeclaredField("_prev$volatile"));
    }

    public ct(tt1 tt1Var) {
        this._prev$volatile = tt1Var;
    }

    public final void a() {
        lf.a.putObjectVolatile(this, b, (Object) null);
    }

    public final ct b() {
        Object objectVolatile = lf.a.getObjectVolatile(this, a);
        if (objectVolatile == tm0.n) {
            return null;
        }
        return (ct) objectVolatile;
    }

    public abstract boolean c();

    public final void d() {
        ct ctVar;
        Unsafe unsafe;
        if (b() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = lf.a;
            long j = b;
            ct ctVar2 = (ct) unsafe2.getObjectVolatile(this, j);
            while (ctVar2 != null && ctVar2.c()) {
                ctVar2 = (ct) lf.a.getObjectVolatile(ctVar2, j);
            }
            ct ctVarB = b();
            ctVarB.getClass();
            do {
                ctVar = ctVarB;
                if (!ctVar.c()) {
                    break;
                } else {
                    ctVarB = ctVar.b();
                }
            } while (ctVarB != null);
            while (true) {
                Object objectVolatile = lf.a.getObjectVolatile(ctVar, j);
                ct ctVar3 = ((ct) objectVolatile) == null ? null : ctVar2;
                while (true) {
                    unsafe = lf.a;
                    if (unsafe.compareAndSwapObject(ctVar, b, objectVolatile, ctVar3)) {
                        break;
                    } else if (unsafe.getObjectVolatile(ctVar, j) != objectVolatile) {
                    }
                }
            }
            if (ctVar2 != null) {
                unsafe.putObjectVolatile(ctVar2, a, ctVar);
            }
            if (!ctVar.c() || ctVar.b() == null) {
                if (ctVar2 == null || !ctVar2.c()) {
                    return;
                }
            }
        }
    }
}
