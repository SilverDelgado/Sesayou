package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dl0 extends pg2 implements Runnable, l81, View.OnAttachStateChangeListener {
    public final uh2 h;
    public boolean i;
    public boolean j;
    public th2 k;

    public dl0(uh2 uh2Var) {
        super(!uh2Var.s ? 1 : 0);
        this.h = uh2Var;
    }

    @Override // defpackage.l81
    public final th2 a(View view, th2 th2Var) {
        this.k = th2Var;
        uh2 uh2Var = this.h;
        ld2 ld2Var = uh2Var.q;
        qh2 qh2Var = th2Var.a;
        ld2Var.f(ib1.u(qh2Var.h(8)));
        if (this.i) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.j) {
            uh2Var.r.f(ib1.u(qh2Var.h(8)));
            uh2.a(uh2Var, th2Var);
        }
        return uh2Var.s ? th2.b : th2Var;
    }

    @Override // defpackage.pg2
    public final void b(xg2 xg2Var) {
        this.i = false;
        this.j = false;
        th2 th2Var = this.k;
        if (xg2Var.a.b() > 0 && th2Var != null) {
            qh2 qh2Var = th2Var.a;
            uh2 uh2Var = this.h;
            uh2Var.r.f(ib1.u(qh2Var.h(8)));
            uh2Var.q.f(ib1.u(qh2Var.h(8)));
            uh2.a(uh2Var, th2Var);
        }
        this.k = null;
    }

    @Override // defpackage.pg2
    public final void c() {
        this.i = true;
        this.j = true;
    }

    @Override // defpackage.pg2
    public final th2 d(th2 th2Var, List list) {
        uh2 uh2Var = this.h;
        uh2.a(uh2Var, th2Var);
        return uh2Var.s ? th2.b : th2Var;
    }

    @Override // defpackage.pg2
    public final c81 e(xg2 xg2Var, c81 c81Var) {
        this.i = false;
        return c81Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.i) {
            this.i = false;
            this.j = false;
            th2 th2Var = this.k;
            if (th2Var != null) {
                uh2 uh2Var = this.h;
                uh2Var.r.f(ib1.u(th2Var.a.h(8)));
                uh2.a(uh2Var, th2Var);
                this.k = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
