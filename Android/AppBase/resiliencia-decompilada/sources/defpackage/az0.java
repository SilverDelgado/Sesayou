package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class az0 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ bz0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ az0(bz0 bz0Var, byte b) {
        super(0);
        this.g = b;
        this.h = bz0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        bz0 bz0Var = this.h;
        switch (b) {
            case 0:
                hr0 hr0Var = bz0Var.k;
                hr0Var.i = 0;
                f31 f31VarY = hr0Var.a.y();
                Object[] objArr = f31VarY.f;
                int i = f31VarY.h;
                for (int i2 = 0; i2 < i; i2++) {
                    bz0 bz0Var2 = ((dr0) objArr[i2]).K.p;
                    bz0Var2.m = bz0Var2.n;
                    bz0Var2.n = Integer.MAX_VALUE;
                    bz0Var2.y = false;
                    if (bz0Var2.q == br0.g) {
                        bz0Var2.q = br0.h;
                    }
                }
                dr0 dr0Var = hr0Var.a;
                dr0 dr0Var2 = hr0Var.a;
                f31 f31VarY2 = dr0Var.y();
                Object[] objArr2 = f31VarY2.f;
                int i3 = f31VarY2.h;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((dr0) objArr2[i4]).K.p.C.d = false;
                }
                if (bz0Var.o().p) {
                    o21 o21Var = (o21) dr0Var2.n();
                    int i5 = ((f31) o21Var.g).h;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ((s61) ((dr0) o21Var.get(i6)).J.e).p = true;
                    }
                }
                bz0Var.o().z0().b();
                if (bz0Var.o().p) {
                    o21 o21Var2 = (o21) dr0Var2.n();
                    int i7 = ((f31) o21Var2.g).h;
                    for (int i8 = 0; i8 < i7; i8++) {
                        ((s61) ((dr0) o21Var2.get(i8)).J.e).p = false;
                    }
                }
                f31 f31VarY3 = dr0Var2.y();
                Object[] objArr3 = f31VarY3.f;
                int i9 = f31VarY3.h;
                for (int i10 = 0; i10 < i9; i10++) {
                    dr0 dr0Var3 = (dr0) objArr3[i10];
                    hr0 hr0Var2 = dr0Var3.K;
                    if (hr0Var2.p.m != dr0Var3.v()) {
                        dr0Var2.O();
                        dr0Var2.C();
                        if (dr0Var3.v() == Integer.MAX_VALUE) {
                            if (hr0Var2.c || sm.w(dr0Var3)) {
                                ux0 ux0Var = hr0Var2.q;
                                ux0Var.getClass();
                                ux0Var.s0(false);
                            }
                            hr0Var2.p.t0();
                        }
                    }
                }
                f31 f31VarY4 = dr0Var2.y();
                Object[] objArr4 = f31VarY4.f;
                int i11 = f31VarY4.h;
                for (int i12 = 0; i12 < i11; i12++) {
                    er0 er0Var = ((dr0) objArr4[i12]).K.p.C;
                    er0Var.e = er0Var.d;
                }
                break;
            case 1:
                bz0Var.k.a().e(bz0Var.G);
                break;
            default:
                hr0 hr0Var3 = bz0Var.k;
                s61 s61Var = hr0Var3.a().v;
                of1 placementScope = s61Var != null ? s61Var.q : ((b5) gr0.a(hr0Var3.a)).getPlacementScope();
                kd0 kd0Var = bz0Var.L;
                if (kd0Var == null) {
                    s61 s61VarA = hr0Var3.a();
                    long j = bz0Var.M;
                    float f = bz0Var.N;
                    placementScope.f(s61VarA);
                    s61VarA.k0(xl0.c(j, s61VarA.j), f, null);
                } else {
                    s61 s61VarA2 = hr0Var3.a();
                    long j2 = bz0Var.M;
                    float f2 = bz0Var.N;
                    placementScope.f(s61VarA2);
                    s61VarA2.k0(xl0.c(j2, s61VarA2.j), f2, kd0Var);
                }
                break;
        }
        return nc2Var;
    }
}
