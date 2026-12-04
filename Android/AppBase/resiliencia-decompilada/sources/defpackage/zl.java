package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class zl extends i10 implements xl, tw, dg2 {
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final gv i;
    public final iw j;

    static {
        Unsafe unsafe = lf.a;
        k = unsafe.objectFieldOffset(zl.class.getDeclaredField("_decisionAndIndex$volatile"));
        m = unsafe.objectFieldOffset(zl.class.getDeclaredField("_state$volatile"));
        l = unsafe.objectFieldOffset(zl.class.getDeclaredField("_parentHandle$volatile"));
    }

    public zl(int i, gv gvVar) {
        super(i);
        this.i = gvVar;
        this.j = gvVar.f();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = p2.a;
    }

    public static void A(c71 c71Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + c71Var + ", already has " + obj).toString());
    }

    public static Object F(c71 c71Var, Object obj, int i, pd0 pd0Var) {
        if (obj instanceof zp) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (pd0Var != null || (c71Var instanceof ul)) {
            return new xp(obj, c71Var instanceof ul ? (ul) c71Var : null, pd0Var, (Throwable) null, 16);
        }
        return obj;
    }

    public String B() {
        return "CancellableContinuation";
    }

    public final void C() {
        zl zlVar;
        gv gvVar = this.i;
        Throwable th = null;
        g10 g10Var = gvVar instanceof g10 ? (g10) gvVar : null;
        if (g10Var != null) {
            long j = g10.m;
            loop0: while (true) {
                Object objectVolatile = lf.a.getObjectVolatile(g10Var, j);
                l50 l50Var = wa2.f;
                if (objectVolatile == l50Var) {
                    while (true) {
                        Unsafe unsafe = lf.a;
                        zl zlVar2 = this;
                        zlVar = zlVar2;
                        if (unsafe.compareAndSwapObject(g10Var, g10.m, l50Var, zlVar2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(g10Var, j) != l50Var) {
                            break;
                        } else {
                            this = zlVar;
                        }
                    }
                    this = zlVar;
                } else {
                    zlVar = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        dk.h(objectVolatile, "Inconsistent state ");
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = lf.a;
                        if (unsafe2.compareAndSwapObject(g10Var, g10.m, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(g10Var, j) != objectVolatile) {
                            dk.i("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th == null) {
                return;
            }
            zlVar.q();
            zlVar.m(th);
        }
    }

    public final void D(Object obj, int i, pd0 pd0Var) {
        zl zlVar;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = m;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c71)) {
                zl zlVar2 = this;
                if (objectVolatile instanceof dm) {
                    dm dmVar = (dm) objectVolatile;
                    if (unsafe.compareAndSwapInt(dmVar, dm.c, 0, 1)) {
                        if (pd0Var != null) {
                            zlVar2.o(pd0Var, dmVar.a, obj);
                            return;
                        }
                        return;
                    }
                }
                dk.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objF = F((c71) objectVolatile, obj, i, pd0Var);
            while (true) {
                Unsafe unsafe2 = lf.a;
                zlVar = this;
                if (unsafe2.compareAndSwapObject(zlVar, m, objectVolatile, objF)) {
                    if (!zlVar.z()) {
                        zlVar.q();
                    }
                    zlVar.s(i);
                    return;
                } else if (unsafe2.getObjectVolatile(zlVar, j) != objectVolatile) {
                    break;
                } else {
                    this = zlVar;
                }
            }
            this = zlVar;
        }
    }

    public final void E(kw kwVar) {
        gv gvVar = this.i;
        g10 g10Var = gvVar instanceof g10 ? (g10) gvVar : null;
        D(nc2.a, (g10Var != null ? g10Var.i : null) == kwVar ? 4 : this.h, null);
    }

    @Override // defpackage.dg2
    public final void a(tt1 tt1Var, int i) {
        while (true) {
            Unsafe unsafe = lf.a;
            long j = k;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                dk.t("invokeOnCancellation should be called at most once");
                return;
            }
            zl zlVar = this;
            if (unsafe.compareAndSwapInt(zlVar, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                zlVar.y(tt1Var);
                return;
            }
            this = zlVar;
        }
    }

    @Override // defpackage.i10
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        zl zlVar;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = m;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof c71) {
                dk.t("Not completed");
                return;
            }
            if (objectVolatile instanceof zp) {
                return;
            }
            if (objectVolatile instanceof xp) {
                xp xpVar = (xp) objectVolatile;
                if (xpVar.e != null) {
                    dk.t("Must be called at most once");
                    return;
                }
                xp xpVarA = xp.a(xpVar, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = lf.a;
                    zl zlVar2 = this;
                    if (unsafe2.compareAndSwapObject(zlVar2, m, objectVolatile, xpVarA)) {
                        ul ulVar = xpVar.b;
                        if (ulVar != null) {
                            zlVar2.n(ulVar, cancellationException);
                        }
                        pd0 pd0Var = xpVar.c;
                        if (pd0Var != null) {
                            zlVar2.o(pd0Var, cancellationException, xpVar.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(zlVar2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        zlVar = zlVar2;
                        break;
                    }
                    this = zlVar2;
                }
            } else {
                zl zlVar3 = this;
                CancellationException cancellationException3 = cancellationException;
                xp xpVar2 = new xp(objectVolatile, (ul) null, (pd0) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    xp xpVar3 = xpVar2;
                    Unsafe unsafe3 = lf.a;
                    zlVar = zlVar3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(zlVar, m, objectVolatile, xpVar3);
                    xpVar2 = xpVar3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(zlVar, j) != objectVolatile) {
                        break;
                    } else {
                        zlVar3 = zlVar;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = zlVar;
        }
    }

    @Override // defpackage.i10
    public final gv c() {
        return this.i;
    }

    @Override // defpackage.i10
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.tw
    public final tw e() {
        gv gvVar = this.i;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.j;
    }

    @Override // defpackage.i10
    public final Object g(Object obj) {
        return obj instanceof xp ? ((xp) obj).a : obj;
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        Throwable thA = sn1.a(obj);
        if (thA != null) {
            obj = new zp(thA, false);
        }
        D(obj, this.h, null);
    }

    @Override // defpackage.xl
    public final void i(Object obj, pd0 pd0Var) {
        D(obj, this.h, pd0Var);
    }

    @Override // defpackage.xl
    public final l50 j(Object obj, pd0 pd0Var) {
        zl zlVar;
        l50 l50Var = sm.b;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = m;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c71)) {
                return null;
            }
            Object objF = F((c71) objectVolatile, obj, this.h, pd0Var);
            while (true) {
                Unsafe unsafe2 = lf.a;
                zlVar = this;
                if (unsafe2.compareAndSwapObject(zlVar, m, objectVolatile, objF)) {
                    if (!zlVar.z()) {
                        zlVar.q();
                    }
                    return l50Var;
                }
                if (unsafe2.getObjectVolatile(zlVar, j) != objectVolatile) {
                    break;
                }
                this = zlVar;
            }
            this = zlVar;
        }
    }

    @Override // defpackage.xl
    public final boolean m(Throwable th) {
        zl zlVar;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = m;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c71)) {
                return false;
            }
            dm dmVar = new dm(this, th, (objectVolatile instanceof ul) || (objectVolatile instanceof tt1));
            while (true) {
                Unsafe unsafe2 = lf.a;
                zlVar = this;
                if (unsafe2.compareAndSwapObject(zlVar, m, objectVolatile, dmVar)) {
                    c71 c71Var = (c71) objectVolatile;
                    if (c71Var instanceof ul) {
                        zlVar.n((ul) objectVolatile, th);
                    } else if (c71Var instanceof tt1) {
                        zlVar.p((tt1) objectVolatile, th);
                    }
                    if (!zlVar.z()) {
                        zlVar.q();
                    }
                    zlVar.s(zlVar.h);
                    return true;
                }
                if (unsafe2.getObjectVolatile(zlVar, j) != objectVolatile) {
                    break;
                }
                this = zlVar;
            }
            this = zlVar;
        }
    }

    public final void n(ul ulVar, Throwable th) {
        try {
            switch (ulVar.a) {
                case 0:
                    ((ScheduledFuture) ulVar.b).cancel(false);
                    break;
                case 1:
                    ((kd0) ulVar.b).k(th);
                    break;
                default:
                    ((t10) ulVar.b).a();
                    break;
            }
        } catch (Throwable th2) {
            wi2.t(this.j, new aq("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(pd0 pd0Var, Throwable th, Object obj) {
        iw iwVar = this.j;
        try {
            pd0Var.d(th, obj, iwVar);
        } catch (Throwable th2) {
            wi2.t(iwVar, new aq("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void p(tt1 tt1Var, Throwable th) {
        iw iwVar = this.j;
        int intVolatile = lf.a.getIntVolatile(this, k) & 536870911;
        if (intVolatile == 536870911) {
            dk.t("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            tt1Var.g(intVolatile, iwVar);
        } catch (Throwable th2) {
            wi2.t(iwVar, new aq("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void q() {
        Unsafe unsafe = lf.a;
        long j = l;
        t10 t10Var = (t10) unsafe.getObjectVolatile(this, j);
        if (t10Var == null) {
            return;
        }
        t10Var.a();
        unsafe.putObjectVolatile(this, j, a71.f);
    }

    @Override // defpackage.xl
    public final void r(Object obj) {
        s(this.h);
    }

    public final void s(int i) {
        while (true) {
            Unsafe unsafe = lf.a;
            long j = k;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    dk.t("Already resumed");
                    return;
                }
                boolean z = i == 4;
                gv gvVar = this.i;
                if (!z && (gvVar instanceof g10)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.h;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        g10 g10Var = (g10) gvVar;
                        kw kwVar = g10Var.i;
                        iw iwVarF = g10Var.j.f();
                        if (kwVar.W(iwVarF)) {
                            kwVar.V(iwVarF, this);
                            return;
                        }
                        p60 p60VarA = v72.a();
                        if (p60VarA.h >= 4294967296L) {
                            p60VarA.Z(this);
                            return;
                        }
                        p60VarA.a0(true);
                        try {
                            yi.Q(this, gvVar, true);
                            do {
                            } while (p60VarA.c0());
                        } catch (Throwable th) {
                            try {
                                this.k(th);
                            } finally {
                                p60VarA.Y(true);
                            }
                        }
                        return;
                    }
                }
                yi.Q(this, gvVar, z);
                return;
            }
            zl zlVar = this;
            if (unsafe.compareAndSwapInt(zlVar, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = zlVar;
            }
        }
    }

    public Throwable t(tn0 tn0Var) {
        return tn0Var.w();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(B());
        sb.append('(');
        sb.append(tx.s0(this.i));
        sb.append("){");
        Object objectVolatile = lf.a.getObjectVolatile(this, m);
        if (objectVolatile instanceof c71) {
            str = "Active";
        } else {
            str = objectVolatile instanceof dm ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(tx.a0(this));
        return sb.toString();
    }

    public final Object u() {
        mn0 mn0Var;
        boolean z = z();
        while (true) {
            Unsafe unsafe = lf.a;
            long j = k;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    dk.t("Already suspended");
                    return null;
                }
                if (z) {
                    this.C();
                }
                Object objectVolatile = unsafe.getObjectVolatile(this, m);
                if (objectVolatile instanceof zp) {
                    throw ((zp) objectVolatile).a;
                }
                int i2 = this.h;
                if ((i2 != 1 && i2 != 2) || (mn0Var = (mn0) this.j.u(o3.V)) == null || mn0Var.b()) {
                    return this.g(objectVolatile);
                }
                CancellationException cancellationExceptionW = mn0Var.w();
                this.b(cancellationExceptionW);
                throw cancellationExceptionW;
            }
            zl zlVar = this;
            if (unsafe.compareAndSwapInt(zlVar, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((t10) unsafe.getObjectVolatile(zlVar, l)) == null) {
                    zlVar.w();
                }
                if (z) {
                    zlVar.C();
                }
                return sw.f;
            }
            this = zlVar;
        }
    }

    public final void v() {
        t10 t10VarW = w();
        if (t10VarW == null) {
            return;
        }
        Unsafe unsafe = lf.a;
        if (unsafe.getObjectVolatile(this, m) instanceof c71) {
            return;
        }
        t10VarW.a();
        unsafe.putObjectVolatile(this, l, a71.f);
    }

    public final t10 w() {
        mn0 mn0Var = (mn0) this.j.u(o3.V);
        if (mn0Var == null) {
            return null;
        }
        t10 t10VarG = qk.G(mn0Var, true, new kn(this));
        while (true) {
            Unsafe unsafe = lf.a;
            long j = l;
            zl zlVar = this;
            if (unsafe.compareAndSwapObject(zlVar, j, (Object) null, t10VarG) || unsafe.getObjectVolatile(zlVar, j) != null) {
                break;
            }
            this = zlVar;
        }
        return t10VarG;
    }

    public final void x(kd0 kd0Var) {
        y(new ul(kd0Var, (byte) 1));
    }

    public final void y(c71 c71Var) {
        c71 c71Var2;
        zl zlVar;
        zl zlVar2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = lf.a;
            long j = m;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof p2) {
                while (true) {
                    Unsafe unsafe3 = lf.a;
                    zl zlVar3 = this;
                    c71 c71Var3 = c71Var;
                    zlVar = zlVar3;
                    c71Var2 = c71Var3;
                    if (unsafe3.compareAndSwapObject(zlVar3, m, objectVolatile, c71Var3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(zlVar, j) != objectVolatile) {
                        break;
                    }
                    this = zlVar;
                    c71Var = c71Var2;
                }
            } else {
                c71Var2 = c71Var;
                zlVar = this;
                if ((objectVolatile instanceof ul) || (objectVolatile instanceof tt1)) {
                    A(c71Var2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof zp) {
                    zp zpVar = (zp) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(zpVar, zp.b, 0, 1)) {
                        A(c71Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof dm) {
                        Throwable th = zpVar.a;
                        if (c71Var2 instanceof ul) {
                            zlVar.n((ul) c71Var2, th);
                            return;
                        } else {
                            zlVar.p((tt1) c71Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof xp) {
                    xp xpVar = (xp) objectVolatile;
                    if (xpVar.b != null) {
                        A(c71Var2, objectVolatile);
                        throw null;
                    }
                    if (c71Var2 instanceof tt1) {
                        return;
                    }
                    ul ulVar = (ul) c71Var2;
                    Throwable th2 = xpVar.e;
                    if (th2 != null) {
                        zlVar.n(ulVar, th2);
                        return;
                    }
                    xp xpVarA = xp.a(xpVar, ulVar, null, 29);
                    do {
                        unsafe = lf.a;
                        if (unsafe.compareAndSwapObject(zlVar, m, objectVolatile, xpVarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(zlVar, j) == objectVolatile);
                } else {
                    if (c71Var2 instanceof tt1) {
                        return;
                    }
                    xp xpVar2 = new xp(objectVolatile, (ul) c71Var2, (pd0) null, (Throwable) null, 28);
                    while (true) {
                        xp xpVar3 = xpVar2;
                        Unsafe unsafe4 = lf.a;
                        zlVar2 = zlVar;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(zlVar2, m, objectVolatile, xpVar3);
                        xpVar2 = xpVar3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(zlVar2, j) != objectVolatile) {
                            break;
                        } else {
                            zlVar = zlVar2;
                        }
                    }
                }
                this = zlVar2;
                c71Var = c71Var2;
            }
            zlVar2 = zlVar;
            this = zlVar2;
            c71Var = c71Var2;
        }
    }

    public final boolean z() {
        if (this.h == 2) {
            return lf.a.getObjectVolatile((g10) this.i, g10.m) != null;
        }
        return false;
    }
}
