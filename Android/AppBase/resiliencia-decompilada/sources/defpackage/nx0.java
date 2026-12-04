package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nx0 implements dz0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ kd0 d;
    public final /* synthetic */ kd0 e;
    public final /* synthetic */ ox0 f;

    public nx0(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2, ox0 ox0Var) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = kd0Var;
        this.e = kd0Var2;
        this.f = ox0Var;
    }

    @Override // defpackage.dz0
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.dz0
    public final void b() {
        this.e.k(this.f.q);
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
