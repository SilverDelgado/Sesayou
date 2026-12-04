package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i10 extends p32 {
    public int h;

    public i10(int i) {
        super(0L, false);
        this.h = i;
    }

    public abstract gv c();

    public Throwable d(Object obj) {
        zp zpVar = obj instanceof zp ? (zp) obj : null;
        if (zpVar != null) {
            return zpVar.a;
        }
        return null;
    }

    public final void k(Throwable th) {
        wi2.t(c().f(), new vw("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public Object l() {
        return lf.a.getObjectVolatile(this, zl.m);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            gv gvVarC = c();
            gvVarC.getClass();
            g10 g10Var = (g10) gvVarC;
            hv hvVar = g10Var.j;
            Object obj = g10Var.l;
            iw iwVarF = hvVar.f();
            Object objP = sm.P(iwVarF, obj);
            mn0 mn0Var = null;
            kc2 kc2VarX = objP != sm.l ? to1.X(hvVar, iwVarF, objP) : null;
            try {
                iw iwVarF2 = hvVar.f();
                Object objL = l();
                Throwable thD = d(objL);
                if (thD == null) {
                    int i = this.h;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        mn0Var = (mn0) iwVarF2.u(o3.V);
                    }
                }
                if (mn0Var != null && !mn0Var.b()) {
                    CancellationException cancellationExceptionW = mn0Var.w();
                    b(cancellationExceptionW);
                    hvVar.h(oa1.a(cancellationExceptionW));
                } else if (thD != null) {
                    hvVar.h(new rn1(thD));
                } else {
                    hvVar.h(g(objL));
                }
            } finally {
                if (kc2VarX == null || kc2VarX.i0()) {
                    sm.G(iwVarF, objP);
                }
            }
        } catch (Throwable th) {
            k(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
