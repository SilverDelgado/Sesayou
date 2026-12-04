package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yr1 implements ns1 {
    public static final c81 j = new c81(new tq1(28), new xq1(3), 8);
    public final gd1 a;
    public float f;
    public final h00 h;
    public final h00 i;
    public final gd1 b = new gd1(0);
    public final gd1 c = new gd1(0);
    public final f21 d = new f21();
    public final gd1 e = new gd1(Integer.MAX_VALUE);
    public final wy g = new wy(new q(this, 27));

    public yr1(int i) {
        this.a = new gd1(i);
        final byte b = 0;
        this.h = jy1.b(new zc0(this) { // from class: xr1
            public final /* synthetic */ yr1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b2 = b;
                yr1 yr1Var = this.g;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(yr1Var.a.g() < yr1Var.e.g());
                    default:
                        return Boolean.valueOf(yr1Var.a.g() > 0);
                }
            }
        });
        final byte b2 = 1;
        this.i = jy1.b(new zc0(this) { // from class: xr1
            public final /* synthetic */ yr1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b3 = b2;
                yr1 yr1Var = this.g;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(yr1Var.a.g() < yr1Var.e.g());
                    default:
                        return Boolean.valueOf(yr1Var.a.g() > 0);
                }
            }
        });
    }

    @Override // defpackage.ns1
    public final boolean a() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final boolean b() {
        return this.g.b();
    }

    @Override // defpackage.ns1
    public final boolean c() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final Object d(i31 i31Var, od0 od0Var, hv hvVar) {
        Object objD = this.g.d(i31Var, od0Var, hvVar);
        return objD == sw.f ? objD : nc2.a;
    }

    @Override // defpackage.ns1
    public final float e(float f) {
        return this.g.e(f);
    }
}
