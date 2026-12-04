package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class gi extends ef2 {
    public Executor b;
    public np0 c;
    public ci d;
    public a4 e;
    public sk0 f;
    public p1 g;
    public fi h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public g21 p;
    public g21 q;
    public g21 r;
    public g21 s;
    public g21 t;
    public g21 v;
    public g21 x;
    public g21 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void h(g21 g21Var, Object obj) {
        boolean z;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            g21Var.f(obj);
            return;
        }
        synchronized (g21Var.a) {
            z = g21Var.f == g21.k;
            g21Var.f = obj;
        }
        if (z) {
            qe qeVarQ = qe.q();
            y4 y4Var = g21Var.j;
            dz dzVar = qeVarQ.a;
            if (dzVar.c == null) {
                synchronized (dzVar.a) {
                    try {
                        if (dzVar.c == null) {
                            dzVar.c = dz.q(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            dzVar.c.post(y4Var);
        }
    }

    public final int e() {
        ci ciVar = this.d;
        if (ciVar != null) {
            return wa2.q(ciVar, this.e);
        }
        return 0;
    }

    public final void f(int i) {
        g21 g21Var = this.x;
        if (g21Var == null) {
            g21Var = new g21();
            this.x = g21Var;
        }
        h(g21Var, Integer.valueOf(i));
    }

    public final void g(boolean z) {
        g21 g21Var = this.t;
        if (g21Var == null) {
            g21Var = new g21();
            this.t = g21Var;
        }
        h(g21Var, Boolean.valueOf(z));
    }
}
