package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q9 implements k42 {
    public final View a;
    public final kd0 b;
    public final zc0 c;
    public final o31 d = new o31();
    public final ry1 e = new ry1(new i9(this, 0));
    public final i9 f = new i9(this, 1);
    public final i9 g = new i9(this, 2);
    public ActionMode h;
    public o9 i;
    public Runnable j;

    public q9(View view, kd0 kd0Var, zc0 zc0Var) {
        this.a = view;
        this.b = kd0Var;
        this.c = zc0Var;
    }

    @Override // defpackage.k42
    public final Object a(b42 b42Var, m22 m22Var) {
        gv gvVar = null;
        byte b = 0;
        p9 p9Var = new p9(this, b42Var, gvVar, b);
        o31 o31Var = this.d;
        o31Var.getClass();
        Object objR = p5.r(new m31(o31Var, p9Var, gvVar, b), m22Var);
        return objR == sw.f ? objR : nc2.a;
    }
}
