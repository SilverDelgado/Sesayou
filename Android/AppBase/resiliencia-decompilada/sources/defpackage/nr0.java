package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nr0 extends ar0 {
    public final /* synthetic */ rr0 b;
    public final /* synthetic */ od0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr0(rr0 rr0Var, od0 od0Var, String str) {
        super(str);
        this.b = rr0Var;
        this.c = od0Var;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        rr0 rr0Var = this.b;
        lr0 lr0Var = rr0Var.m;
        lr0Var.f = ez0Var.getLayoutDirection();
        lr0Var.g = ez0Var.b();
        lr0Var.h = ez0Var.l();
        boolean zS = ez0Var.s();
        od0 od0Var = this.c;
        if (zS || rr0Var.f.m == null) {
            rr0Var.i = 0;
            dz0 dz0Var = (dz0) od0Var.g(lr0Var, new du(j));
            return new mr0(dz0Var, rr0Var, rr0Var.i, dz0Var, (byte) 1);
        }
        rr0Var.j = 0;
        dz0 dz0Var2 = (dz0) od0Var.g(rr0Var.n, new du(j));
        return new mr0(dz0Var2, rr0Var, rr0Var.j, dz0Var2, (byte) 0);
    }
}
