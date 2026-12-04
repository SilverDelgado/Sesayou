package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq1 implements od0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ tq1(byte b) {
        this.f = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        zb zbVar;
        Object objA;
        switch (this.f) {
            case 0:
                d72 d72Var = (d72) obj2;
                return d91.j(Integer.valueOf((int) (d72Var.a >> 32)), Integer.valueOf((int) (d72Var.a & 4294967295L)));
            case 1:
                xp1 xp1Var = (xp1) obj;
                gw1 gw1Var = (gw1) obj2;
                return d91.j(wq1.a(new vo(gw1Var.a), wq1.p, xp1Var), wq1.a(new x71(gw1Var.b), wq1.x, xp1Var), Float.valueOf(gw1Var.c));
            case 2:
                return Integer.valueOf(((u32) obj2).a);
            case 3:
                return Integer.valueOf(((u42) obj2).a);
            case 4:
                return Integer.valueOf(((li0) obj2).a);
            case 5:
                return Integer.valueOf(((wa0) obj2).a);
            case 6:
                return Integer.valueOf(((xa0) obj2).a);
            case 7:
                n72 n72Var = (n72) obj2;
                return n72Var != null ? n72.a(n72Var.a, n72.c) : false ? Boolean.FALSE : d91.j(Float.valueOf(n72.c(n72Var.a)), wq1.a(new o72(n72.b(n72Var.a)), wq1.w, (xp1) obj));
            case EstadoUi.Error.$stable /* 8 */:
                lv0 lv0Var = (lv0) obj2;
                return d91.j(lv0Var.a, wq1.a(lv0Var.b, wq1.i, (xp1) obj));
            case 9:
                long j = ((o72) obj2).a;
                if (o72.a(j, 8589934592L)) {
                    return 0;
                }
                if (o72.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 10:
                x71 x71Var = (x71) obj2;
                return x71Var != null ? x71.b(x71Var.a, 9205357640488583168L) : false ? Boolean.FALSE : d91.j(Float.valueOf(Float.intBitsToFloat((int) (x71Var.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (x71Var.a & 4294967295L))));
            case 11:
                xp1 xp1Var2 = (xp1) obj;
                wb wbVar = (wb) obj2;
                Object obj3 = wbVar.a;
                if (obj3 instanceof tc1) {
                    zbVar = zb.f;
                } else if (obj3 instanceof cz1) {
                    zbVar = zb.g;
                } else if (obj3 instanceof he2) {
                    zbVar = zb.h;
                } else if (obj3 instanceof ad2) {
                    zbVar = zb.i;
                } else if (obj3 instanceof mv0) {
                    zbVar = zb.j;
                } else if (obj3 instanceof lv0) {
                    zbVar = zb.k;
                } else {
                    if (!(obj3 instanceof m02)) {
                        throw new UnsupportedOperationException();
                    }
                    zbVar = zb.l;
                }
                switch (zbVar.ordinal()) {
                    case 0:
                        obj3.getClass();
                        objA = wq1.a((tc1) obj3, wq1.g, xp1Var2);
                        break;
                    case 1:
                        obj3.getClass();
                        objA = wq1.a((cz1) obj3, wq1.h, xp1Var2);
                        break;
                    case 2:
                        obj3.getClass();
                        objA = wq1.a((he2) obj3, wq1.c, xp1Var2);
                        break;
                    case 3:
                        obj3.getClass();
                        objA = wq1.a((ad2) obj3, wq1.d, xp1Var2);
                        break;
                    case 4:
                        obj3.getClass();
                        objA = wq1.a((mv0) obj3, wq1.e, xp1Var2);
                        break;
                    case 5:
                        obj3.getClass();
                        objA = wq1.a((lv0) obj3, wq1.f, xp1Var2);
                        break;
                    case 6:
                        obj3.getClass();
                        objA = ((m02) obj3).a;
                        break;
                    default:
                        dk.n();
                        return null;
                }
                return d91.j(zbVar, objA, Integer.valueOf(wbVar.b), Integer.valueOf(wbVar.c), wbVar.d);
            case 12:
                xp1 xp1Var3 = (xp1) obj;
                List list = ((ow0) obj2).f;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(wq1.a((nw0) list.get(i), wq1.z, xp1Var3));
                }
                return arrayList;
            case 13:
                return ((nw0) obj2).a.toLanguageTag();
            case 14:
                xp1 xp1Var4 = (xp1) obj;
                fv0 fv0Var = (fv0) obj2;
                return d91.j(wq1.a(new cv0(fv0Var.a), wq1.B, xp1Var4), wq1.a(new ev0(fv0Var.b), wq1.C, xp1Var4), wq1.a(new dv0(fv0Var.c), wq1.D, xp1Var4));
            case ab1.f /* 15 */:
                return Float.valueOf(((cv0) obj2).a);
            case 16:
                return Integer.valueOf(((ev0) obj2).a);
            case 17:
                return Integer.valueOf(((dv0) obj2).a);
            case 18:
                return ((he2) obj2).a;
            case 19:
                xp1 xp1Var5 = (xp1) obj;
                tc1 tc1Var = (tc1) obj2;
                Object objA2 = wq1.a(new u32(tc1Var.a), wq1.q, xp1Var5);
                Object objA3 = wq1.a(new u42(tc1Var.b), wq1.r, xp1Var5);
                Object objA4 = wq1.a(new n72(tc1Var.c), wq1.v, xp1Var5);
                m62 m62Var = tc1Var.d;
                m62 m62Var2 = m62.c;
                Object objA5 = wq1.a(m62Var, wq1.l, xp1Var5);
                Object objA6 = wq1.a(tc1Var.e, to1.g, xp1Var5);
                fv0 fv0Var2 = tc1Var.f;
                fv0 fv0Var3 = fv0.d;
                return d91.j(objA2, objA3, objA4, objA5, objA6, wq1.a(fv0Var2, wq1.A, xp1Var5), wq1.a(new av0(tc1Var.g), to1.i, xp1Var5), wq1.a(new li0(tc1Var.h), wq1.s, xp1Var5), wq1.a(tc1Var.i, to1.j, xp1Var5));
            case 20:
                return ((ad2) obj2).a;
            case 21:
                xp1 xp1Var6 = (xp1) obj;
                cz1 cz1Var = (cz1) obj2;
                vo voVar = new vo(cz1Var.a.b());
                vq1 vq1Var = wq1.p;
                Object objA7 = wq1.a(voVar, vq1Var, xp1Var6);
                n72 n72Var2 = new n72(cz1Var.b);
                vq1 vq1Var2 = wq1.v;
                Object objA8 = wq1.a(n72Var2, vq1Var2, xp1Var6);
                ya0 ya0Var = cz1Var.c;
                ya0 ya0Var2 = ya0.g;
                Object objA9 = wq1.a(ya0Var, wq1.m, xp1Var6);
                Object objA10 = wq1.a(cz1Var.d, wq1.t, xp1Var6);
                Object objA11 = wq1.a(cz1Var.e, wq1.u, xp1Var6);
                String str = cz1Var.g;
                Object objA12 = wq1.a(new n72(cz1Var.h), vq1Var2, xp1Var6);
                Object objA13 = wq1.a(cz1Var.i, wq1.n, xp1Var6);
                Object objA14 = wq1.a(cz1Var.j, wq1.k, xp1Var6);
                ow0 ow0Var = cz1Var.k;
                ow0 ow0Var2 = ow0.h;
                Object objA15 = wq1.a(ow0Var, wq1.y, xp1Var6);
                Object objA16 = wq1.a(new vo(cz1Var.l), vq1Var, xp1Var6);
                Object objA17 = wq1.a(cz1Var.m, wq1.j, xp1Var6);
                gw1 gw1Var2 = cz1Var.n;
                gw1 gw1Var3 = gw1.d;
                return d91.j(objA7, objA8, objA9, objA10, objA11, -1, str, objA12, objA13, objA14, objA15, objA16, objA17, wq1.a(gw1Var2, wq1.o, xp1Var6));
            case 22:
                xp1 xp1Var7 = (xp1) obj;
                z62 z62Var = (z62) obj2;
                cz1 cz1Var2 = z62Var.a;
                c81 c81Var = wq1.h;
                return d91.j(wq1.a(cz1Var2, c81Var, xp1Var7), wq1.a(z62Var.b, c81Var, xp1Var7), wq1.a(z62Var.c, c81Var, xp1Var7), wq1.a(z62Var.d, c81Var, xp1Var7));
            case 23:
                fg1 fg1Var = (fg1) obj2;
                Boolean boolValueOf = Boolean.valueOf(fg1Var.a);
                c81 c81Var2 = wq1.a;
                return d91.j(boolValueOf, wq1.a(new n50(fg1Var.b), to1.h, (xp1) obj));
            case 24:
                return Integer.valueOf(((n50) obj2).a);
            case 25:
                return Integer.valueOf(((av0) obj2).a);
            case 26:
                b72 b72Var = (b72) obj2;
                return d91.j(wq1.a(new a72(b72Var.a), to1.k, (xp1) obj), Boolean.valueOf(b72Var.b));
            case 27:
                return Integer.valueOf(((a72) obj2).a);
            case 28:
                return Integer.valueOf(((yr1) obj2).a.g());
            default:
                r52 r52Var = (r52) obj2;
                return d91.D(Float.valueOf(r52Var.a.g()), Boolean.valueOf(((ua1) r52Var.f.getValue()) == ua1.f));
        }
    }
}
