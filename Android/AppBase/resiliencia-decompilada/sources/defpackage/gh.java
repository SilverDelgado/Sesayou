package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh {
    static {
        tm0.a(40.0f, 40.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final String str, final kd0 kd0Var, final p01 p01Var, final boolean z, final k72 k72Var, final vp0 vp0Var, final up0 up0Var, final boolean z2, final int i, final int i2, final cg2 cg2Var, kd0 kd0Var2, final f21 f21Var, final xy1 xy1Var, final uq uqVar, he0 he0Var, final int i3) {
        final kd0 kd0Var3;
        int i4;
        kd0 kd0Var4;
        Object obj;
        he0Var.X(2026950908);
        int i5 = i3 | (he0Var.f(str) ? 4 : 2) | (he0Var.h(kd0Var) ? 32 : 16) | (he0Var.f(p01Var) ? 256 : 128) | (he0Var.g(z) ? 2048 : 1024) | (he0Var.g(false) ? 16384 : 8192) | (he0Var.f(k72Var) ? 131072 : 65536) | (he0Var.f(vp0Var) ? 1048576 : 524288) | (he0Var.f(up0Var) ? 8388608 : 4194304) | (he0Var.g(z2) ? 67108864 : 33554432) | (he0Var.d(i) ? 536870912 : 268435456);
        int i6 = 196608 | (he0Var.d(i2) ? 4 : 2) | (he0Var.f(cg2Var) ? 32 : 16) | 384 | (he0Var.f(f21Var) ? 2048 : 1024) | (he0Var.f(xy1Var) ? 16384 : 8192);
        if (he0Var.O(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 74899) == 74898) ? false : true)) {
            he0Var.T();
            int i7 = i3 & 1;
            Object obj2 = fs.a;
            if (i7 == 0 || he0Var.y()) {
                i4 = 1;
                Object objL = he0Var.L();
                Object obj3 = objL;
                if (objL == obj2) {
                    Object q2Var = new q2((byte) 3);
                    he0Var.g0(q2Var);
                    obj3 = q2Var;
                }
                kd0Var4 = (kd0) obj3;
            } else {
                he0Var.R();
                kd0Var4 = kd0Var2;
                i4 = 1;
            }
            he0Var.q();
            Object objL2 = he0Var.L();
            if (objL2 == obj2) {
                Object objM = u71.m(new i62(str, 0L, 6));
                he0Var.g0(objM);
                obj = objM;
            } else {
                obj = objL2;
            }
            d31 d31Var = (d31) obj;
            i62 i62Var = (i62) d31Var.getValue();
            i62 i62Var2 = new i62(new xb(str), i62Var.b, i62Var.c);
            boolean zF = he0Var.f(i62Var2);
            Object objL3 = he0Var.L();
            Object obj4 = objL3;
            if (zF || objL3 == obj2) {
                Object k9Var = new k9(i62Var2, d31Var, (byte) 3);
                he0Var.g0(k9Var);
                obj4 = k9Var;
            }
            qk.j((zc0) obj4, he0Var);
            int i8 = (i5 & 14) == 4 ? i4 : 0;
            Object objL4 = he0Var.L();
            Object obj5 = objL4;
            if (i8 != 0 || objL4 == obj2) {
                Object objM2 = u71.m(str);
                he0Var.g0(objM2);
                obj5 = objM2;
            }
            Object obj6 = (d31) obj5;
            vp0Var.getClass();
            wi0 wi0Var = new wi0(z2, 0, i4, i4, i4, ow0.h);
            boolean z3 = !z2;
            int i9 = z2 ? i4 : i2;
            int i10 = z2 ? i4 : i;
            int i11 = (he0Var.f(obj6) ? 1 : 0) | ((i5 & 112) == 32 ? i4 : 0);
            Object objL5 = he0Var.L();
            Object obj7 = objL5;
            if (i11 != 0 || objL5 == obj2) {
                Object iaVar = new ia(kd0Var, d31Var, obj6, (byte) 1);
                he0Var.g0(iaVar);
                obj7 = iaVar;
            }
            int i12 = i6 << 9;
            kd0 kd0Var5 = kd0Var4;
            np0.c(i62Var2, (kd0) obj7, p01Var, k72Var, cg2Var, kd0Var5, f21Var, xy1Var, z3, i10, i9, wi0Var, up0Var, z, uqVar, he0Var, (i5 & 896) | ((i5 >> 6) & 7168) | (i12 & 57344) | 196608 | (3670016 & i12) | (i12 & 29360128), (i5 & 57344) | ((i5 >> 15) & 896) | (i5 & 7168) | 196608);
            kd0Var3 = kd0Var5;
        } else {
            he0Var.R();
            kd0Var3 = kd0Var2;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(str, kd0Var, p01Var, z, k72Var, vp0Var, up0Var, z2, i, i2, cg2Var, kd0Var3, f21Var, xy1Var, uqVar, i3) { // from class: fh
                public final /* synthetic */ String f;
                public final /* synthetic */ kd0 g;
                public final /* synthetic */ p01 h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ k72 j;
                public final /* synthetic */ vp0 k;
                public final /* synthetic */ up0 l;
                public final /* synthetic */ boolean m;
                public final /* synthetic */ int n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ cg2 p;
                public final /* synthetic */ kd0 q;
                public final /* synthetic */ f21 r;
                public final /* synthetic */ xy1 s;
                public final /* synthetic */ uq t;

                @Override // defpackage.od0
                public final Object g(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int iV = ib1.v(1);
                    String str2 = this.f;
                    kd0 kd0Var6 = this.g;
                    p01 p01Var2 = this.h;
                    boolean z4 = this.i;
                    k72 k72Var2 = this.j;
                    vp0 vp0Var2 = this.k;
                    up0 up0Var2 = this.l;
                    boolean z5 = this.m;
                    int i13 = this.n;
                    boolean z6 = this.o;
                    cg2 cg2Var2 = this.p;
                    kd0 kd0Var7 = this.q;
                    f21 f21Var2 = this.r;
                    xy1 xy1Var2 = this.s;
                    uq uqVar2 = this.t;
                    gh.a(str2, kd0Var6, p01Var2, z4, k72Var2, vp0Var2, up0Var2, z5, i13, z6 ? 1 : 0, cg2Var2, kd0Var7, f21Var2, xy1Var2, uqVar2, (he0) obj8, iV);
                    return nc2.a;
                }
            };
        }
    }
}
