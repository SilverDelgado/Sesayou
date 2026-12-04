package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p62 implements sg1 {
    public final View a;
    public final ke b;
    public final q62 c;
    public boolean d;
    public kd0 e;
    public kd0 f;
    public i62 g;
    public wi0 h;
    public final ArrayList i;
    public final Lazy j;
    public Rect k;
    public final gx l;
    public final f31 m;
    public t n;

    public p62(View view, b5 b5Var) {
        ke keVar = new ke(view);
        q62 q62Var = new q62(Choreographer.getInstance());
        this.a = view;
        this.b = keVar;
        this.c = q62Var;
        this.e = rb1.q;
        this.f = rb1.r;
        this.g = new i62("", d72.b, 4);
        this.h = wi0.g;
        this.i = new ArrayList();
        this.j = to1.F(rt0.g, new g8(this, (byte) 16));
        this.l = new gx(b5Var, keVar);
        this.m = new f31(new o62[16]);
    }

    @Override // defpackage.sg1
    public final void a(i62 i62Var, z71 z71Var, w62 w62Var, zj zjVar, rl1 rl1Var, rl1 rl1Var2) {
        gx gxVar = this.l;
        synchronized (gxVar.c) {
            try {
                gxVar.j = i62Var;
                gxVar.l = z71Var;
                gxVar.k = w62Var;
                gxVar.m = zjVar;
                gxVar.n = rl1Var;
                gxVar.o = rl1Var2;
                if (gxVar.e || gxVar.d) {
                    gxVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sg1
    public final void b(i62 i62Var, wi0 wi0Var, ia iaVar, rv rvVar) {
        this.d = true;
        this.g = i62Var;
        this.h = wi0Var;
        this.e = iaVar;
        this.f = rvVar;
        i(o62.f);
    }

    @Override // defpackage.sg1
    public final void c() {
        i(o62.f);
    }

    @Override // defpackage.sg1
    public final void d(i62 i62Var, i62 i62Var2) {
        boolean z = (d72.b(this.g.b, i62Var2.b) && sm.d(this.g.c, i62Var2.c)) ? false : true;
        this.g = i62Var2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            nl1 nl1Var = (nl1) ((WeakReference) this.i.get(i)).get();
            if (nl1Var != null) {
                nl1Var.d = i62Var2;
            }
        }
        gx gxVar = this.l;
        synchronized (gxVar.c) {
            gxVar.j = null;
            gxVar.l = null;
            gxVar.k = null;
            gxVar.m = u4.u;
            gxVar.n = null;
            gxVar.o = null;
        }
        if (sm.d(i62Var, i62Var2)) {
            if (z) {
                ke keVar = this.b;
                int iF = d72.f(i62Var2.b);
                int iE = d72.e(i62Var2.b);
                d72 d72Var = this.g.c;
                int iF2 = d72Var != null ? d72.f(d72Var.a) : -1;
                d72 d72Var2 = this.g.c;
                ((InputMethodManager) ((Lazy) keVar.h).getValue()).updateSelection((View) keVar.g, iF, iE, iF2, d72Var2 != null ? d72.e(d72Var2.a) : -1);
                return;
            }
            return;
        }
        if (i62Var != null && (!sm.d(i62Var.a.g, i62Var2.a.g) || (d72.b(i62Var.b, i62Var2.b) && !sm.d(i62Var.c, i62Var2.c)))) {
            ke keVar2 = this.b;
            ((InputMethodManager) ((Lazy) keVar2.h).getValue()).restartInput((View) keVar2.g);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            nl1 nl1Var2 = (nl1) ((WeakReference) this.i.get(i2)).get();
            if (nl1Var2 != null) {
                i62 i62Var3 = this.g;
                ke keVar3 = this.b;
                if (nl1Var2.h) {
                    nl1Var2.d = i62Var3;
                    if (nl1Var2.f) {
                        ((InputMethodManager) ((Lazy) keVar3.h).getValue()).updateExtractedText((View) keVar3.g, nl1Var2.e, vy0.T(i62Var3));
                    }
                    d72 d72Var3 = i62Var3.c;
                    long j = i62Var3.b;
                    int iF3 = d72Var3 != null ? d72.f(d72Var3.a) : -1;
                    d72 d72Var4 = i62Var3.c;
                    ((InputMethodManager) ((Lazy) keVar3.h).getValue()).updateSelection((View) keVar3.g, d72.f(j), d72.e(j), iF3, d72Var4 != null ? d72.e(d72Var4.a) : -1);
                }
            }
        }
    }

    @Override // defpackage.sg1
    public final void e() {
        i(o62.h);
    }

    @Override // defpackage.sg1
    public final void f() {
        i(o62.i);
    }

    @Override // defpackage.sg1
    public final void g() {
        this.d = false;
        this.e = rb1.s;
        this.f = rb1.t;
        this.k = null;
        i(o62.g);
    }

    @Override // defpackage.sg1
    public final void h(rl1 rl1Var) {
        Rect rect;
        this.k = new Rect(vy0.P(rl1Var.a), vy0.P(rl1Var.b), vy0.P(rl1Var.c), vy0.P(rl1Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(o62 o62Var) {
        this.m.b(o62Var);
        if (this.n == null) {
            t tVar = new t(this, (byte) 12);
            this.c.execute(tVar);
            this.n = tVar;
        }
    }
}
