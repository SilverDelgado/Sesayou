package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t42 {
    public final xb a;
    public final k72 b;
    public final boolean e;
    public final yz g;
    public final aa0 h;
    public mg j;
    public mq0 k;
    public final int c = Integer.MAX_VALUE;
    public final boolean d = true;
    public final boolean f = true;
    public final List i = t50.f;

    public t42(xb xbVar, k72 k72Var, boolean z, yz yzVar, aa0 aa0Var) {
        this.a = xbVar;
        this.b = k72Var;
        this.e = z;
        this.g = yzVar;
        this.h = aa0Var;
    }

    public final void a(mq0 mq0Var) {
        mg mgVar = this.j;
        if (mgVar == null || mq0Var != this.k || mgVar.b()) {
            this.k = mq0Var;
            mgVar = new mg(this.a, ra1.p(this.b, mq0Var), this.i, this.g, this.h);
        }
        this.j = mgVar;
    }
}
