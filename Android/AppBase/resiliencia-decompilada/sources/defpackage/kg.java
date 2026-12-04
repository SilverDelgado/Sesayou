package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ kg(he0 he0Var, sm smVar, ox1 ox1Var, m11 m11Var) {
        this.f = (byte) 3;
        this.g = he0Var;
        this.h = smVar;
        this.i = ox1Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        int i;
        pu puVar;
        int i2;
        pu puVar2;
        rl1 rl1Var;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ((lg) obj3).a();
                rf rfVar = (rf) ((mg) obj2).c;
                int i3 = ((wl1) obj).f;
                do {
                    i = rfVar.get();
                } while (!rfVar.compareAndSet(i, ((i >>> 27) & 15) == i3 ? i - 1 : i));
                return nc2Var;
            case 1:
                sj sjVar = (sj) obj3;
                rl1 rl1VarE0 = sj.E0(sjVar, (s61) obj2, (s4) obj);
                if (rl1VarE0 == null) {
                    return null;
                }
                pu puVar3 = sjVar.t;
                if (fm0.a(puVar3.z, 0L)) {
                    nk0.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return rl1VarE0.i(puVar3.H0(rl1VarE0, puVar3.z, 0L) ^ (-9223372034707292160L));
            case 2:
                pu puVar4 = (pu) obj3;
                yc2 yc2Var = (yc2) obj2;
                vj vjVar = (vj) obj;
                lj ljVar = puVar4.x;
                while (true) {
                    f31 f31Var = ljVar.a;
                    int i4 = f31Var.h;
                    boolean zF0 = true;
                    if (i4 == 0) {
                        puVar = puVar4;
                        i2 = 1;
                    } else {
                        if (i4 == 0) {
                            h81.h("MutableVector is empty.");
                            return null;
                        }
                        rl1 rl1Var2 = (rl1) ((mu) f31Var.f[i4 - 1]).a.a();
                        if (rl1Var2 == null) {
                            puVar = puVar4;
                            i2 = 1;
                        } else {
                            puVar = puVar4;
                            i2 = 1;
                            zF0 = pu.F0(puVar, rl1Var2, 0L, 0L, 3);
                        }
                        if (zF0) {
                            f31 f31Var2 = ljVar.a;
                            ((mu) f31Var2.k(f31Var2.h - i2)).b.h(nc2Var);
                            puVar4 = puVar;
                        }
                    }
                }
                if (!puVar.y || (rl1Var = (rl1) puVar.w.a()) == null) {
                    puVar2 = puVar;
                } else {
                    puVar2 = puVar;
                    if (pu.F0(puVar2, rl1Var, 0L, 0L, 3) == i2) {
                        puVar2.y = false;
                    }
                }
                yc2Var.e = puVar2.E0(vjVar, 0L);
                return nc2Var;
            case 3:
                he0 he0Var = (he0) obj3;
                sm smVar = (sm) obj2;
                ox1 ox1Var = (ox1) obj;
                hs hsVar = he0Var.M;
                sm smVar2 = hsVar.b;
                try {
                    hsVar.b = smVar;
                    ox1 ox1Var2 = he0Var.G;
                    int[] iArr = he0Var.o;
                    d21 d21Var = he0Var.v;
                    he0Var.o = null;
                    he0Var.v = null;
                    try {
                        he0Var.G = ox1Var;
                        boolean z = hsVar.e;
                        try {
                            hsVar.e = false;
                            he0Var.C(null, null);
                            hsVar.e = z;
                            he0Var.G = ox1Var2;
                            he0Var.o = iArr;
                            he0Var.v = d21Var;
                            hsVar.b = smVar2;
                            return nc2Var;
                        } catch (Throwable th) {
                            hsVar.e = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        he0Var.G = ox1Var2;
                        he0Var.o = iArr;
                        he0Var.v = d21Var;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    hsVar.b = smVar2;
                    throw th3;
                }
            case 4:
                mt0 mt0Var = (mt0) obj2;
                zs0 zs0Var = (zs0) ((h00) obj3).getValue();
                return new bt0(mt0Var, zs0Var, (vr0) obj, new e7((am0) ((ks0) mt0Var.e.e).getValue(), zs0Var));
            case 5:
                be0 be0Var = (be0) obj3;
                sx1 sx1Var = (sx1) obj2;
                ma1 ma1Var = (ma1) obj;
                if (be0Var != null) {
                    sx1Var.a(sx1Var.c(be0Var) - sx1Var.t);
                }
                List listI = np0.i(sx1Var, null, sx1Var.t, null);
                xr xrVar = (xr) oo.n0(listI);
                Integer num = xrVar != null ? xrVar.b : null;
                List listA = ma1Var.a(num);
                if (num != null && !listA.isEmpty()) {
                    listA = oo.q0(d91.C(new xr(((xr) oo.g0(listA)).a, null, num)), oo.f0(listA));
                }
                return new vr(oo.q0(listI, listA), ma1Var.e());
            default:
                ((od0) obj3).g(p02.W((String) ((d31) obj2).getValue()).toString(), (String) ((d31) obj).getValue());
                return nc2Var;
        }
    }

    public /* synthetic */ kg(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }
}
