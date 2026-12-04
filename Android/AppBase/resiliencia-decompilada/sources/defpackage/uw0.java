package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class uw0 {
    public static final /* synthetic */ long a = lf.a.objectFieldOffset(uw0.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new ww0(8, false);

    public final boolean a(Runnable runnable) {
        uw0 uw0Var;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = a;
            ww0 ww0Var = (ww0) unsafe.getObjectVolatile(this, j);
            int iA = ww0Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                ww0 ww0VarC = ww0Var.c();
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    uw0Var = this;
                    if (unsafe2.compareAndSwapObject(uw0Var, a, ww0Var, ww0VarC) || unsafe2.getObjectVolatile(uw0Var, j) != ww0Var) {
                        break;
                    }
                    this = uw0Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                uw0Var = this;
            }
            this = uw0Var;
        }
    }

    public final void b() {
        uw0 uw0Var;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = a;
            ww0 ww0Var = (ww0) unsafe.getObjectVolatile(this, j);
            if (ww0Var.b()) {
                return;
            }
            ww0 ww0VarC = ww0Var.c();
            while (true) {
                uw0Var = this;
                if (lf.a.compareAndSwapObject(uw0Var, a, ww0Var, ww0VarC) || lf.a.getObjectVolatile(uw0Var, j) != ww0Var) {
                    break;
                } else {
                    this = uw0Var;
                }
            }
            this = uw0Var;
        }
    }

    public final int c() {
        ww0 ww0Var = (ww0) lf.a.getObjectVolatile(this, a);
        ww0Var.getClass();
        long longVolatile = lf.a.getLongVolatile(ww0Var, ww0.g);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object d() {
        uw0 uw0Var;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = a;
            ww0 ww0Var = (ww0) unsafe.getObjectVolatile(this, j);
            Object objD = ww0Var.d();
            if (objD != ww0.e) {
                return objD;
            }
            ww0 ww0VarC = ww0Var.c();
            while (true) {
                uw0Var = this;
                if (lf.a.compareAndSwapObject(uw0Var, a, ww0Var, ww0VarC) || lf.a.getObjectVolatile(uw0Var, j) != ww0Var) {
                    break;
                }
                this = uw0Var;
            }
            this = uw0Var;
        }
    }
}
