package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pn0 extends tw0 implements t10, aj0 {
    public tn0 i;

    @Override // defpackage.t10
    public final void a() {
        pn0 pn0Var;
        Unsafe unsafe;
        long j;
        tn0 tn0VarL = l();
        while (true) {
            Object objL = tn0VarL.L();
            if (objL instanceof pn0) {
                if (objL != this) {
                    return;
                }
                o50 o50Var = np0.p;
                do {
                    unsafe = lf.a;
                    j = tn0.g;
                    if (unsafe.compareAndSwapObject(tn0VarL, j, objL, o50Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(tn0VarL, j) == objL);
            } else {
                if (!(objL instanceof aj0) || ((aj0) objL).d() == null) {
                    return;
                }
                while (true) {
                    Object objH = this.h();
                    if (objH instanceof nm1) {
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    objH.getClass();
                    tw0 tw0Var = (tw0) objH;
                    Unsafe unsafe2 = lf.a;
                    long j2 = tw0.h;
                    nm1 nm1Var = (nm1) unsafe2.getObjectVolatile(tw0Var, j2);
                    if (nm1Var == null) {
                        nm1Var = new nm1(tw0Var);
                        unsafe2.putObjectVolatile(tw0Var, j2, nm1Var);
                    }
                    nm1 nm1Var2 = nm1Var;
                    while (true) {
                        Unsafe unsafe3 = lf.a;
                        long j3 = tw0.f;
                        pn0Var = this;
                        if (unsafe3.compareAndSwapObject(pn0Var, j3, objH, nm1Var2)) {
                            tw0Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(pn0Var, j3) != objH) {
                            break;
                        } else {
                            this = pn0Var;
                        }
                    }
                    this = pn0Var;
                }
            }
        }
    }

    @Override // defpackage.aj0
    public final boolean b() {
        return true;
    }

    @Override // defpackage.aj0
    public final v61 d() {
        return null;
    }

    public final tn0 l() {
        tn0 tn0Var = this.i;
        if (tn0Var != null) {
            return tn0Var;
        }
        sm.L("job");
        throw null;
    }

    public boolean m() {
        return true;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.tw0
    public final String toString() {
        return getClass().getSimpleName() + '@' + tx.a0(this) + "[job@" + tx.a0(l()) + ']';
    }
}
