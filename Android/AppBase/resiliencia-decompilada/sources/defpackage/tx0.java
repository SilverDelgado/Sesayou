package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tx0 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ ux0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx0(ux0 ux0Var, byte b) {
        super(0);
        this.g = b;
        this.h = ux0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        qx0 qx0VarP0;
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        ux0 ux0Var = this.h;
        switch (b) {
            case 0:
                hr0 hr0Var = ux0Var.k;
                hr0Var.h = 0;
                f31 f31VarY = hr0Var.a.y();
                Object[] objArr = f31VarY.f;
                int i = f31VarY.h;
                for (int i2 = 0; i2 < i; i2++) {
                    ux0 ux0Var2 = ((dr0) objArr[i2]).K.q;
                    ux0Var2.getClass();
                    ux0Var2.m = ux0Var2.n;
                    ux0Var2.n = Integer.MAX_VALUE;
                    if (ux0Var2.o == br0.g) {
                        ux0Var2.o = br0.h;
                    }
                }
                dr0 dr0Var = hr0Var.a;
                dr0 dr0Var2 = hr0Var.a;
                f31 f31VarY2 = dr0Var.y();
                Object[] objArr2 = f31VarY2.f;
                int i3 = f31VarY2.h;
                for (int i4 = 0; i4 < i3; i4++) {
                    ux0 ux0Var3 = ((dr0) objArr2[i4]).K.q;
                    ux0Var3.getClass();
                    ux0Var3.w.d = false;
                }
                pk0 pk0Var = ux0Var.o().X;
                if (pk0Var != null) {
                    boolean z = pk0Var.p;
                    o21 o21Var = (o21) dr0Var2.n();
                    int i5 = ((f31) o21Var.g).h;
                    for (int i6 = 0; i6 < i5; i6++) {
                        qx0 qx0VarP1 = ((s61) ((dr0) o21Var.get(i6)).J.e).P0();
                        if (qx0VarP1 != null) {
                            qx0VarP1.p = z;
                        }
                    }
                }
                pk0 pk0Var2 = ux0Var.o().X;
                pk0Var2.getClass();
                pk0Var2.z0().b();
                if (ux0Var.o().X != null) {
                    o21 o21Var2 = (o21) dr0Var2.n();
                    int i7 = ((f31) o21Var2.g).h;
                    for (int i8 = 0; i8 < i7; i8++) {
                        qx0 qx0VarP2 = ((s61) ((dr0) o21Var2.get(i8)).J.e).P0();
                        if (qx0VarP2 != null) {
                            qx0VarP2.p = false;
                        }
                    }
                }
                f31 f31VarY3 = dr0Var2.y();
                Object[] objArr3 = f31VarY3.f;
                int i9 = f31VarY3.h;
                for (int i10 = 0; i10 < i9; i10++) {
                    ux0 ux0Var4 = ((dr0) objArr3[i10]).K.q;
                    ux0Var4.getClass();
                    int i11 = ux0Var4.m;
                    int i12 = ux0Var4.n;
                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                        ux0Var4.s0(true);
                    }
                }
                f31 f31VarY4 = dr0Var2.y();
                Object[] objArr4 = f31VarY4.f;
                int i13 = f31VarY4.h;
                for (int i14 = 0; i14 < i13; i14++) {
                    ux0 ux0Var5 = ((dr0) objArr4[i14]).K.q;
                    ux0Var5.getClass();
                    er0 er0Var = ux0Var5.w;
                    er0Var.e = er0Var.d;
                }
                break;
            case 1:
                hr0 hr0Var2 = ux0Var.k;
                of1 placementScope = null;
                if (sm.w(hr0Var2.a) || hr0Var2.c) {
                    s61 s61Var = hr0Var2.a().v;
                    if (s61Var != null) {
                        placementScope = s61Var.q;
                    }
                } else {
                    s61 s61Var2 = hr0Var2.a().v;
                    if (s61Var2 != null && (qx0VarP0 = s61Var2.P0()) != null) {
                        placementScope = qx0VarP0.q;
                    }
                }
                if (placementScope == null) {
                    placementScope = ((b5) gr0.a(hr0Var2.a)).getPlacementScope();
                }
                qx0 qx0VarP3 = hr0Var2.a().P0();
                qx0VarP3.getClass();
                of1.i(placementScope, qx0VarP3, ux0Var.t);
                break;
            default:
                qx0 qx0VarP4 = ux0Var.k.a().P0();
                qx0VarP4.getClass();
                qx0VarP4.e(ux0Var.D);
                break;
        }
        return nc2Var;
    }
}
