package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class om implements Runnable {
    public final /* synthetic */ byte f = 1;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public om(p1 p1Var, pm pmVar, pz0 pz0Var, mz0 mz0Var) {
        this.j = p1Var;
        this.g = pmVar;
        this.h = pz0Var;
        this.i = mz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        Object obj = this.j;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                qm qmVar = (qm) ((p1) obj).g;
                pz0 pz0Var = (pz0) obj3;
                pm pmVar = (pm) obj4;
                if (pmVar != null) {
                    qmVar.E = true;
                    pmVar.b.c(false);
                    qmVar.E = false;
                }
                if (pz0Var.isEnabled() && pz0Var.hasSubMenu()) {
                    ((mz0) obj2).q(pz0Var, null, 4);
                    break;
                }
                break;
            default:
                tg2.i((View) obj4, (xg2) obj3, (c81) obj2);
                ((ValueAnimator) obj).start();
                break;
        }
    }

    public om(View view, xg2 xg2Var, c81 c81Var, ValueAnimator valueAnimator) {
        this.g = view;
        this.h = xg2Var;
        this.i = c81Var;
        this.j = valueAnimator;
    }
}
