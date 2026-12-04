package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sn0 implements aj0 {
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final v61 f;

    static {
        Unsafe unsafe = lf.a;
        h = unsafe.objectFieldOffset(sn0.class.getDeclaredField("_isCompleting$volatile"));
        i = unsafe.objectFieldOffset(sn0.class.getDeclaredField("_rootCause$volatile"));
        g = unsafe.objectFieldOffset(sn0.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public sn0(v61 v61Var, Throwable th) {
        this.f = v61Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thC = c();
        if (thC == null) {
            lf.a.putObjectVolatile(this, i, th);
            return;
        }
        if (th == thC) {
            return;
        }
        Unsafe unsafe = lf.a;
        long j = g;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                dk.h(objectVolatile, "State is ");
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    @Override // defpackage.aj0
    public final boolean b() {
        return c() == null;
    }

    public final Throwable c() {
        return (Throwable) lf.a.getObjectVolatile(this, i);
    }

    @Override // defpackage.aj0
    public final v61 d() {
        return this.f;
    }

    public final boolean e() {
        return c() != null;
    }

    public final boolean f() {
        return lf.a.getIntVolatile(this, h) != 0;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = lf.a;
        long j = g;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                dk.h(objectVolatile, "State is ");
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thC = c();
        if (thC != null) {
            arrayList.add(0, thC);
        }
        if (th != null && !th.equals(thC)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, np0.n);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + e() + ", completing=" + f() + ", rootCause=" + c() + ", exceptions=" + lf.a.getObjectVolatile(this, g) + ", list=" + this.f + ']';
    }
}
