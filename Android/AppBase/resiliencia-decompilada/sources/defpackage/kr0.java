package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kr0 implements dz0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ kd0 d;
    public final /* synthetic */ lr0 e;
    public final /* synthetic */ rr0 f;
    public final /* synthetic */ kd0 g;

    public kr0(int i, int i2, Map map, kd0 kd0Var, lr0 lr0Var, rr0 rr0Var, kd0 kd0Var2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = kd0Var;
        this.e = lr0Var;
        this.f = rr0Var;
        this.g = kd0Var2;
    }

    @Override // defpackage.dz0
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.dz0
    public final void b() {
        pk0 pk0Var;
        dr0 dr0Var = this.f.f;
        boolean zS = this.e.s();
        kd0 kd0Var = this.g;
        if (!zS || (pk0Var = ((qk0) dr0Var.J.d).X) == null) {
            kd0Var.k(((qk0) dr0Var.J.d).q);
        } else {
            kd0Var.k(pk0Var.q);
        }
    }

    @Override // defpackage.dz0
    public final int c() {
        return this.b;
    }

    @Override // defpackage.dz0
    public final kd0 d() {
        return this.d;
    }

    @Override // defpackage.dz0
    public final int e() {
        return this.a;
    }
}
