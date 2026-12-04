package defpackage;

import android.graphics.Path;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ra1 {
    public static final void a(final long j, final k72 k72Var, final uq uqVar, he0 he0Var, final int i) {
        int i2;
        he0Var.X(-684938728);
        if ((i & 6) == 0) {
            i2 = (he0Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.f(k72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(uqVar) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            k40 k40Var = t62.a;
            wi2.d(new sc[]{ku.a.a(new vo(j)), k40Var.a(((k72) he0Var.j(k40Var)).d(k72Var))}, uqVar, he0Var, ((i2 >> 3) & 112) | 8);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: bk1
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ra1.a(j, k72Var, uqVar, (he0) obj, ib1.v(i | 1));
                    return nc2.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[LOOP:0: B:21:0x0050->B:25:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.s22 r6, defpackage.vg r7) {
        /*
            boolean r0 = r7 instanceof defpackage.go1
            if (r0 == 0) goto L13
            r0 = r7
            go1 r0 = (defpackage.go1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            go1 r0 = new go1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.j
            int r1 = r0.k
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            s22 r6 = r0.i
            defpackage.oa1.s(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.oa1.s(r7)
        L31:
            r0.i = r6
            r0.k = r2
            yg1 r7 = defpackage.yg1.g
            java.lang.Object r7 = r6.a(r7, r0)
            sw r1 = defpackage.sw.f
            if (r7 != r1) goto L40
            return r1
        L40:
            xg1 r7 = (defpackage.xg1) r7
            int r1 = r7.d
            java.util.List r7 = r7.a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            int r1 = r7.size()
            r3 = 0
            r4 = r3
        L50:
            if (r4 >= r1) goto L62
            java.lang.Object r5 = r7.get(r4)
            eh1 r5 = (defpackage.eh1) r5
            boolean r5 = defpackage.za1.g(r5)
            if (r5 != 0) goto L5f
            goto L31
        L5f:
            int r4 = r4 + 1
            goto L50
        L62:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra1.b(s22, vg):java.lang.Object");
    }

    public static void c(long j, ek ekVar, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            dk.i("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((el) arrayList4.get(i8)).a() < i7) {
                dk.i("Failed requirement.");
                return;
            }
        }
        el elVar = (el) arrayList.get(i2);
        el elVar2 = (el) arrayList4.get(i3 - 1);
        if (i7 == elVar.a()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            el elVar3 = (el) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            elVar = elVar3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (elVar.d(i7) == elVar2.d(i7)) {
            int iMin = Math.min(elVar.a(), elVar2.a());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && elVar.d(i11) == elVar2.d(i11); i11++) {
                i10++;
            }
            long j3 = (ekVar.g / 4) + j + 2 + ((long) i10) + 1;
            ekVar.Z(-i10);
            ekVar.Z(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                ekVar.Z(elVar.d(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((el) arrayList4.get(i4)).a()) {
                    ekVar.Z(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    dk.t("Check failed.");
                    return;
                }
            }
            ek ekVar2 = new ek();
            ekVar.Z(((int) ((ekVar2.g / 4) + j3)) * (-1));
            c(j3, ekVar2, i12, arrayList4, i4, i3, arrayList5);
            ekVar.V(ekVar2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((el) arrayList4.get(i14 - 1)).d(i7) != ((el) arrayList4.get(i14)).d(i7)) {
                i13++;
            }
        }
        long j4 = (ekVar.g / 4) + j + 2 + ((long) (i13 * 2));
        ekVar.Z(i13);
        ekVar.Z(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iD = ((el) arrayList4.get(i15)).d(i7);
            if (i15 == i4 || iD != ((el) arrayList4.get(i15 - 1)).d(i7)) {
                ekVar.Z(iD & 255);
            }
        }
        ek ekVar3 = new ek();
        int i16 = i4;
        while (i16 < i3) {
            byte bD = ((el) arrayList4.get(i16)).d(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bD != ((el) arrayList4.get(i18)).d(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((el) arrayList4.get(i16)).a()) {
                ekVar.Z(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                ekVar.Z(((int) ((ekVar3.g / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                c(j2, ekVar3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        ekVar.V(ekVar3);
    }

    public static final void d(lf0 lf0Var, qd2 qd2Var) {
        ArrayList arrayList = qd2Var.o;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sd2 sd2Var = (sd2) arrayList.get(i);
            if (sd2Var instanceof ud2) {
                wd1 wd1Var = new wd1();
                ud2 ud2Var = (ud2) sd2Var;
                wd1Var.d = ud2Var.g;
                wd1Var.n = true;
                wd1Var.c();
                wd1Var.s.a.setFillType(ud2Var.h == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                wd1Var.c();
                wd1Var.c();
                wd1Var.b = ud2Var.i;
                wd1Var.c();
                wd1Var.c = ud2Var.j;
                wd1Var.c();
                wd1Var.g = ud2Var.k;
                wd1Var.c();
                wd1Var.e = ud2Var.l;
                wd1Var.c();
                wd1Var.f = ud2Var.m;
                wd1Var.o = true;
                wd1Var.c();
                wd1Var.h = ud2Var.n;
                wd1Var.o = true;
                wd1Var.c();
                wd1Var.i = ud2Var.o;
                wd1Var.o = true;
                wd1Var.c();
                wd1Var.j = ud2Var.p;
                wd1Var.o = true;
                wd1Var.c();
                wd1Var.k = ud2Var.q;
                wd1Var.p = true;
                wd1Var.c();
                wd1Var.l = ud2Var.r;
                wd1Var.p = true;
                wd1Var.c();
                wd1Var.m = ud2Var.s;
                wd1Var.p = true;
                wd1Var.c();
                lf0Var.e(i, wd1Var);
            } else if (sd2Var instanceof qd2) {
                lf0 lf0Var2 = new lf0();
                qd2 qd2Var2 = (qd2) sd2Var;
                lf0Var2.k = qd2Var2.f;
                lf0Var2.c();
                lf0Var2.l = qd2Var2.g;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.o = qd2Var2.j;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.p = qd2Var2.k;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.q = qd2Var2.l;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.r = qd2Var2.m;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.m = qd2Var2.h;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.n = qd2Var2.i;
                lf0Var2.s = true;
                lf0Var2.c();
                lf0Var2.f = qd2Var2.n;
                lf0Var2.g = true;
                lf0Var2.c();
                d(lf0Var2, qd2Var2);
                lf0Var.e(i, lf0Var2);
            }
        }
    }

    public static final String e(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final long f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final Object g(pu1 pu1Var, av1 av1Var) {
        Object objG = pu1Var.f.g(av1Var);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final int h(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        serialDescriptorArr.getClass();
        int iHashCode = (serialDescriptor.b().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        z zVar = new z(serialDescriptor);
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!zVar.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strB = ((SerialDescriptor) zVar.next()).b();
            if (strB != null) {
                iHashCode3 = strB.hashCode();
            }
            i = i2 + iHashCode3;
        }
        z zVar2 = new z(serialDescriptor);
        while (zVar2.hasNext()) {
            int i3 = iHashCode2 * 31;
            t61 t61VarC = ((SerialDescriptor) zVar2.next()).c();
            iHashCode2 = i3 + (t61VarC != null ? t61VarC.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }

    public static int i(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        dk.i(hz1.k("type needs to be >= FIRST and <= LAST, type=", i));
        return 0;
    }

    public static final int j(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final Object[] k(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        kf.e0(objArr, objArr2, 0, i, 6);
        kf.c0(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final void l(o32 o32Var, r32 r32Var, String str) {
        s32.i.fine(r32Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + o32Var.a);
    }

    public static final void m(Bundle bundle, String str, List list) {
        bundle.putStringArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
    }

    public static final Object[] n(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        kf.e0(objArr, objArr2, 0, i, 6);
        kf.c0(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] o(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        kf.e0(objArr, objArr2, 0, i, 6);
        kf.c0(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    public static final k72 p(k72 k72Var, mq0 mq0Var) {
        long j;
        m62 m62Var;
        int i;
        int i2;
        b72 b72Var;
        cz1 cz1Var = k72Var.a;
        k62 k62Var = dz1.d;
        k62 k62Var2 = cz1Var.a;
        if (k62Var2.equals(j62.a)) {
            k62Var2 = dz1.d;
        }
        k62 k62Var3 = k62Var2;
        long j2 = cz1Var.b;
        o72[] o72VarArr = n72.b;
        if ((j2 & 1095216660480L) == 0) {
            j2 = dz1.a;
        }
        long j3 = j2;
        ya0 ya0Var = cz1Var.c;
        if (ya0Var == null) {
            ya0Var = ya0.h;
        }
        ya0 ya0Var2 = ya0Var;
        wa0 wa0Var = cz1Var.d;
        wa0 wa0Var2 = new wa0(wa0Var != null ? wa0Var.a : 0);
        xa0 xa0Var = cz1Var.e;
        xa0 xa0Var2 = new xa0(xa0Var != null ? xa0Var.a : 65535);
        w22 w22Var = cz1Var.f;
        if (w22Var == null) {
            w22Var = w22.a;
        }
        w22 w22Var2 = w22Var;
        String str = cz1Var.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = cz1Var.h;
        if ((j4 & 1095216660480L) == 0) {
            j4 = dz1.b;
        }
        long j5 = j4;
        yg ygVar = cz1Var.i;
        float f = ygVar != null ? ygVar.a : 0.0f;
        yg ygVar2 = new yg(Float.isNaN(f) ? 0.0f : f);
        l62 l62Var = cz1Var.j;
        if (l62Var == null) {
            l62Var = l62.c;
        }
        l62 l62Var2 = l62Var;
        ow0 ow0VarJ = cz1Var.k;
        if (ow0VarJ == null) {
            ow0 ow0Var = ow0.h;
            ow0VarJ = xf1.a.j();
        }
        ow0 ow0Var2 = ow0VarJ;
        long j6 = cz1Var.l;
        if (j6 == 16) {
            j6 = dz1.c;
        }
        long j7 = j6;
        r42 r42Var = cz1Var.m;
        if (r42Var == null) {
            r42Var = r42.b;
        }
        r42 r42Var2 = r42Var;
        gw1 gw1Var = cz1Var.n;
        if (gw1Var == null) {
            gw1Var = gw1.d;
        }
        gw1 gw1Var2 = gw1Var;
        og1 og1Var = cz1Var.o;
        x30 x30Var = cz1Var.p;
        if (x30Var == null) {
            x30Var = n70.a;
        }
        cz1 cz1Var2 = new cz1(k62Var3, j3, ya0Var2, wa0Var2, xa0Var2, w22Var2, str2, j5, ygVar2, l62Var2, ow0Var2, j7, r42Var2, gw1Var2, og1Var, x30Var);
        tc1 tc1Var = k72Var.b;
        int i3 = uc1.b;
        int i4 = tc1Var.a;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = tc1Var.b;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = mq0Var.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        dk.n();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = tc1Var.c;
            if ((j & 1095216660480L) == 0) {
                j = uc1.a;
            }
            m62Var = tc1Var.d;
            if (m62Var == null) {
                m62Var = m62.c;
            }
            fg1 fg1Var = tc1Var.e;
            fv0 fv0Var = tc1Var.f;
            i = tc1Var.g;
            if (i == 0) {
                i = av0.b;
            }
            i2 = tc1Var.h;
            if (i2 == 0) {
                i2 = 1;
            }
            b72Var = tc1Var.i;
            if (b72Var == null) {
                b72Var = b72.c;
            }
            return new k72(cz1Var2, new tc1(i4, i6, j, m62Var, fg1Var, fv0Var, i, i2, b72Var), k72Var.c);
        }
        int iOrdinal2 = mq0Var.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            dk.n();
            return null;
        }
        i6 = i5;
        j = tc1Var.c;
        if ((j & 1095216660480L) == 0) {
            j = uc1.a;
        }
        m62Var = tc1Var.d;
        if (m62Var == null) {
            m62Var = m62.c;
        }
        fg1 fg1Var2 = tc1Var.e;
        fv0 fv0Var2 = tc1Var.f;
        i = tc1Var.g;
        if (i == 0) {
            i = av0.b;
        }
        i2 = tc1Var.h;
        if (i2 == 0) {
            i2 = 1;
        }
        b72Var = tc1Var.i;
        if (b72Var == null) {
            b72Var = b72.c;
        }
        return new k72(cz1Var2, new tc1(i4, i6, j, m62Var, fg1Var2, fv0Var2, i, i2, b72Var), k72Var.c);
    }

    public static final float q(long j, float f, yz yzVar) {
        float fC;
        long jB = n72.b(j);
        if (o72.a(jB, 4294967296L)) {
            if (yzVar.l() <= 1.05d) {
                return yzVar.c0(j);
            }
            fC = n72.c(j) / n72.c(yzVar.i0(f));
        } else {
            if (!o72.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = n72.c(j);
        }
        return fC * f;
    }

    public static final void r(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(to1.T(j)), i, i2, 33);
        }
    }

    public static final void s(Spannable spannable, long j, yz yzVar, int i, int i2) {
        long jB = n72.b(j);
        if (o72.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(vy0.P(yzVar.c0(j)), false), i, i2, 33);
        } else if (o72.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(n72.c(j)), i, i2, 33);
        }
    }

    public static final void t(Spannable spannable, ow0 ow0Var, int i, int i2) {
        if (ow0Var != null) {
            ArrayList arrayList = new ArrayList(po.X(ow0Var, 10));
            Iterator it = ow0Var.f.iterator();
            while (it.hasNext()) {
                arrayList.add(((nw0) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static final String u(SerialDescriptor serialDescriptor) {
        return oo.l0(za1.L(0, serialDescriptor.d()), ", ", serialDescriptor.b() + '(', ")", new q(serialDescriptor, (byte) 20), 24);
    }
}
