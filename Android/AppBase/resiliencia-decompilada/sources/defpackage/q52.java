package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q52 implements ns1 {
    public final /* synthetic */ ns1 a;
    public final h00 b;
    public final h00 c;

    public q52(ns1 ns1Var, final r52 r52Var) {
        this.a = ns1Var;
        final byte b = 0;
        this.b = jy1.b(new zc0() { // from class: p52
            @Override // defpackage.zc0
            public final Object a() {
                byte b2 = b;
                r52 r52Var2 = r52Var;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(r52Var2.a.g() < r52Var2.b.g());
                    default:
                        return Boolean.valueOf(r52Var2.a.g() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = jy1.b(new zc0() { // from class: p52
            @Override // defpackage.zc0
            public final Object a() {
                byte b3 = b2;
                r52 r52Var2 = r52Var;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(r52Var2.a.g() < r52Var2.b.g());
                    default:
                        return Boolean.valueOf(r52Var2.a.g() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.ns1
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.ns1
    public final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final Object d(i31 i31Var, od0 od0Var, hv hvVar) {
        return this.a.d(i31Var, od0Var, hvVar);
    }

    @Override // defpackage.ns1
    public final float e(float f) {
        return this.a.e(f);
    }
}
