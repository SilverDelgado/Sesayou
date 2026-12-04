package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re implements od0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ re(byte b) {
        this.f = b;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0145 A[LOOP:1: B:27:0x00fe->B:40:0x0145, LOOP_END] */
    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        np npVar;
        LinkedHashMap linkedHashMap;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Bundle bundleM = null;
        switch (b) {
            case 0:
                return Integer.valueOf(Math.round((1.0f + (((mq0) obj2) == mq0.f ? -1.0f : 1.0f)) * (((Integer) obj).intValue() / 2.0f)));
            case 1:
                String str = (String) obj;
                gw gwVar = (gw) obj2;
                str.getClass();
                gwVar.getClass();
                if (str.length() == 0) {
                    return gwVar.toString();
                }
                return str + ", " + gwVar;
            case 2:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t62.b("Mis elementos", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 6, 262142);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            case 3:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    t62.b("Usuario", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var2, 6, 262142);
                } else {
                    he0Var2.R();
                }
                return nc2Var;
            case 4:
                he0 he0Var3 = (he0) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (he0Var3.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    t62.b("Contraseña", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var3, 6, 262142);
                } else {
                    he0Var3.R();
                }
                return nc2Var;
            case 5:
                iw iwVar = (iw) obj;
                gw gwVar2 = (gw) obj2;
                iwVar.getClass();
                gwVar2.getClass();
                iw iwVarF = iwVar.F(gwVar2.getKey());
                r50 r50Var = r50.f;
                if (iwVarF == r50Var) {
                    return gwVar2;
                }
                o3 o3Var = o3.F;
                kw kwVar = (kw) iwVarF.u(o3Var);
                if (kwVar == null) {
                    npVar = new np(gwVar2, iwVarF);
                } else {
                    iw iwVarF2 = iwVarF.F(o3Var);
                    if (iwVarF2 == r50Var) {
                        return new np(kwVar, gwVar2);
                    }
                    npVar = new np(kwVar, new np(gwVar2, iwVarF2));
                }
                return npVar;
            case 6:
                return ((iw) obj).q((gw) obj2);
            case 7:
                return ((iw) obj).q((gw) obj2);
            case EstadoUi.Error.$stable /* 8 */:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 9:
                ((Integer) obj2).getClass();
                return d60.a(qk.S(1.0f, 1600.0f, null, 4));
            case 10:
                ((Integer) obj2).getClass();
                va2 va2Var = d60.a;
                return new d70(new s92((h70) null, new gr1(0.7f, g92.b, qk.S(0.0f, 400.0f, null, 5)), (LinkedHashMap) null, 119));
            case 11:
                return Boolean.valueOf(sm.d(obj, obj2));
            case 12:
                mt0 mt0Var = (mt0) obj2;
                return d91.D(Integer.valueOf(((gd1) mt0Var.e.b).g()), Integer.valueOf(((gd1) mt0Var.e.c).g()));
            case 13:
                Map mapD = ((pt0) obj2).d();
                if (mapD.isEmpty()) {
                    return null;
                }
                return mapD;
            case 14:
                t41 t41Var = (t41) obj2;
                e41 e41Var = t41Var.b;
                LinkedHashMap linkedHashMap2 = e41Var.m;
                ze<w31> zeVar = e41Var.f;
                LinkedHashMap linkedHashMap3 = e41Var.l;
                ArrayList arrayList = new ArrayList();
                Bundle bundleM2 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                Bundle bundle = e41Var.d;
                if (bundle != null && bundle.containsKey("android-support-nav:controller:navigatorState:names")) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names");
                    if (stringArrayList == null) {
                        oa1.p("android-support-nav:controller:navigatorState:names");
                        throw null;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str2 = stringArrayList.get(i);
                        i++;
                        String str3 = str2;
                        str3.getClass();
                        if (bundle.containsKey(str3)) {
                            Bundle bundle2 = bundle.getBundle(str3);
                            if (bundle2 == null) {
                                oa1.p(str3);
                                throw null;
                            }
                            arrayList.add(str3);
                            bundleM2.putBundle(str3, bundle2);
                        }
                    }
                }
                for (Map.Entry entry : qy0.L(e41Var.s.a).entrySet()) {
                    ((v51) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                    ra1.m(bundleM2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleM.putBundle("android-support-nav:controller:navigatorState", bundleM2);
                }
                if (zeVar.isEmpty()) {
                    linkedHashMap = linkedHashMap2;
                    if (e41Var.e != null) {
                        if (bundleM == null) {
                            bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        }
                        Bundle[] bundleArr = e41Var.e;
                        bundleArr.getClass();
                        List listO0 = kf.o0(bundleArr);
                        bundleM.putParcelableArrayList("android-support-nav:controller:backStack", listO0 instanceof ArrayList ? (ArrayList) listO0 : new ArrayList<>(listO0));
                    }
                } else {
                    if (bundleM == null) {
                        bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (w31 w31Var : zeVar) {
                        w31Var.getClass();
                        int i2 = w31Var.g.g.b;
                        String str4 = w31Var.k;
                        Bundle bundleA = w31Var.a();
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        Bundle bundleM3 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        w31Var.m.q(bundleM3);
                        Bundle bundleM4 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        bundleM4.putString("nav-entry-state:id", str4);
                        bundleM4.putInt("nav-entry-state:destination-id", i2);
                        if (bundleA == null) {
                            bundleA = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        }
                        bundleM4.putBundle("nav-entry-state:args", bundleA);
                        bundleM4.putBundle("nav-entry-state:saved-state", bundleM3);
                        arrayList2.add(bundleM4);
                        linkedHashMap2 = linkedHashMap4;
                    }
                    linkedHashMap = linkedHashMap2;
                    bundleM.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap3.isEmpty()) {
                    if (bundleM == null) {
                        bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap3.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = 0;
                    for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                        int iIntValue4 = ((Number) entry2.getKey()).intValue();
                        String str5 = (String) entry2.getValue();
                        int i4 = i3 + 1;
                        iArr[i3] = iIntValue4;
                        if (str5 == null) {
                            str5 = "";
                        }
                        arrayList3.add(str5);
                        i3 = i4;
                    }
                    bundleM.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    ra1.m(bundleM, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundleM == null) {
                        bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str6 = (String) entry3.getKey();
                        ze zeVar2 = (ze) entry3.getValue();
                        arrayList4.add(str6);
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                        Iterator it = zeVar2.iterator();
                        while (it.hasNext()) {
                            s7 s7Var = ((z31) it.next()).a;
                            Bundle bundleM5 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                            bundleM5.putString("nav-entry-state:id", (String) s7Var.c);
                            bundleM5.putInt("nav-entry-state:destination-id", s7Var.b);
                            Bundle bundleM6 = (Bundle) s7Var.d;
                            if (bundleM6 == null) {
                                bundleM6 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                            }
                            bundleM5.putBundle("nav-entry-state:args", bundleM6);
                            bundleM5.putBundle("nav-entry-state:saved-state", (Bundle) s7Var.e);
                            arrayList5.add(bundleM5);
                        }
                        bundleM.putParcelableArrayList("android-support-nav:controller:backStackStates:" + str6, arrayList5);
                    }
                    ra1.m(bundleM, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (t41Var.e) {
                    if (bundleM == null) {
                        bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                    }
                    bundleM.putBoolean("android-support-nav:controller:deepLinkHandled", t41Var.e);
                }
                return bundleM;
            case ab1.f /* 15 */:
                return Integer.valueOf(((xy0) obj).e0(((Integer) obj2).intValue()));
            case 16:
                return Integer.valueOf(((xy0) obj).a0(((Integer) obj2).intValue()));
            case 17:
                return Integer.valueOf(((xy0) obj).f(((Integer) obj2).intValue()));
            case 18:
                return Integer.valueOf(((xy0) obj).U(((Integer) obj2).intValue()));
            case 19:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 20:
                zp1 zp1Var = (zp1) obj2;
                Map map = zp1Var.f;
                x21 x21Var = zp1Var.g;
                Object[] objArr = x21Var.b;
                Object[] objArr2 = x21Var.c;
                long[] jArr = x21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    Object obj3 = objArr[i8];
                                    Map mapD2 = ((aq1) objArr2[i8]).d();
                                    if (mapD2.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapD2);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i6 == 8) {
                                if (i5 != length) {
                                    i5++;
                                }
                            }
                        } else if (i5 != length) {
                            i5++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 21:
                return obj2;
            case 22:
                xb xbVar = (xb) obj2;
                return d91.j(xbVar.g, wq1.a(xbVar.f, wq1.a, (xp1) obj));
            case 23:
                return Integer.valueOf(((r42) obj2).a);
            case 24:
                l62 l62Var = (l62) obj2;
                return d91.j(Float.valueOf(l62Var.a), Float.valueOf(l62Var.b));
            case 25:
                xp1 xp1Var = (xp1) obj;
                m62 m62Var = (m62) obj2;
                n72 n72Var = new n72(m62Var.a);
                vq1 vq1Var = wq1.v;
                return d91.j(wq1.a(n72Var, vq1Var, xp1Var), wq1.a(new n72(m62Var.b), vq1Var, xp1Var));
            case 26:
                return Integer.valueOf(((ya0) obj2).f);
            case 27:
                mv0 mv0Var = (mv0) obj2;
                return d91.j(mv0Var.a, wq1.a(mv0Var.b, wq1.i, (xp1) obj));
            case 28:
                return Float.valueOf(((yg) obj2).a);
            default:
                xp1 xp1Var2 = (xp1) obj;
                List list = (List) obj2;
                ArrayList arrayList6 = new ArrayList(list.size());
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    arrayList6.add(wq1.a((wb) list.get(i9), wq1.b, xp1Var2));
                }
                return arrayList6;
        }
    }
}
