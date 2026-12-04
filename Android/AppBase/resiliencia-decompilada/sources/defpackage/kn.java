package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kn extends pn0 {
    public final zl j;

    public kn(zl zlVar) {
        this.j = zlVar;
    }

    @Override // defpackage.pn0
    public final void n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        tn0 tn0VarL = l();
        zl zlVar = this.j;
        Throwable thT = zlVar.t(tn0VarL);
        if (zlVar.z()) {
            g10 g10Var = (g10) zlVar.i;
            long j = g10.m;
            loop0: while (true) {
                Object objectVolatile = lf.a.getObjectVolatile(g10Var, j);
                l50 l50Var = wa2.f;
                if (sm.d(objectVolatile, l50Var)) {
                    do {
                        unsafe = lf.a;
                        if (unsafe.compareAndSwapObject(g10Var, g10.m, l50Var, thT)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(g10Var, j) == l50Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = lf.a;
                        if (unsafe2.compareAndSwapObject(g10Var, g10.m, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(g10Var, j) == objectVolatile);
                }
            }
        }
        zlVar.m(thT);
        if (zlVar.z()) {
            return;
        }
        zlVar.q();
    }
}
