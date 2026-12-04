package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh2 {
    public final th2 a;
    public zk0[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public gh2(th2 th2Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = th2Var;
        c(th2Var);
    }

    public final void a() {
        zk0[] zk0VarArr = this.b;
        if (zk0VarArr != null) {
            zk0 zk0VarH = zk0VarArr[0];
            zk0 zk0VarH2 = zk0VarArr[1];
            th2 th2Var = this.a;
            if (zk0VarH2 == null) {
                zk0VarH2 = th2Var.a.h(2);
            }
            if (zk0VarH == null) {
                zk0VarH = th2Var.a.h(1);
            }
            h(zk0.a(zk0VarH, zk0VarH2));
            zk0 zk0Var = this.b[ra1.i(16)];
            if (zk0Var != null) {
                g(zk0Var);
            }
            zk0 zk0Var2 = this.b[ra1.i(32)];
            if (zk0Var2 != null) {
                e(zk0Var2);
            }
            zk0 zk0Var3 = this.b[ra1.i(64)];
            if (zk0Var3 != null) {
                i(zk0Var3);
            }
        }
    }

    public abstract th2 b();

    public void c(th2 th2Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listE = th2Var.a.e(i);
            int i2 = ra1.i(i);
            this.c[i2] = (Rect[]) listE.toArray(new Rect[listE.size()]);
            if (i != 8) {
                List<Rect> listF = th2Var.a.f(i);
                this.d[i2] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            }
        }
    }

    public void d(int i, zk0 zk0Var) {
        if (this.b == null) {
            this.b = new zk0[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[ra1.i(i2)] = zk0Var;
            }
        }
    }

    public abstract void f(zk0 zk0Var);

    public abstract void h(zk0 zk0Var);

    public gh2() {
        this(new th2());
    }

    public void e(zk0 zk0Var) {
    }

    public void g(zk0 zk0Var) {
    }

    public void i(zk0 zk0Var) {
    }
}
