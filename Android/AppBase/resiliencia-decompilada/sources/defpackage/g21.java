package defpackage;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class g21 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final vp1 b = new vp1();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final y4 j;

    public g21() {
        Object obj = k;
        this.f = obj;
        this.j = new y4(this, (byte) 8);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        qe.q().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        dk.t(hz1.m("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(gw0 gw0Var) {
        if (gw0Var.g) {
            if (!gw0Var.f()) {
                gw0Var.a(false);
                return;
            }
            int i = gw0Var.h;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            gw0Var.h = i2;
            gw0Var.f.c(this.e);
        }
    }

    public final void c(gw0 gw0Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (gw0Var != null) {
                b(gw0Var);
                gw0Var = null;
            } else {
                vp1 vp1Var = this.b;
                vp1Var.getClass();
                tp1 tp1Var = new tp1(vp1Var);
                vp1Var.h.put(tp1Var, Boolean.FALSE);
                while (tp1Var.hasNext()) {
                    b((gw0) ((Map.Entry) tp1Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ob0 ob0Var, s71 s71Var) {
        a("observe");
        if (ob0Var.S.h == iu0.f) {
            return;
        }
        fw0 fw0Var = new fw0(this, ob0Var, s71Var);
        gw0 gw0Var = (gw0) this.b.a(s71Var, fw0Var);
        if (gw0Var != null && !gw0Var.e(ob0Var)) {
            dk.i("Cannot add the same observer with different lifecycles");
        } else {
            if (gw0Var != null) {
                return;
            }
            ob0Var.S.a(fw0Var);
        }
    }

    public final void e(s71 s71Var) {
        a("removeObserver");
        vp1 vp1Var = this.b;
        WeakHashMap weakHashMap = vp1Var.h;
        sp1 sp1Var = vp1Var.f;
        while (sp1Var != null && !sp1Var.f.equals(s71Var)) {
            sp1Var = sp1Var.h;
        }
        gw0 gw0Var = null;
        if (sp1Var != null) {
            vp1Var.i--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((up1) it.next()).a(sp1Var);
                }
            }
            sp1 sp1Var2 = sp1Var.i;
            sp1 sp1Var3 = sp1Var.h;
            if (sp1Var2 != null) {
                sp1Var2.h = sp1Var3;
            } else {
                vp1Var.f = sp1Var3;
            }
            sp1 sp1Var4 = sp1Var.h;
            if (sp1Var4 != null) {
                sp1Var4.i = sp1Var2;
            } else {
                vp1Var.g = sp1Var2;
            }
            sp1Var.h = null;
            sp1Var.i = null;
            gw0Var = sp1Var.g;
        }
        if (gw0Var == null) {
            return;
        }
        gw0Var.c();
        gw0Var.a(false);
    }

    public final void f(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
