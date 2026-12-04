package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends tn0 implements gv, rw {
    public final iw h;

    public w(iw iwVar, boolean z) {
        super(z);
        O((mn0) iwVar.u(o3.V));
        this.h = iwVar.q(this);
    }

    @Override // defpackage.tn0
    public final void N(aq aqVar) {
        wi2.t(this.h, aqVar);
    }

    @Override // defpackage.tn0
    public String U() {
        return super.U();
    }

    @Override // defpackage.tn0
    public final void X(Object obj) {
        if (!(obj instanceof zp)) {
            g0(obj);
        } else {
            zp zpVar = (zp) obj;
            f0(zpVar.a, lf.a.getIntVolatile(zpVar, zp.b) != 0);
        }
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.h;
    }

    @Override // defpackage.gv
    public final void h(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thA = sn1.a(obj);
        if (thA != null) {
            obj = new zp(thA, false);
        }
        Object objS = S(obj);
        if (objS == np0.k) {
            return;
        }
        o(objS);
    }

    public final void h0(uw uwVar, w wVar, od0 od0Var) {
        Object objG;
        int iOrdinal = uwVar.ordinal();
        nc2 nc2Var = nc2.a;
        if (iOrdinal == 0) {
            try {
                wa2.B(p5.E(p5.t(wVar, this, od0Var)), nc2Var);
                return;
            } catch (Throwable th) {
                h(new rn1(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                od0Var.getClass();
                p5.E(p5.t(wVar, this, od0Var)).h(nc2Var);
                return;
            }
            if (iOrdinal != 3) {
                dk.n();
                return;
            }
            try {
                iw iwVar = this.h;
                Object objP = sm.P(iwVar, null);
                try {
                    if (od0Var instanceof vg) {
                        wa2.f(2, od0Var);
                        objG = od0Var.g(wVar, this);
                    } else {
                        objG = p5.c0(od0Var, wVar, this);
                    }
                    sm.G(iwVar, objP);
                    if (objG != sw.f) {
                        h(objG);
                    }
                } catch (Throwable th2) {
                    sm.G(iwVar, objP);
                    throw th2;
                }
            } catch (Throwable th3) {
                h(new rn1(th3));
            }
        }
    }

    @Override // defpackage.rw
    public final iw k() {
        return this.h;
    }

    @Override // defpackage.tn0
    public final String z() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void g0(Object obj) {
    }

    public void f0(Throwable th, boolean z) {
    }
}
