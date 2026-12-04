package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n7 implements sg1 {
    public vt0 a;
    public pz1 b;
    public cu0 c;
    public rw1 d;

    @Override // defpackage.sg1
    public final void a(i62 i62Var, z71 z71Var, w62 w62Var, zj zjVar, rl1 rl1Var, rl1 rl1Var2) {
        cu0 cu0Var = this.c;
        if (cu0Var != null) {
            wt0 wt0Var = cu0Var.m;
            synchronized (wt0Var.c) {
                try {
                    wt0Var.j = i62Var;
                    wt0Var.l = z71Var;
                    wt0Var.k = w62Var;
                    wt0Var.m = rl1Var;
                    wt0Var.n = rl1Var2;
                    if (wt0Var.e || wt0Var.d) {
                        wt0Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.sg1
    public final void b(i62 i62Var, wi0 wi0Var, ia iaVar, rv rvVar) {
        j(new h7(i62Var, this, wi0Var, iaVar, rvVar, (byte) 0));
    }

    @Override // defpackage.sg1
    public final void c() {
        j(null);
    }

    @Override // defpackage.sg1
    public final void d(i62 i62Var, i62 i62Var2) {
        cu0 cu0Var = this.c;
        if (cu0Var != null) {
            boolean z = (d72.b(cu0Var.h.b, i62Var2.b) && sm.d(cu0Var.h.c, i62Var2.c)) ? false : true;
            cu0Var.h = i62Var2;
            int size = cu0Var.j.size();
            for (int i = 0; i < size; i++) {
                ol1 ol1Var = (ol1) ((WeakReference) cu0Var.j.get(i)).get();
                if (ol1Var != null) {
                    ol1Var.g = i62Var2;
                }
            }
            wt0 wt0Var = cu0Var.m;
            synchronized (wt0Var.c) {
                wt0Var.j = null;
                wt0Var.l = null;
                wt0Var.k = null;
                wt0Var.m = null;
                wt0Var.n = null;
            }
            if (sm.d(i62Var, i62Var2)) {
                if (z) {
                    sk0 sk0Var = cu0Var.b;
                    int iF = d72.f(i62Var2.b);
                    int iE = d72.e(i62Var2.b);
                    d72 d72Var = cu0Var.h.c;
                    int iF2 = d72Var != null ? d72.f(d72Var.a) : -1;
                    d72 d72Var2 = cu0Var.h.c;
                    sk0Var.D().updateSelection((View) sk0Var.g, iF, iE, iF2, d72Var2 != null ? d72.e(d72Var2.a) : -1);
                    return;
                }
                return;
            }
            if (i62Var != null && (!sm.d(i62Var.a.g, i62Var2.a.g) || (d72.b(i62Var.b, i62Var2.b) && !sm.d(i62Var.c, i62Var2.c)))) {
                sk0 sk0Var2 = cu0Var.b;
                sk0Var2.D().restartInput((View) sk0Var2.g);
                return;
            }
            int size2 = cu0Var.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ol1 ol1Var2 = (ol1) ((WeakReference) cu0Var.j.get(i2)).get();
                if (ol1Var2 != null) {
                    i62 i62Var3 = cu0Var.h;
                    sk0 sk0Var3 = cu0Var.b;
                    if (ol1Var2.k) {
                        ol1Var2.g = i62Var3;
                        if (ol1Var2.i) {
                            sk0Var3.D().updateExtractedText((View) sk0Var3.g, ol1Var2.h, rc1.p(i62Var3));
                        }
                        d72 d72Var3 = i62Var3.c;
                        long j = i62Var3.b;
                        int iF3 = d72Var3 != null ? d72.f(d72Var3.a) : -1;
                        d72 d72Var4 = i62Var3.c;
                        sk0Var3.D().updateSelection((View) sk0Var3.g, d72.f(j), d72.e(j), iF3, d72Var4 != null ? d72.e(d72Var4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.sg1
    public final void e() {
        uy1 uy1Var;
        vt0 vt0Var = this.a;
        if (vt0Var == null || (uy1Var = (uy1) wa2.i(vt0Var, xs.q)) == null) {
            return;
        }
        ((qz) uy1Var).b();
    }

    @Override // defpackage.sg1
    public final void f() {
        uy1 uy1Var;
        vt0 vt0Var = this.a;
        if (vt0Var == null || (uy1Var = (uy1) wa2.i(vt0Var, xs.q)) == null) {
            return;
        }
        ((qz) uy1Var).a();
    }

    @Override // defpackage.sg1
    public final void g() {
        pz1 pz1Var = this.b;
        if (pz1Var != null) {
            pz1Var.d(null);
        }
        this.b = null;
        b31 b31VarI = i();
        if (b31VarI != null) {
            rw1 rw1Var = (rw1) b31VarI;
            synchronized (rw1Var) {
                rw1Var.t(rw1Var.m() + ((long) rw1Var.p), rw1Var.o, rw1Var.m() + ((long) rw1Var.p), rw1Var.m() + ((long) rw1Var.p) + ((long) rw1Var.q));
            }
        }
    }

    @Override // defpackage.sg1
    public final void h(rl1 rl1Var) {
        Rect rect;
        cu0 cu0Var = this.c;
        if (cu0Var != null) {
            cu0Var.l = new Rect(vy0.P(rl1Var.a), vy0.P(rl1Var.b), vy0.P(rl1Var.c), vy0.P(rl1Var.d));
            if (!cu0Var.j.isEmpty() || (rect = cu0Var.l) == null) {
                return;
            }
            cu0Var.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final b31 i() {
        rw1 rw1Var = this.d;
        if (rw1Var != null) {
            return rw1Var;
        }
        if (!b12.a) {
            return null;
        }
        rw1 rw1VarI = qk.i(2, gk.h);
        this.d = rw1VarI;
        return rw1VarI;
    }

    public final void j(h7 h7Var) {
        vt0 vt0Var = this.a;
        if (vt0Var == null) {
            return;
        }
        pz1 pz1Var = null;
        this.b = vt0Var.s ? wi2.v(vt0Var.s0(), null, new i(vt0Var, new m7(h7Var, this, vt0Var, pz1Var, (byte) 0), pz1Var, (byte) 13), 1) : null;
    }

    public final void k(vt0 vt0Var) {
        if (this.a != vt0Var) {
            nk0.c("Expected textInputModifierNode to be " + vt0Var + " but was " + this.a);
        }
        this.a = null;
    }
}
