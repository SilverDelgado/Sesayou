package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qg2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ xg2 a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ th2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public qg2(xg2 xg2Var, th2 th2Var, th2 th2Var2, int i, View view) {
        this.a = xg2Var;
        this.b = th2Var;
        this.c = th2Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gh2 ah2Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        xg2 xg2Var = this.a;
        wg2 wg2Var = xg2Var.a;
        wg2Var.e(animatedFraction);
        float fC = wg2Var.c();
        PathInterpolator pathInterpolator = tg2.e;
        int i = Build.VERSION.SDK_INT;
        th2 th2Var = this.b;
        if (i >= 36) {
            ah2Var = new fh2(th2Var);
        } else if (i >= 35) {
            ah2Var = new eh2(th2Var);
        } else if (i >= 34) {
            ah2Var = new dh2(th2Var);
        } else if (i >= 31) {
            ah2Var = new ch2(th2Var);
        } else if (i >= 30) {
            ah2Var = new bh2(th2Var);
        } else {
            ah2Var = i >= 29 ? new ah2(th2Var) : new yg2(th2Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            qh2 qh2Var = th2Var.a;
            if (i3 == 0) {
                ah2Var.d(i2, qh2Var.h(i2));
            } else {
                zk0 zk0VarH = qh2Var.h(i2);
                zk0 zk0VarH2 = this.c.a.h(i2);
                float f = 1.0f - fC;
                ah2Var.d(i2, th2.a(zk0VarH, (int) (((double) ((zk0VarH.a - zk0VarH2.a) * f)) + 0.5d), (int) (((double) ((zk0VarH.b - zk0VarH2.b) * f)) + 0.5d), (int) (((double) ((zk0VarH.c - zk0VarH2.c) * f)) + 0.5d), (int) (((double) ((zk0VarH.d - zk0VarH2.d) * f)) + 0.5d)));
            }
        }
        tg2.h(this.e, ah2Var.b(), Collections.singletonList(xg2Var));
    }
}
