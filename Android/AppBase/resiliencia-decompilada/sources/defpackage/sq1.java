package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sq1 implements kd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ sq1(byte b) {
        this.f = b;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        vo voVar;
        wb wbVar;
        vo voVar2;
        vo voVar3;
        int i = 0;
        n50Var = null;
        n50 n50Var = null;
        gw1Var = null;
        gw1 gw1Var = null;
        b72Var = null;
        b72 b72Var = null;
        lv0Var = null;
        lv0 lv0Var = null;
        mv0Var = null;
        mv0 mv0Var = null;
        ad2Var = null;
        ad2 ad2Var = null;
        he2Var = null;
        he2 he2Var = null;
        cz1Var = null;
        cz1 cz1Var = null;
        tc1Var = null;
        tc1 tc1Var = null;
        z62Var = null;
        z62 z62Var = null;
        z62Var = null;
        z62 z62Var2 = null;
        switch (this.f) {
            case 0:
                obj.getClass();
                List list = (List) obj;
                return new l62(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
            case 1:
                obj.getClass();
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                o72[] o72VarArr = n72.b;
                kd0 kd0Var = wq1.v.g;
                Boolean bool = Boolean.FALSE;
                sm.d(obj2, bool);
                n72 n72Var = obj2 != null ? (n72) kd0Var.k(obj2) : null;
                n72Var.getClass();
                long j = n72Var.a;
                Object obj3 = list2.get(1);
                sm.d(obj3, bool);
                n72 n72Var2 = obj3 != null ? (n72) kd0Var.k(obj3) : null;
                n72Var2.getClass();
                return new m62(j, n72Var2.a);
            case 2:
                obj.getClass();
                return new ya0(((Integer) obj).intValue());
            case 3:
                obj.getClass();
                return new yg(((Float) obj).floatValue());
            case 4:
                obj.getClass();
                List list3 = (List) obj;
                Object obj4 = list3.get(0);
                Integer num = obj4 != null ? (Integer) obj4 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj5 = list3.get(1);
                Integer num2 = obj5 != null ? (Integer) obj5 : null;
                num2.getClass();
                return new d72(qa1.c(iIntValue, num2.intValue()));
            case 5:
                obj.getClass();
                List list4 = (List) obj;
                Object obj6 = list4.get(0);
                int i2 = vo.h;
                Boolean bool2 = Boolean.FALSE;
                sm.d(obj6, bool2);
                if (obj6 != null) {
                    voVar = sm.d(obj6, Boolean.FALSE) ? new vo(vo.g) : new vo(to1.b(((Integer) obj6).intValue()));
                } else {
                    voVar = null;
                }
                voVar.getClass();
                long j2 = voVar.a;
                Object obj7 = list4.get(1);
                vq1 vq1Var = wq1.x;
                sm.d(obj7, bool2);
                x71 x71Var = obj7 != null ? (x71) vq1Var.g.k(obj7) : null;
                x71Var.getClass();
                long j3 = x71Var.a;
                Object obj8 = list4.get(2);
                Float f = obj8 != null ? (Float) obj8 : null;
                f.getClass();
                return new gw1(f.floatValue(), j2, j3);
            case 6:
                obj.getClass();
                return new u32(((Integer) obj).intValue());
            case 7:
                obj.getClass();
                List list5 = (List) obj;
                Object obj9 = list5.get(0);
                String str = obj9 != null ? (String) obj9 : null;
                str.getClass();
                Object obj10 = list5.get(1);
                c81 c81Var = wq1.i;
                if (!sm.d(obj10, Boolean.FALSE) && obj10 != null) {
                    z62Var2 = (z62) ((kd0) c81Var.h).k(obj10);
                }
                return new mv0(str, z62Var2);
            case EstadoUi.Error.$stable /* 8 */:
                obj.getClass();
                return new u42(((Integer) obj).intValue());
            case 9:
                obj.getClass();
                return new li0(((Integer) obj).intValue());
            case 10:
                obj.getClass();
                List list6 = (List) obj;
                ArrayList arrayList = new ArrayList(list6.size());
                int size = list6.size();
                while (i < size) {
                    Object obj11 = list6.get(i);
                    wb wbVar2 = (sm.d(obj11, Boolean.FALSE) || obj11 == null) ? null : (wb) ((kd0) wq1.b.h).k(obj11);
                    wbVar2.getClass();
                    arrayList.add(wbVar2);
                    i++;
                }
                return arrayList;
            case 11:
                obj.getClass();
                return new wa0(((Integer) obj).intValue());
            case 12:
                obj.getClass();
                return new xa0(((Integer) obj).intValue());
            case 13:
                Boolean bool3 = Boolean.FALSE;
                if (sm.d(obj, bool3)) {
                    return new n72(n72.c);
                }
                obj.getClass();
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                Float f2 = obj12 != null ? (Float) obj12 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj13 = list7.get(1);
                vq1 vq1Var2 = wq1.w;
                sm.d(obj13, bool3);
                o72 o72Var = obj13 != null ? (o72) vq1Var2.g.k(obj13) : null;
                o72Var.getClass();
                return new n72(za1.G(fFloatValue, o72Var.a));
            case 14:
                if (sm.d(obj, 0)) {
                    return new o72(8589934592L);
                }
                return sm.d(obj, 1) ? new o72(4294967296L) : new o72(0L);
            case ab1.f /* 15 */:
                if (sm.d(obj, Boolean.FALSE)) {
                    return new x71(9205357640488583168L);
                }
                obj.getClass();
                List list8 = (List) obj;
                Object obj14 = list8.get(0);
                Float f3 = obj14 != null ? (Float) obj14 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj15 = list8.get(1);
                Float f4 = obj15 != null ? (Float) obj15 : null;
                f4.getClass();
                return new x71((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
            case 16:
                obj.getClass();
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i < size2) {
                    Object obj16 = list9.get(i);
                    nw0 nw0Var = (sm.d(obj16, Boolean.FALSE) || obj16 == null) ? null : (nw0) ((kd0) wq1.z.h).k(obj16);
                    nw0Var.getClass();
                    arrayList2.add(nw0Var);
                    i++;
                }
                return new ow0(arrayList2);
            case 17:
                obj.getClass();
                String str2 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str2);
                if (sm.d(localeForLanguageTag.toLanguageTag(), "und")) {
                    System.err.println("The language tag " + str2 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new nw0(localeForLanguageTag);
            case 18:
                obj.getClass();
                List list10 = (List) obj;
                Object obj17 = list10.get(0);
                String str3 = obj17 != null ? (String) obj17 : null;
                str3.getClass();
                Object obj18 = list10.get(1);
                c81 c81Var2 = wq1.i;
                if (!sm.d(obj18, Boolean.FALSE) && obj18 != null) {
                    z62Var = (z62) ((kd0) c81Var2.h).k(obj18);
                }
                return new lv0(str3, z62Var);
            case 19:
                obj.getClass();
                List list11 = (List) obj;
                Object obj19 = list11.get(0);
                float f5 = cv0.b;
                vq1 vq1Var3 = wq1.B;
                Boolean bool4 = Boolean.FALSE;
                sm.d(obj19, bool4);
                cv0 cv0Var = obj19 != null ? (cv0) vq1Var3.g.k(obj19) : null;
                cv0Var.getClass();
                float f6 = cv0Var.a;
                Object obj20 = list11.get(1);
                vq1 vq1Var4 = wq1.C;
                sm.d(obj20, bool4);
                ev0 ev0Var = obj20 != null ? (ev0) vq1Var4.g.k(obj20) : null;
                ev0Var.getClass();
                int i3 = ev0Var.a;
                Object obj21 = list11.get(2);
                vq1 vq1Var5 = wq1.D;
                sm.d(obj21, bool4);
                dv0 dv0Var = obj21 != null ? (dv0) vq1Var5.g.k(obj21) : null;
                dv0Var.getClass();
                return new fv0(f6, i3, dv0Var.a);
            case 20:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                cv0.a(fFloatValue3);
                return new cv0(fFloatValue3);
            case 21:
                obj.getClass();
                return new ev0(((Integer) obj).intValue());
            case 22:
                obj.getClass();
                List list12 = (List) obj;
                Object obj22 = list12.get(0);
                zb zbVar = obj22 != null ? (zb) obj22 : null;
                zbVar.getClass();
                Object obj23 = list12.get(2);
                Integer num3 = obj23 != null ? (Integer) obj23 : null;
                num3.getClass();
                int iIntValue2 = num3.intValue();
                Object obj24 = list12.get(3);
                Integer num4 = obj24 != null ? (Integer) obj24 : null;
                num4.getClass();
                int iIntValue3 = num4.intValue();
                Object obj25 = list12.get(4);
                String str4 = obj25 != null ? (String) obj25 : null;
                str4.getClass();
                switch (zbVar.ordinal()) {
                    case 0:
                        Object obj26 = list12.get(1);
                        c81 c81Var3 = wq1.g;
                        if (!sm.d(obj26, Boolean.FALSE) && obj26 != null) {
                            tc1Var = (tc1) ((kd0) c81Var3.h).k(obj26);
                        }
                        tc1Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, tc1Var, str4);
                        break;
                    case 1:
                        Object obj27 = list12.get(1);
                        c81 c81Var4 = wq1.h;
                        if (!sm.d(obj27, Boolean.FALSE) && obj27 != null) {
                            cz1Var = (cz1) ((kd0) c81Var4.h).k(obj27);
                        }
                        cz1Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, cz1Var, str4);
                        break;
                    case 2:
                        Object obj28 = list12.get(1);
                        c81 c81Var5 = wq1.c;
                        if (!sm.d(obj28, Boolean.FALSE) && obj28 != null) {
                            he2Var = (he2) ((kd0) c81Var5.h).k(obj28);
                        }
                        he2Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, he2Var, str4);
                        break;
                    case 3:
                        Object obj29 = list12.get(1);
                        c81 c81Var6 = wq1.d;
                        if (!sm.d(obj29, Boolean.FALSE) && obj29 != null) {
                            ad2Var = (ad2) ((kd0) c81Var6.h).k(obj29);
                        }
                        ad2Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, ad2Var, str4);
                        break;
                    case 4:
                        Object obj30 = list12.get(1);
                        c81 c81Var7 = wq1.e;
                        if (!sm.d(obj30, Boolean.FALSE) && obj30 != null) {
                            mv0Var = (mv0) ((kd0) c81Var7.h).k(obj30);
                        }
                        mv0Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, mv0Var, str4);
                        break;
                    case 5:
                        Object obj31 = list12.get(1);
                        c81 c81Var8 = wq1.f;
                        if (!sm.d(obj31, Boolean.FALSE) && obj31 != null) {
                            lv0Var = (lv0) ((kd0) c81Var8.h).k(obj31);
                        }
                        lv0Var.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, lv0Var, str4);
                        break;
                    case 6:
                        Object obj32 = list12.get(1);
                        String str5 = obj32 != null ? (String) obj32 : null;
                        str5.getClass();
                        wbVar = new wb(iIntValue2, iIntValue3, new m02(str5), str4);
                        break;
                    default:
                        dk.n();
                        return null;
                }
                return wbVar;
            case 23:
                obj.getClass();
                return new dv0(((Integer) obj).intValue());
            case 24:
                String str6 = obj != null ? (String) obj : null;
                str6.getClass();
                return new he2(str6);
            case 25:
                String str7 = obj != null ? (String) obj : null;
                str7.getClass();
                return new ad2(str7);
            case 26:
                obj.getClass();
                List list13 = (List) obj;
                Object obj33 = list13.get(0);
                vq1 vq1Var6 = wq1.q;
                Boolean bool5 = Boolean.FALSE;
                sm.d(obj33, bool5);
                u32 u32Var = obj33 != null ? (u32) vq1Var6.g.k(obj33) : null;
                u32Var.getClass();
                int i4 = u32Var.a;
                Object obj34 = list13.get(1);
                vq1 vq1Var7 = wq1.r;
                sm.d(obj34, bool5);
                u42 u42Var = obj34 != null ? (u42) vq1Var7.g.k(obj34) : null;
                u42Var.getClass();
                int i5 = u42Var.a;
                Object obj35 = list13.get(2);
                o72[] o72VarArr2 = n72.b;
                vq1 vq1Var8 = wq1.v;
                sm.d(obj35, bool5);
                n72 n72Var3 = obj35 != null ? (n72) vq1Var8.g.k(obj35) : null;
                n72Var3.getClass();
                long j4 = n72Var3.a;
                Object obj36 = list13.get(3);
                m62 m62Var = m62.c;
                m62 m62Var2 = (sm.d(obj36, bool5) || obj36 == null) ? null : (m62) ((kd0) wq1.l.h).k(obj36);
                Object obj37 = list13.get(4);
                fg1 fg1Var = (sm.d(obj37, bool5) || obj37 == null) ? null : (fg1) ((kd0) to1.g.h).k(obj37);
                Object obj38 = list13.get(5);
                fv0 fv0Var = fv0.d;
                fv0 fv0Var2 = (sm.d(obj38, bool5) || obj38 == null) ? null : (fv0) ((kd0) wq1.A.h).k(obj38);
                Object obj39 = list13.get(6);
                av0 av0Var = (sm.d(obj39, bool5) || obj39 == null) ? null : (av0) ((kd0) to1.i.h).k(obj39);
                av0Var.getClass();
                int i6 = av0Var.a;
                Object obj40 = list13.get(7);
                vq1 vq1Var9 = wq1.s;
                sm.d(obj40, bool5);
                li0 li0Var = obj40 != null ? (li0) vq1Var9.g.k(obj40) : null;
                li0Var.getClass();
                int i7 = li0Var.a;
                Object obj41 = list13.get(8);
                c81 c81Var9 = to1.j;
                if (!sm.d(obj41, bool5) && obj41 != null) {
                    b72Var = (b72) ((kd0) c81Var9.h).k(obj41);
                }
                return new tc1(i4, i5, j4, m62Var2, fg1Var, fv0Var2, i6, i7, b72Var);
            case 27:
                obj.getClass();
                List list14 = (List) obj;
                Object obj42 = list14.get(0);
                int i8 = vo.h;
                Boolean bool6 = Boolean.FALSE;
                sm.d(obj42, bool6);
                if (obj42 != null) {
                    voVar2 = sm.d(obj42, Boolean.FALSE) ? new vo(vo.g) : new vo(to1.b(((Integer) obj42).intValue()));
                } else {
                    voVar2 = null;
                }
                voVar2.getClass();
                long j5 = voVar2.a;
                Object obj43 = list14.get(1);
                o72[] o72VarArr3 = n72.b;
                kd0 kd0Var2 = wq1.v.g;
                sm.d(obj43, bool6);
                n72 n72Var4 = obj43 != null ? (n72) kd0Var2.k(obj43) : null;
                n72Var4.getClass();
                long j6 = n72Var4.a;
                Object obj44 = list14.get(2);
                ya0 ya0Var = ya0.g;
                ya0 ya0Var2 = (sm.d(obj44, bool6) || obj44 == null) ? null : (ya0) ((kd0) wq1.m.h).k(obj44);
                Object obj45 = list14.get(3);
                wa0 wa0Var = (sm.d(obj45, bool6) || obj45 == null) ? null : (wa0) ((kd0) wq1.t.h).k(obj45);
                Object obj46 = list14.get(4);
                xa0 xa0Var = (sm.d(obj46, bool6) || obj46 == null) ? null : (xa0) ((kd0) wq1.u.h).k(obj46);
                Object obj47 = list14.get(6);
                String str8 = obj47 != null ? (String) obj47 : null;
                Object obj48 = list14.get(7);
                sm.d(obj48, bool6);
                n72 n72Var5 = obj48 != null ? (n72) kd0Var2.k(obj48) : null;
                n72Var5.getClass();
                long j7 = n72Var5.a;
                Object obj49 = list14.get(8);
                yg ygVar = (sm.d(obj49, bool6) || obj49 == null) ? null : (yg) ((kd0) wq1.n.h).k(obj49);
                Object obj50 = list14.get(9);
                l62 l62Var = (sm.d(obj50, bool6) || obj50 == null) ? null : (l62) ((kd0) wq1.k.h).k(obj50);
                Object obj51 = list14.get(10);
                ow0 ow0Var = ow0.h;
                ow0 ow0Var2 = (sm.d(obj51, bool6) || obj51 == null) ? null : (ow0) ((kd0) wq1.y.h).k(obj51);
                Object obj52 = list14.get(11);
                sm.d(obj52, bool6);
                if (obj52 != null) {
                    voVar3 = sm.d(obj52, Boolean.FALSE) ? new vo(vo.g) : new vo(to1.b(((Integer) obj52).intValue()));
                } else {
                    voVar3 = null;
                }
                voVar3.getClass();
                long j8 = voVar3.a;
                Object obj53 = list14.get(12);
                r42 r42Var = (sm.d(obj53, bool6) || obj53 == null) ? null : (r42) ((kd0) wq1.j.h).k(obj53);
                Object obj54 = list14.get(13);
                gw1 gw1Var2 = gw1.d;
                c81 c81Var10 = wq1.o;
                if (!sm.d(obj54, bool6) && obj54 != null) {
                    gw1Var = (gw1) ((kd0) c81Var10.h).k(obj54);
                }
                return new cz1(j5, j6, ya0Var2, wa0Var, xa0Var, (w22) null, str8, j7, ygVar, l62Var, ow0Var2, j8, r42Var, gw1Var, 49184);
            case 28:
                obj.getClass();
                List list15 = (List) obj;
                Object obj55 = list15.get(0);
                Boolean bool7 = obj55 != null ? (Boolean) obj55 : null;
                bool7.getClass();
                boolean zBooleanValue = bool7.booleanValue();
                Object obj56 = list15.get(1);
                c81 c81Var11 = to1.h;
                if (!sm.d(obj56, Boolean.FALSE) && obj56 != null) {
                    n50Var = (n50) ((kd0) c81Var11.h).k(obj56);
                }
                n50Var.getClass();
                return new fg1(n50Var.a, zBooleanValue);
            default:
                obj.getClass();
                return new n50(((Integer) obj).intValue());
        }
    }
}
