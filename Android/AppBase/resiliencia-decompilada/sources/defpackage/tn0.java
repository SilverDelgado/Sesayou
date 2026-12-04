package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tn0 implements mn0 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = lf.a;
        g = unsafe.objectFieldOffset(tn0.class.getDeclaredField("_state$volatile"));
        f = unsafe.objectFieldOffset(tn0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public tn0(boolean z) {
        this._state$volatile = z ? np0.p : np0.o;
    }

    public static mn V(tw0 tw0Var) {
        while (tw0Var.k()) {
            tw0Var = tw0Var.j();
        }
        while (true) {
            tw0Var = tw0Var.i();
            if (!tw0Var.k()) {
                if (tw0Var instanceof mn) {
                    return (mn) tw0Var;
                }
                if (tw0Var instanceof v61) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof sn0)) {
            if (obj instanceof aj0) {
                return ((aj0) obj).b() ? "Active" : "New";
            }
            return obj instanceof zp ? "Cancelled" : "Completed";
        }
        sn0 sn0Var = (sn0) obj;
        if (sn0Var.e()) {
            return "Cancelling";
        }
        return sn0Var.f() ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && I();
    }

    public final void B(aj0 aj0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Unsafe unsafe = lf.a;
        long j = f;
        ln lnVar = (ln) unsafe.getObjectVolatile(this, j);
        if (lnVar != null) {
            lnVar.a();
            unsafe.putObjectVolatile(this, j, a71.f);
        }
        aq aqVar = null;
        zp zpVar = obj instanceof zp ? (zp) obj : null;
        Throwable th = zpVar != null ? zpVar.a : null;
        if (aj0Var instanceof pn0) {
            try {
                ((pn0) aj0Var).n(th);
                return;
            } catch (Throwable th2) {
                N(new aq("Exception in completion handler " + aj0Var + " for " + this, th2));
                return;
            }
        }
        v61 v61VarD = aj0Var.d();
        if (v61VarD != null) {
            v61VarD.e(new tv0(1), 1);
            Object objH = v61VarD.h();
            objH.getClass();
            for (tw0 tw0VarI = (tw0) objH; !tw0VarI.equals(v61VarD); tw0VarI = tw0VarI.i()) {
                if (tw0VarI instanceof pn0) {
                    try {
                        ((pn0) tw0VarI).n(th);
                    } catch (Throwable th3) {
                        if (aqVar != null) {
                            d91.i(aqVar, th3);
                        } else {
                            aqVar = new aq("Exception in completion handler " + tw0VarI + " for " + this, th3);
                        }
                    }
                }
            }
            if (aqVar != null) {
                N(aqVar);
            }
        }
    }

    public final Throwable C(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        tn0 tn0Var = (tn0) obj;
        Object objL = tn0Var.L();
        if (objL instanceof sn0) {
            thC = ((sn0) objL).c();
        } else if (objL instanceof zp) {
            thC = ((zp) objL).a;
        } else {
            if (objL instanceof aj0) {
                dk.h(objL, "Cannot be cancelling child in this state: ");
                return null;
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new nn0("Parent job is ".concat(c0(objL)), thC, tn0Var) : cancellationException;
    }

    @Override // defpackage.mn0
    public final t10 D(kd0 kd0Var) {
        return P(true, new gn0(kd0Var));
    }

    public final Object E(sn0 sn0Var, Object obj) throws Throwable {
        Throwable th;
        tn0 tn0Var;
        sn0 sn0Var2;
        zp zpVar = obj instanceof zp ? (zp) obj : null;
        Throwable th2 = zpVar != null ? zpVar.a : null;
        synchronized (sn0Var) {
            try {
                sn0Var.e();
                ArrayList arrayListG = sn0Var.g(th2);
                Throwable thH = H(sn0Var, arrayListG);
                if (thH != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            int size = arrayListG.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListG.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thH && th3 != thH && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    d91.i(thH, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thH != null && thH != th2) {
                    obj = new zp(thH, false);
                }
                if (thH != null && (x(thH) || M(thH))) {
                    obj.getClass();
                    lf.a.compareAndSwapInt((zp) obj, zp.b, 0, 1);
                }
                X(obj);
                Object bj0Var = obj instanceof aj0 ? new bj0((aj0) obj) : obj;
                while (true) {
                    Unsafe unsafe = lf.a;
                    long j = g;
                    tn0Var = this;
                    sn0Var2 = sn0Var;
                    if (unsafe.compareAndSwapObject(tn0Var, j, sn0Var2, bj0Var) || unsafe.getObjectVolatile(tn0Var, j) != sn0Var2) {
                        break;
                    }
                    this = tn0Var;
                    sn0Var = sn0Var2;
                }
                tn0Var.B(sn0Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        return d91.E(this, hwVar);
    }

    public final Throwable H(sn0 sn0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (sn0Var.e()) {
                return new nn0(z(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof f82) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof f82)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean I() {
        return true;
    }

    public boolean J() {
        return this instanceof sp;
    }

    public final v61 K(aj0 aj0Var) {
        v61 v61VarD = aj0Var.d();
        if (v61VarD != null) {
            return v61VarD;
        }
        if (aj0Var instanceof o50) {
            return new v61();
        }
        if (aj0Var instanceof pn0) {
            a0((pn0) aj0Var);
            return null;
        }
        dk.h(aj0Var, "State should have list: ");
        return null;
    }

    public final Object L() {
        return lf.a.getObjectVolatile(this, g);
    }

    public boolean M(Throwable th) {
        return false;
    }

    public final void O(mn0 mn0Var) {
        long j = f;
        a71 a71Var = a71.f;
        if (mn0Var == null) {
            lf.a.putObjectVolatile(this, j, a71Var);
            return;
        }
        mn0Var.start();
        ln lnVarP = mn0Var.p(this);
        Unsafe unsafe = lf.a;
        unsafe.putObjectVolatile(this, j, lnVarP);
        if (L() instanceof aj0) {
            return;
        }
        lnVarP.a();
        unsafe.putObjectVolatile(this, j, a71Var);
    }

    public final t10 P(boolean z, pn0 pn0Var) {
        tn0 tn0Var;
        pn0 pn0Var2;
        boolean zE;
        pn0Var.i = this;
        loop0: while (true) {
            Object objL = this.L();
            if (!(objL instanceof o50)) {
                tn0Var = this;
                pn0Var2 = pn0Var;
                boolean z2 = objL instanceof aj0;
                a71 a71Var = a71.f;
                if (z2) {
                    aj0 aj0Var = (aj0) objL;
                    v61 v61VarD = aj0Var.d();
                    if (v61VarD == null) {
                        tn0Var.a0((pn0) objL);
                    } else {
                        if (pn0Var2.m()) {
                            sn0 sn0Var = aj0Var instanceof sn0 ? (sn0) aj0Var : null;
                            Throwable thC = sn0Var != null ? sn0Var.c() : null;
                            if (thC == null) {
                                zE = v61VarD.e(pn0Var2, 5);
                            } else if (z) {
                                pn0Var2.n(thC);
                                return a71Var;
                            }
                        } else {
                            zE = v61VarD.e(pn0Var2, 1);
                        }
                        if (zE) {
                            break;
                        }
                    }
                    this = tn0Var;
                    pn0Var = pn0Var2;
                } else if (z) {
                    Object objL2 = tn0Var.L();
                    zp zpVar = objL2 instanceof zp ? (zp) objL2 : null;
                    pn0Var2.n(zpVar != null ? zpVar.a : null);
                }
                return a71Var;
            }
            o50 o50Var = (o50) objL;
            if (o50Var.f) {
                while (true) {
                    Unsafe unsafe = lf.a;
                    long j = g;
                    tn0Var = this;
                    pn0Var2 = pn0Var;
                    if (unsafe.compareAndSwapObject(tn0Var, j, objL, pn0Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(tn0Var, j) != objL) {
                        break;
                    }
                    this = tn0Var;
                    pn0Var = pn0Var2;
                }
            } else {
                tn0Var = this;
                pn0Var2 = pn0Var;
                tn0Var.Z(o50Var);
            }
            this = tn0Var;
            pn0Var = pn0Var2;
        }
        return pn0Var2;
    }

    @Override // defpackage.mn0
    public final Object Q(hv hvVar) {
        Object objL;
        nc2 nc2Var;
        do {
            objL = L();
            boolean z = objL instanceof aj0;
            nc2Var = nc2.a;
            if (!z) {
                qk.z(hvVar.f());
                return nc2Var;
            }
        } while (b0(objL) < 0);
        zl zlVar = new zl(1, p5.E(hvVar));
        zlVar.v();
        zlVar.y(new ul(qk.G(this, true, new un1(zlVar)), (byte) 2));
        Object objU = zlVar.u();
        sw swVar = sw.f;
        if (objU != swVar) {
            objU = nc2Var;
        }
        return objU == swVar ? objU : nc2Var;
    }

    public boolean R() {
        return this instanceof li;
    }

    public final Object S(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objD0;
        do {
            objD0 = d0(L(), obj);
            if (objD0 == np0.j) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                zp zpVar = obj instanceof zp ? (zp) obj : null;
                throw new IllegalStateException(str, zpVar != null ? zpVar.a : null);
            }
        } while (objD0 == np0.l);
        return objD0;
    }

    @Override // defpackage.mn0
    public final t10 T(boolean z, boolean z2, j jVar) {
        return P(z2, z ? new fn0(jVar) : new gn0(jVar));
    }

    public String U() {
        return getClass().getSimpleName();
    }

    public final void W(v61 v61Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        v61Var.e(new tv0(4), 4);
        Object objH = v61Var.h();
        objH.getClass();
        aq aqVar = null;
        for (tw0 tw0VarI = (tw0) objH; !tw0VarI.equals(v61Var); tw0VarI = tw0VarI.i()) {
            if ((tw0VarI instanceof pn0) && ((pn0) tw0VarI).m()) {
                try {
                    ((pn0) tw0VarI).n(th);
                } catch (Throwable th2) {
                    if (aqVar != null) {
                        d91.i(aqVar, th2);
                    } else {
                        aqVar = new aq("Exception in completion handler " + tw0VarI + " for " + this, th2);
                    }
                }
            }
        }
        if (aqVar != null) {
            N(aqVar);
        }
        x(th);
    }

    public final void Z(o50 o50Var) {
        v61 v61Var = new v61();
        Object zi0Var = o50Var.f ? v61Var : new zi0(v61Var);
        while (true) {
            Unsafe unsafe = lf.a;
            long j = g;
            tn0 tn0Var = this;
            o50 o50Var2 = o50Var;
            if (unsafe.compareAndSwapObject(tn0Var, j, o50Var2, zi0Var) || unsafe.getObjectVolatile(tn0Var, j) != o50Var2) {
                return;
            }
            this = tn0Var;
            o50Var = o50Var2;
        }
    }

    public final void a0(pn0 pn0Var) {
        pn0 pn0Var2;
        tn0 tn0Var;
        v61 v61Var = new v61();
        Unsafe unsafe = lf.a;
        unsafe.putObjectVolatile(v61Var, tw0.g, pn0Var);
        long j = tw0.f;
        unsafe.putObjectVolatile(v61Var, j, pn0Var);
        loop0: while (true) {
            if (pn0Var.h() != pn0Var) {
                pn0Var2 = pn0Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = lf.a;
                pn0Var2 = pn0Var;
                if (unsafe2.compareAndSwapObject(pn0Var2, tw0.f, pn0Var, v61Var)) {
                    v61Var.g(pn0Var2);
                    break loop0;
                }
                tn0Var = this;
                pn0Var = pn0Var2;
                if (unsafe2.getObjectVolatile(pn0Var2, j) != pn0Var2) {
                    break;
                } else {
                    this = tn0Var;
                }
            }
            this = tn0Var;
        }
        tw0 tw0VarI = pn0Var2.i();
        while (true) {
            Unsafe unsafe3 = lf.a;
            long j2 = g;
            tn0 tn0Var2 = this;
            if (unsafe3.compareAndSwapObject(tn0Var2, j2, pn0Var2, tw0VarI) || unsafe3.getObjectVolatile(tn0Var2, j2) != pn0Var2) {
                return;
            } else {
                this = tn0Var2;
            }
        }
    }

    @Override // defpackage.mn0
    public boolean b() {
        Object objL = L();
        return (objL instanceof aj0) && ((aj0) objL).b();
    }

    public final int b0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof o50;
        long j = g;
        if (z) {
            if (((o50) obj).f) {
                return 0;
            }
            o50 o50Var = np0.p;
            do {
                unsafe2 = lf.a;
                if (unsafe2.compareAndSwapObject(this, g, obj, o50Var)) {
                    Y();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof zi0)) {
            return 0;
        }
        v61 v61Var = ((zi0) obj).f;
        do {
            unsafe = lf.a;
            if (unsafe.compareAndSwapObject(this, g, obj, v61Var)) {
                Y();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // defpackage.mn0, defpackage.um
    public void d(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new nn0(z(), null, this);
        }
        t(cancellationException);
    }

    public final Object d0(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof aj0)) {
            return np0.j;
        }
        if ((!(obj instanceof o50) && !(obj instanceof pn0)) || (obj instanceof mn) || (obj2 instanceof zp)) {
            tn0 tn0Var = this;
            aj0 aj0Var = (aj0) obj;
            v61 v61VarK = tn0Var.K(aj0Var);
            if (v61VarK == null) {
                return np0.l;
            }
            sn0 sn0Var = aj0Var instanceof sn0 ? (sn0) aj0Var : null;
            if (sn0Var == null) {
                sn0Var = new sn0(v61VarK, null);
            }
            sn0 sn0Var2 = sn0Var;
            synchronized (sn0Var2) {
                if (sn0Var2.f()) {
                    return np0.j;
                }
                lf.a.putIntVolatile(sn0Var2, sn0.h, 1);
                if (sn0Var2 != aj0Var) {
                    while (true) {
                        Unsafe unsafe = lf.a;
                        long j = g;
                        tn0 tn0Var2 = tn0Var;
                        tn0Var = tn0Var2;
                        if (unsafe.compareAndSwapObject(tn0Var2, j, aj0Var, sn0Var2)) {
                            break;
                        }
                        if (unsafe.getObjectVolatile(tn0Var, j) != aj0Var) {
                            return np0.l;
                        }
                    }
                }
                boolean zE = sn0Var2.e();
                zp zpVar = obj2 instanceof zp ? (zp) obj2 : null;
                if (zpVar != null) {
                    sn0Var2.a(zpVar.a);
                }
                Throwable thC = zE ? null : sn0Var2.c();
                if (thC != null) {
                    tn0Var.W(v61VarK, thC);
                }
                mn mnVarV = V(v61VarK);
                if (mnVarV != null && tn0Var.e0(sn0Var2, mnVarV, obj2)) {
                    return np0.k;
                }
                v61VarK.e(new tv0(2), 2);
                mn mnVarV2 = V(v61VarK);
                return (mnVarV2 == null || !tn0Var.e0(sn0Var2, mnVarV2, obj2)) ? tn0Var.E(sn0Var2, obj2) : np0.k;
            }
        }
        aj0 aj0Var2 = (aj0) obj;
        Object bj0Var = obj2 instanceof aj0 ? new bj0((aj0) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = lf.a;
            long j2 = g;
            tn0 tn0Var3 = this;
            if (unsafe2.compareAndSwapObject(tn0Var3, j2, aj0Var2, bj0Var)) {
                tn0Var3.X(obj2);
                tn0Var3.B(aj0Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(tn0Var3, j2) != aj0Var2) {
                return np0.l;
            }
            this = tn0Var3;
        }
    }

    public final boolean e0(sn0 sn0Var, mn mnVar, Object obj) {
        while (qk.G(mnVar.j, false, new rn0(this, sn0Var, mnVar, obj)) == a71.f) {
            mnVar = V(mnVar);
            if (mnVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.gw
    public final hw getKey() {
        return o3.V;
    }

    public void o(Object obj) {
        n(obj);
    }

    @Override // defpackage.mn0
    public final ln p(tn0 tn0Var) {
        tn0 tn0Var2;
        mn mnVar = new mn(tn0Var);
        mnVar.i = this;
        loop0: while (true) {
            Object objL = this.L();
            if (objL instanceof o50) {
                o50 o50Var = (o50) objL;
                if (o50Var.f) {
                    while (true) {
                        Unsafe unsafe = lf.a;
                        long j = g;
                        tn0Var2 = this;
                        if (unsafe.compareAndSwapObject(tn0Var2, j, objL, mnVar)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(tn0Var2, j) != objL) {
                            break;
                        }
                        this = tn0Var2;
                    }
                } else {
                    tn0Var2 = this;
                    tn0Var2.Z(o50Var);
                }
                this = tn0Var2;
            } else {
                tn0Var2 = this;
                boolean z = objL instanceof aj0;
                a71 a71Var = a71.f;
                Throwable thC = null;
                if (!z) {
                    Object objL2 = tn0Var2.L();
                    zp zpVar = objL2 instanceof zp ? (zp) objL2 : null;
                    mnVar.n(zpVar != null ? zpVar.a : null);
                    return a71Var;
                }
                v61 v61VarD = ((aj0) objL).d();
                if (v61VarD != null) {
                    if (v61VarD.e(mnVar, 7)) {
                        break;
                    }
                    boolean zE = v61VarD.e(mnVar, 3);
                    Object objL3 = tn0Var2.L();
                    if (objL3 instanceof sn0) {
                        thC = ((sn0) objL3).c();
                    } else {
                        zp zpVar2 = objL3 instanceof zp ? (zp) objL3 : null;
                        if (zpVar2 != null) {
                            thC = zpVar2.a;
                        }
                    }
                    mnVar.n(thC);
                    if (zE) {
                        break;
                    }
                    return a71Var;
                }
                tn0Var2.a0((pn0) objL);
                this = tn0Var2;
            }
        }
        return mnVar;
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x005f, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x006b A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7 A[LOOP:2: B:53:0x00ae->B:60:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean s(Object obj) {
        tn0 tn0Var;
        Throwable thC;
        Object objL;
        Throwable thC2;
        l50 l50Var;
        Object objD0;
        aj0 aj0Var;
        v61 v61VarK;
        sn0 sn0Var;
        Unsafe unsafe;
        long j;
        Object objD1 = np0.j;
        if (J()) {
            do {
                Object objL2 = L();
                if (!(objL2 instanceof aj0) || ((objL2 instanceof sn0) && ((sn0) objL2).f())) {
                    objD1 = np0.j;
                    break;
                }
                objD1 = d0(objL2, new zp(C(obj), false));
            } while (objD1 == np0.l);
            if (objD1 != np0.k) {
                if (objD1 == np0.j) {
                    thC = null;
                    loop1: while (true) {
                        objL = this.L();
                        if (objL instanceof sn0) {
                            if (objL instanceof aj0) {
                                if (thC == null) {
                                    thC = this.C(obj);
                                }
                                aj0Var = (aj0) objL;
                                if (aj0Var.b()) {
                                    v61VarK = this.K(aj0Var);
                                    if (v61VarK == null) {
                                        tn0Var = this;
                                    } else {
                                        sn0Var = new sn0(v61VarK, thC);
                                        while (true) {
                                            unsafe = lf.a;
                                            j = g;
                                            tn0Var = this;
                                            if (unsafe.compareAndSwapObject(tn0Var, j, aj0Var, sn0Var)) {
                                                tn0Var.W(v61VarK, thC);
                                                objD0 = np0.j;
                                            } else if (unsafe.getObjectVolatile(tn0Var, j) != aj0Var) {
                                                this = tn0Var;
                                            }
                                        }
                                    }
                                    this = tn0Var;
                                } else {
                                    tn0Var = this;
                                    objD0 = tn0Var.d0(objL, new zp(thC, false));
                                    if (objD0 != np0.j) {
                                        dk.h(objL, "Cannot happen in ");
                                        return false;
                                    }
                                    if (objD0 != np0.l) {
                                        this = tn0Var;
                                    }
                                }
                            } else {
                                tn0Var = this;
                                objD0 = np0.m;
                            }
                            objD1 = objD0;
                            break;
                        }
                        synchronized (objL) {
                            if (lf.a.getObjectVolatile((sn0) objL, sn0.g) == np0.n) {
                                l50Var = np0.m;
                            } else {
                                boolean zE = ((sn0) objL).e();
                                if (thC == null) {
                                    thC = this.C(obj);
                                }
                                ((sn0) objL).a(thC);
                                thC2 = zE ? null : ((sn0) objL).c();
                                if (thC2 != null) {
                                    this.W(((sn0) objL).f, thC2);
                                }
                                l50Var = np0.j;
                            }
                        }
                        tn0Var = this;
                        objD1 = l50Var;
                        break;
                    }
                }
                tn0Var = this;
                if (objD1 != np0.j && objD1 != np0.k) {
                    if (objD1 == np0.m) {
                        return false;
                    }
                    tn0Var.n(objD1);
                    return true;
                }
            }
        } else {
            if (objD1 == np0.j) {
                thC = null;
                loop1: while (true) {
                    objL = this.L();
                    if (objL instanceof sn0) {
                        if (objL instanceof aj0) {
                            if (thC == null) {
                                thC = this.C(obj);
                            }
                            aj0Var = (aj0) objL;
                            if (aj0Var.b()) {
                                v61VarK = this.K(aj0Var);
                                if (v61VarK == null) {
                                    tn0Var = this;
                                } else {
                                    sn0Var = new sn0(v61VarK, thC);
                                    while (true) {
                                        unsafe = lf.a;
                                        j = g;
                                        tn0Var = this;
                                        if (unsafe.compareAndSwapObject(tn0Var, j, aj0Var, sn0Var)) {
                                            tn0Var.W(v61VarK, thC);
                                            objD0 = np0.j;
                                        } else if (unsafe.getObjectVolatile(tn0Var, j) != aj0Var) {
                                            this = tn0Var;
                                        }
                                    }
                                }
                                this = tn0Var;
                            } else {
                                tn0Var = this;
                                objD0 = tn0Var.d0(objL, new zp(thC, false));
                                if (objD0 != np0.j) {
                                    dk.h(objL, "Cannot happen in ");
                                    return false;
                                }
                                if (objD0 != np0.l) {
                                    this = tn0Var;
                                }
                            }
                        } else {
                            tn0Var = this;
                            objD0 = np0.m;
                        }
                        objD1 = objD0;
                        break;
                    }
                    synchronized (objL) {
                        if (lf.a.getObjectVolatile((sn0) objL, sn0.g) == np0.n) {
                            l50Var = np0.m;
                        } else {
                            boolean zE2 = ((sn0) objL).e();
                            if (thC == null) {
                                thC = this.C(obj);
                            }
                            ((sn0) objL).a(thC);
                            if (zE2) {
                            }
                            if (thC2 != null) {
                                this.W(((sn0) objL).f, thC2);
                            }
                            l50Var = np0.j;
                        }
                        tn0Var = this;
                        objD1 = l50Var;
                        break;
                    }
                }
            }
            tn0Var = this;
            if (objD1 != np0.j) {
                if (objD1 == np0.m) {
                    return false;
                }
                tn0Var.n(objD1);
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.mn0
    public final boolean start() {
        int iB0;
        do {
            iB0 = b0(L());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    public void t(CancellationException cancellationException) {
        s(cancellationException);
    }

    public final String toString() {
        return (U() + '{' + c0(L()) + '}') + '@' + tx.a0(this);
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        return d91.w(this, hwVar);
    }

    @Override // defpackage.mn0
    public final CancellationException w() {
        CancellationException cancellationException;
        Object objL = L();
        if (objL instanceof sn0) {
            Throwable thC = ((sn0) objL).c();
            if (thC == null) {
                dk.h(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
            return cancellationException == null ? new nn0(strConcat, thC, this) : cancellationException;
        }
        if (objL instanceof aj0) {
            dk.h(this, "Job is still new or active: ");
            return null;
        }
        if (!(objL instanceof zp)) {
            return new nn0(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((zp) objL).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new nn0(z(), th, this) : cancellationException;
    }

    public final boolean x(Throwable th) {
        if (R()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ln lnVar = (ln) lf.a.getObjectVolatile(this, f);
        if (lnVar == null || lnVar == a71.f) {
            return z;
        }
        return lnVar.c(th) || z;
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }

    public String z() {
        return "Job was cancelled";
    }

    public void Y() {
    }

    public void N(aq aqVar) {
        throw aqVar;
    }

    public void X(Object obj) {
    }

    public void n(Object obj) {
    }
}
