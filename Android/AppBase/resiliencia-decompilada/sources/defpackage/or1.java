package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class or1 {
    public final jd1 a = u71.m(Boolean.FALSE);

    public final void a(b5 b5Var, wu1 wu1Var, iw iwVar, Consumer consumer) {
        f31 f31Var = new f31(new pr1[16]);
        rc1.t(wu1Var.a(), 0, new nr1(1, f31Var, f31.class, "add", "add(Ljava/lang/Object;)Z", 8));
        Arrays.sort(f31Var.f, 0, f31Var.h, new rp(new kd0[]{rb1.o, rb1.p}, (byte) 0));
        int i = f31Var.h;
        pr1 pr1Var = (pr1) (i == 0 ? null : f31Var.f[i - 1]);
        if (pr1Var == null) {
            return;
        }
        bm0 bm0Var = pr1Var.c;
        tr trVar = new tr(pr1Var.a, bm0Var, p5.b(iwVar), this, b5Var);
        s61 s61Var = pr1Var.d;
        rl1 rl1VarM = qk.A(s61Var).M(s61Var, true);
        long j = (((long) bm0Var.b) & 4294967295L) | (((long) bm0Var.a) << 32);
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(b5Var, t61.o(to1.S(rl1VarM)), new Point((int) (j >> 32), (int) (j & 4294967295L)), trVar);
        scrollCaptureTarget.setScrollBounds(t61.o(bm0Var));
        consumer.accept(scrollCaptureTarget);
    }
}
