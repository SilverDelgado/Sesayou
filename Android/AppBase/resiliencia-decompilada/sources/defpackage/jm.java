package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jm implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jm(byte b, int i, Object obj, Object obj2) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    private final Object e(Object obj, Object obj2) {
        d72 d72Var;
        a62 a62Var = (a62) this.g;
        rw rwVar = (rw) this.h;
        y32 y32Var = (y32) obj;
        Context context = (Context) obj2;
        boolean zH = a62Var.h();
        xb xbVarK = a62Var.k();
        TextClassification textClassification = null;
        String str = xbVarK != null ? xbVarK.g : null;
        d72 d72Var2 = a62Var.w;
        if (d72Var2 != null) {
            long j = d72Var2.a;
            z71 z71Var = a62Var.b;
            d72Var = new d72(qa1.c(z71Var.r((int) (j >> 32)), z71Var.r((int) (j & 4294967295L))));
        } else {
            d72Var = null;
        }
        ig1 ig1Var = a62Var.j;
        ia iaVar = new ia((Object) a62Var, (Object) rwVar, (Object) context, (byte) 13);
        k40 k40Var = ng1.a;
        if (Build.VERSION.SDK_INT < 28 || str == null || d72Var == null || ig1Var == null || !(ig1Var instanceof mg1)) {
            iaVar.k(y32Var);
            if (str != null && d72Var != null) {
                na1.c(y32Var, context, zH, str, d72Var.a);
            }
        } else {
            mg1 mg1Var = (mg1) ig1Var;
            long j2 = d72Var.a;
            Object obj3 = mg1Var.h;
            s31 s31Var = mg1Var.e;
            if (s31Var.f()) {
                x32 x32Var = (x32) mg1Var.g.getValue();
                TextClassification textClassification2 = (x32Var != null && d72.b(j2, x32Var.b) && sm.d(str, x32Var.a)) ? x32Var.c : null;
                s31Var.b(null);
                textClassification = textClassification2;
            }
            if (textClassification == null) {
                iaVar.k(y32Var);
            } else {
                if (!textClassification.getActions().isEmpty()) {
                    y32Var.a.a(new o42(obj3, textClassification, 0));
                } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                    y32Var.a.a(new o42(obj3, textClassification, -1));
                }
                iaVar.k(y32Var);
                List actions = textClassification.getActions();
                int size = actions.size();
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        y32Var.a.a(new o42(obj3, textClassification, i));
                    }
                }
            }
            na1.c(y32Var, context, zH, str, d72Var.a);
        }
        return nc2.a;
    }

    /* JADX WARN: Code duplicated, block: B:441:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:450:0x0a34  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v36 */
    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        int i;
        he0 he0Var;
        boolean z;
        int i2;
        bt0 bt0Var;
        ?? arrayList;
        am0 am0Var;
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        float f2;
        int i8;
        List arrayList2;
        int i9;
        int i10;
        List arrayList3;
        js0 js0Var;
        ze zeVar;
        ht0 ht0Var;
        int i11;
        List list;
        Integer numValueOf;
        Integer numValueOf2;
        k12 k12Var;
        gt0 gt0Var;
        int i12;
        c21 c21Var;
        int i13;
        Object obj3;
        int i14;
        int iMax;
        int i15;
        int iC;
        byte b = this.f;
        wg wgVar = fs.a;
        byte b2 = 1;
        nc2 nc2Var = nc2.a;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                np0.b((p01) obj5, (kd0) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 1:
                ((Integer) obj2).getClass();
                ((yu) obj5).a((xu) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 2:
                ((Integer) obj2).getClass();
                ((az) obj5).a((cx1) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 3:
                b42 b42Var = (b42) obj5;
                ch chVar = (ch) obj4;
                he0 he0Var2 = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (he0Var2.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zF = he0Var2.f(b42Var);
                    Object objL = he0Var2.L();
                    if (zF || objL == wgVar) {
                        objL = jy1.b(new q4(0, b42Var, b42.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 1));
                        he0Var2.g0(objL);
                    }
                    gz.a(chVar, (a42) ((wz1) objL).getValue(), he0Var2, 0);
                } else {
                    he0Var2.R();
                }
                return nc2Var;
            case 4:
                ((Integer) obj2).getClass();
                gz.a((ch) obj5, (a42) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 5:
                ((Integer) obj2).getClass();
                p5.g((List) obj5, (Collection) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 6:
                x00 x00Var = (x00) obj5;
                w31 w31Var = (w31) obj4;
                he0 he0Var3 = (he0) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (he0Var3.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    x00Var.l.d(w31Var, he0Var3, 0);
                } else {
                    he0Var3.R();
                }
                return nc2Var;
            case 7:
                im1 im1Var = (im1) obj5;
                sx1 sx1Var = (sx1) obj4;
                int iIntValue3 = ((Integer) obj).intValue();
                if (obj2 instanceof nr) {
                    im1Var.f.b((nr) obj2);
                } else if (!(obj2 instanceof xn1)) {
                    if (obj2 instanceof le0) {
                        p5.U(sx1Var, iIntValue3, obj2);
                        im1Var.e((le0) obj2);
                    } else if (obj2 instanceof el1) {
                        p5.U(sx1Var, iIntValue3, obj2);
                        ((el1) obj2).c();
                    }
                }
                return nc2Var;
            case EstadoUi.Error.$stable /* 8 */:
                gs0 gs0Var = (gs0) obj5;
                fs0 fs0Var = (fs0) obj4;
                Object obj6 = fs0Var.a;
                he0 he0Var4 = (he0) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (he0Var4.O(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    bt0 bt0Var2 = (bt0) gs0Var.b.a();
                    int iB = fs0Var.c;
                    if (iB >= bt0Var2.c() || !bt0Var2.d(iB).equals(obj6)) {
                        iB = bt0Var2.d.b(obj6);
                        i = -1;
                        if (iB != -1) {
                            fs0Var.c = iB;
                        }
                    } else {
                        i = -1;
                    }
                    int i16 = iB;
                    if (i16 != i) {
                        he0Var4.W(-1664741271);
                        wa2.d(bt0Var2, gs0Var.a, i16, obj6, he0Var4, 0);
                        he0Var = he0Var4;
                        z = false;
                    } else {
                        he0Var = he0Var4;
                        z = false;
                        he0Var.W(-1668376610);
                    }
                    he0Var.p(z);
                    boolean zH = he0Var.h(fs0Var);
                    Object objL2 = he0Var.L();
                    if (zH || objL2 == wgVar) {
                        objL2 = new q(fs0Var, (byte) 12);
                        he0Var.g0(objL2);
                    }
                    qk.c(obj6, (kd0) objL2, he0Var);
                } else {
                    he0Var4.R();
                }
                return nc2Var;
            case 9:
                boolean zA = fm0.a(0L, 0L);
                ft0 ft0Var = (ft0) obj4;
                k12 k12Var2 = (k12) obj;
                js0 js0Var2 = new js0((gs0) obj5, k12Var2);
                long j2 = ((du) obj2).a;
                ft0Var.getClass();
                we weVar = ft0Var.d;
                ac1 ac1Var = ft0Var.b;
                mt0 mt0Var = ft0Var.a;
                d31 d31Var = mt0Var.s;
                nn nnVar = mt0Var.e;
                d31Var.getValue();
                boolean z2 = mt0Var.b || k12Var2.s();
                ua1 ua1Var = ua1.f;
                qk.r(j2, ua1Var);
                int iP = k12Var2.P(ac1Var.a(k12Var2.getLayoutDirection()));
                int iP2 = k12Var2.P(ac1Var.b(k12Var2.getLayoutDirection()));
                int iP3 = k12Var2.P(ac1Var.d());
                int iP4 = k12Var2.P(ac1Var.c()) + iP3;
                int i17 = iP2 + iP;
                int i18 = iP4 - iP3;
                long jI = eu.i(-i17, -iP4, j2);
                bt0 bt0Var3 = (bt0) ft0Var.c.a();
                vr0 vr0Var = bt0Var3.c;
                int iH = du.h(jI);
                int iG = du.g(jI);
                vr0Var.a.h(iH);
                vr0Var.b.h(iG);
                if (weVar != null) {
                    int iP5 = k12Var2.P(weVar.a());
                    int iC2 = bt0Var3.c();
                    int iG2 = du.g(j2) - iP4;
                    et0 et0Var = new et0(jI, bt0Var3, js0Var2, iC2, iP5, ft0Var.g, iP3, i18, (((long) iP) << 32) | (((long) iP3) & 4294967295L), ft0Var.a);
                    bt0 bt0Var4 = et0Var.b;
                    e7 e7Var = bt0Var4.d;
                    ux1 ux1VarJ = ib1.j();
                    kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
                    boolean z3 = z2;
                    ux1 ux1VarL = ib1.l(ux1VarJ);
                    try {
                        int iG3 = ((gd1) nnVar.b).g();
                        int iN = wi2.n(iG3, bt0Var3, nnVar.d);
                        if (iG3 != iN) {
                            bt0Var = bt0Var4;
                            ((gd1) nnVar.b).h(iN);
                            ks0 ks0Var = (ks0) nnVar.e;
                            i2 = iG2;
                            if (iG3 != ks0Var.g) {
                                ks0Var.g = iG3;
                                int i19 = (iG3 / 30) * 30;
                                ks0Var.f.setValue(za1.L(Math.max(i19 - 100, 0), i19 + 130));
                            }
                        } else {
                            i2 = iG2;
                            bt0Var = bt0Var4;
                        }
                        int iG4 = ((gd1) nnVar.c).g();
                        ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                        ns0 ns0Var = mt0Var.r;
                        lj ljVar = mt0Var.o;
                        f31 f31Var = ljVar.a;
                        boolean z4 = f31Var.h != 0;
                        bt0 bt0Var5 = bt0Var;
                        List list2 = t50.f;
                        if (z4 || !ns0Var.f.isEmpty()) {
                            arrayList = new ArrayList();
                            if (ljVar.a.h != 0) {
                                int i20 = f31Var.h;
                                if (i20 != 0) {
                                    Object[] objArr = f31Var.f;
                                    int i21 = ((wr0) objArr[0]).a;
                                    int i22 = 0;
                                    while (i22 < i20) {
                                        int i23 = i22;
                                        int i24 = ((wr0) objArr[i22]).a;
                                        if (i24 < i21) {
                                            i21 = i24;
                                        }
                                        i22 = i23 + 1;
                                    }
                                    if (i21 < 0) {
                                        nk0.a("negative minIndex");
                                    }
                                    int i25 = f31Var.h;
                                    if (i25 != 0) {
                                        Object[] objArr2 = f31Var.f;
                                        int i26 = ((wr0) objArr2[0]).b;
                                        int i27 = 0;
                                        while (i27 < i25) {
                                            Object[] objArr3 = objArr2;
                                            int i28 = ((wr0) objArr2[i27]).b;
                                            if (i28 > i26) {
                                                i26 = i28;
                                            }
                                            i27++;
                                            objArr2 = objArr3;
                                        }
                                        am0Var = new am0(i21, Math.min(i26, bt0Var3.c() - 1), 1);
                                    } else {
                                        h81.h("MutableVector is empty.");
                                    }
                                } else {
                                    h81.h("MutableVector is empty.");
                                }
                            } else {
                                am0Var = am0.i;
                            }
                            int size = ns0Var.f.size();
                            for (int i29 = 0; i29 < size; i29++) {
                                ls0 ls0Var = (ls0) ns0Var.get(i29);
                                int iN2 = wi2.n(ls0Var.c, bt0Var3, ls0Var.a);
                                int i30 = am0Var.f;
                                if ((iN2 > am0Var.g || i30 > iN2) && iN2 >= 0 && iN2 < bt0Var3.c()) {
                                    arrayList.add(Integer.valueOf(iN2));
                                }
                            }
                            int i31 = am0Var.f;
                            int i32 = am0Var.g;
                            if (i31 <= i32) {
                                while (true) {
                                    arrayList.add(Integer.valueOf(i31));
                                    if (i31 != i32) {
                                        i31++;
                                    }
                                }
                            }
                        } else {
                            iG4 = iG4;
                            bt0Var5 = bt0Var5;
                            arrayList = list2;
                        }
                        float fFloatValue = (k12Var2.s() || !z3) ? mt0Var.h : ((Number) ((nb) mt0Var.w.h).g.getValue()).floatValue();
                        es0 es0Var = mt0Var.n;
                        int i33 = iG4;
                        boolean zS = k12Var2.s();
                        rw rwVar = ft0Var.e;
                        d31 d31Var2 = mt0Var.v;
                        sw0 sw0Var = ft0Var.f;
                        if (iP3 < 0) {
                            nk0.a("invalid beforeContentPadding");
                        }
                        if (i18 < 0) {
                            nk0.a("invalid afterContentPadding");
                        }
                        u50 u50Var = u50.f;
                        if (r1 <= 0) {
                            int iJ = du.j(jI);
                            int i34 = du.i(jI);
                            es0Var.b(iJ, i34, new ArrayList(), e7Var, et0Var, zS, z3, 0, 0);
                            if (!zS) {
                                es0Var.a();
                                if (!zA) {
                                    iJ = eu.g(0, jI);
                                    i34 = eu.f(0, jI);
                                }
                            }
                            gt0Var = new gt0(null, 0, false, 0.0f, k12Var2.d0(eu.g(iJ + i17, j2), eu.f(i34 + iP4, j2), u50Var, new q2((byte) 27)), 0.0f, false, rwVar, js0Var2, et0Var.d, list2, -iP3, i2 + i18, 0, ua1Var, i18, iP5);
                            k12Var = k12Var2;
                        } else {
                            float f3 = fFloatValue;
                            int i35 = iC2;
                            if (iN >= i35) {
                                iN = i35 - 1;
                                i33 = 0;
                            }
                            int iRound = Math.round(f3);
                            int i36 = i33 - iRound;
                            if (iN != 0 || i36 >= 0) {
                                i3 = i36;
                            } else {
                                iRound += i36;
                                i3 = 0;
                            }
                            ze zeVar2 = new ze();
                            int i37 = -iP3;
                            int i38 = iN;
                            int i39 = i37 + (iP5 < 0 ? iP5 : 0);
                            int i40 = i3 + i39;
                            int iMax2 = 0;
                            while (true) {
                                j = et0Var.d;
                                if (i40 < 0 && i38 > 0) {
                                    u50 u50Var2 = u50Var;
                                    int i41 = i38 - 1;
                                    ht0 ht0VarA = et0Var.a(i41, j);
                                    zeVar2.add(0, ht0VarA);
                                    iMax2 = Math.max(iMax2, ht0VarA.m);
                                    i40 += ht0VarA.l;
                                    i38 = i41;
                                    u50Var = u50Var2;
                                }
                            }
                            u50 u50Var3 = u50Var;
                            if (i40 < i39) {
                                iRound -= i39 - i40;
                                i40 = i39;
                            }
                            int i42 = iRound;
                            int i43 = i40 - i39;
                            int i44 = i2 + i18;
                            int i45 = iMax2;
                            int i46 = i44 < 0 ? 0 : i44;
                            int i47 = -i43;
                            int i48 = i37;
                            int i49 = i43;
                            int i50 = i38;
                            int i51 = 0;
                            boolean z5 = false;
                            while (i51 < zeVar2.h) {
                                if (i47 >= i46) {
                                    zeVar2.b(i51);
                                    z5 = true;
                                } else {
                                    i50++;
                                    i47 += ((ht0) zeVar2.get(i51)).l;
                                    i51++;
                                }
                            }
                            int i52 = i47;
                            int iMax3 = i45;
                            int i53 = i50;
                            boolean z6 = z5;
                            while (i53 < i35 && (i52 < i46 || i52 <= 0 || zeVar2.isEmpty())) {
                                int i54 = i46;
                                ht0 ht0VarA2 = et0Var.a(i53, j);
                                int i55 = i35;
                                int i56 = ht0VarA2.l;
                                i52 += i56;
                                if (i52 > i39 || i53 == i55 - 1) {
                                    int iMax4 = Math.max(iMax3, ht0VarA2.m);
                                    zeVar2.addLast(ht0VarA2);
                                    iMax3 = iMax4;
                                } else {
                                    i49 -= i56;
                                    i38 = i53 + 1;
                                    z6 = true;
                                }
                                i53++;
                                i46 = i54;
                                i35 = i55;
                            }
                            int i57 = i35;
                            int i58 = i2;
                            if (i52 < i58) {
                                int i59 = i58 - i52;
                                int i60 = i52 + i59;
                                i7 = i49 - i59;
                                while (i7 < iP3 && i38 > 0) {
                                    int i61 = i59;
                                    int i62 = i38 - 1;
                                    int i63 = i60;
                                    ht0 ht0VarA3 = et0Var.a(i62, j);
                                    zeVar2.add(0, ht0VarA3);
                                    iMax3 = Math.max(iMax3, ht0VarA3.m);
                                    i7 += ht0VarA3.l;
                                    i59 = i61;
                                    i60 = i63;
                                    i38 = i62;
                                }
                                int i64 = i60;
                                i5 = i42 + i59;
                                if (i7 < 0) {
                                    i5 += i7;
                                    i52 = i64 + i7;
                                    i4 = iMax3;
                                    i6 = i38;
                                    i7 = 0;
                                } else {
                                    i4 = iMax3;
                                    i52 = i64;
                                    i6 = i38;
                                }
                            } else {
                                i4 = iMax3;
                                i5 = i42;
                                i6 = i38;
                                i7 = i49;
                            }
                            int i65 = i53;
                            float f4 = (Integer.signum(Math.round(f3)) != Integer.signum(i5) || Math.abs(Math.round(f3)) < Math.abs(i5)) ? f3 : i5;
                            float f5 = f3 - f4;
                            float f6 = 0.0f;
                            if (zS && i5 > i42 && f5 <= 0.0f) {
                                f6 = (i5 - i42) + f5;
                            }
                            float f7 = f6;
                            if (i7 < 0) {
                                nk0.a("negative currentFirstItemScrollOffset");
                            }
                            int i66 = -i7;
                            ht0 ht0Var2 = (ht0) zeVar2.first();
                            if (iP3 > 0 || iP5 < 0) {
                                f = f7;
                                int iA = zeVar2.a();
                                f2 = f4;
                                int i67 = 0;
                                while (i67 < iA) {
                                    int i68 = iA;
                                    int i69 = ((ht0) zeVar2.get(i67)).l;
                                    if (i7 != 0 && i69 <= i7 && i67 != zeVar2.a() - 1) {
                                        i7 -= i69;
                                        i67++;
                                        ht0Var2 = (ht0) zeVar2.get(i67);
                                        iA = i68;
                                    }
                                }
                            } else {
                                f = f7;
                                f2 = f4;
                            }
                            int iMax5 = Math.max(0, i6);
                            int i70 = i6 - 1;
                            if (iMax5 <= i70) {
                                arrayList2 = null;
                                while (true) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    i8 = i66;
                                    arrayList2.add(et0Var.a(i70, j));
                                    if (i70 != iMax5) {
                                        i70--;
                                        i66 = i8;
                                    }
                                }
                            } else {
                                i8 = i66;
                                arrayList2 = null;
                            }
                            int size2 = arrayList.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i71 = size2 - 1;
                                    int iIntValue5 = ((Number) arrayList.get(size2)).intValue();
                                    if (iIntValue5 < iMax5) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(et0Var.a(iIntValue5, j));
                                    }
                                    if (i71 >= 0) {
                                        size2 = i71;
                                    }
                                }
                            }
                            if (arrayList2 == null) {
                                arrayList2 = list2;
                            }
                            int iMax6 = i4;
                            int i72 = 0;
                            for (int size3 = arrayList2.size(); i72 < size3; size3 = size3) {
                                iMax6 = Math.max(iMax6, ((ht0) arrayList2.get(i72)).m);
                                i72++;
                            }
                            int iMin = Math.min(((ht0) oo.m0(zeVar2)).a, i57 - 1);
                            int i73 = ((ht0) oo.m0(zeVar2)).a + 1;
                            if (i73 <= iMin) {
                                List arrayList4 = null;
                                while (true) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    i9 = iMax6;
                                    arrayList3 = arrayList4;
                                    i10 = i7;
                                    arrayList3.add(et0Var.a(i73, j));
                                    if (i73 != iMin) {
                                        i73++;
                                        i7 = i10;
                                        arrayList4 = arrayList3;
                                        iMax6 = i9;
                                    }
                                }
                            } else {
                                i9 = iMax6;
                                i10 = i7;
                                arrayList3 = null;
                            }
                            if (arrayList3 != null && ((ht0) oo.m0(arrayList3)).a > iMin) {
                                iMin = ((ht0) oo.m0(arrayList3)).a;
                            }
                            int size4 = arrayList.size();
                            int i74 = 0;
                            ?? r7 = arrayList;
                            while (i74 < size4) {
                                ?? r52 = r7;
                                int iIntValue6 = ((Number) r7.get(i74)).intValue();
                                if (iIntValue6 > iMin) {
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(et0Var.a(iIntValue6, j));
                                }
                                i74++;
                                r7 = r52;
                            }
                            if (arrayList3 == null) {
                                arrayList3 = list2;
                            }
                            int size5 = arrayList3.size();
                            int iMax7 = i9;
                            for (int i75 = 0; i75 < size5; i75++) {
                                iMax7 = Math.max(iMax7, ((ht0) arrayList3.get(i75)).m);
                            }
                            boolean z7 = sm.d(ht0Var2, zeVar2.first()) && arrayList2.isEmpty() && arrayList3.isEmpty();
                            int iG5 = eu.g(iMax7, jI);
                            int iF = eu.f(i52, jI);
                            boolean z8 = i52 < Math.min(iF, i58);
                            if (z8 && i8 != 0) {
                                nk0.c("non-zero itemsScrollOffset");
                            }
                            boolean z9 = z7;
                            int i76 = i52;
                            ArrayList arrayList5 = new ArrayList(arrayList3.size() + arrayList2.size() + zeVar2.a());
                            if (z8) {
                                if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                                    nk0.a("no extra items");
                                }
                                int iA2 = zeVar2.a();
                                int[] iArr = new int[iA2];
                                for (int i77 = 0; i77 < iA2; i77++) {
                                    iArr[i77] = ((ht0) zeVar2.get(i77)).k;
                                }
                                int[] iArr2 = new int[iA2];
                                if (r8 != 0) {
                                    weVar.j(iF, js0Var2, iArr, iArr2);
                                    js0Var = js0Var2;
                                    am0 am0Var2 = new am0(0, iA2 - 1, 1);
                                    int i78 = am0Var2.g;
                                    int i79 = am0Var2.h;
                                    if ((i79 > 0 && i78 >= 0) || (i79 < 0 && i78 <= 0)) {
                                        int i80 = 0;
                                        while (true) {
                                            int i81 = iArr2[i80];
                                            int i82 = i79;
                                            ht0 ht0Var3 = (ht0) zeVar2.get(i80);
                                            ht0Var3.c(i81, iG5, iF);
                                            arrayList5.add(ht0Var3);
                                            if (i80 != i78) {
                                                i80 += i82;
                                                i79 = i82;
                                            }
                                        }
                                    }
                                } else {
                                    nk0.b("null verticalArrangement when isVertical == true");
                                    dk.d();
                                }
                            } else {
                                js0Var = js0Var2;
                                int size6 = arrayList2.size();
                                int i83 = i8;
                                int i84 = 0;
                                while (i84 < size6) {
                                    List list3 = arrayList2;
                                    ht0 ht0Var4 = (ht0) arrayList2.get(i84);
                                    i83 -= ht0Var4.l;
                                    ht0Var4.c(i83, iG5, iF);
                                    arrayList5.add(ht0Var4);
                                    i84++;
                                    size6 = size6;
                                    arrayList2 = list3;
                                }
                                int iA3 = zeVar2.a();
                                int i85 = i8;
                                for (int i86 = 0; i86 < iA3; i86++) {
                                    ht0 ht0Var5 = (ht0) zeVar2.get(i86);
                                    ht0Var5.c(i85, iG5, iF);
                                    arrayList5.add(ht0Var5);
                                    i85 += ht0Var5.l;
                                }
                                int size7 = arrayList3.size();
                                for (int i87 = 0; i87 < size7; i87++) {
                                    ht0 ht0Var6 = (ht0) arrayList3.get(i87);
                                    ht0Var6.c(i85, iG5, iF);
                                    arrayList5.add(ht0Var6);
                                    i85 += ht0Var6.l;
                                }
                            }
                            es0Var.b(iG5, iF, arrayList5, e7Var, et0Var, zS, z3, i10, i76);
                            int i88 = iF;
                            if (!zS) {
                                es0Var.a();
                                if (!zA) {
                                    iG5 = eu.g(Math.max(iG5, 0), jI);
                                    int iF2 = eu.f(Math.max(i88, 0), jI);
                                    if (iF2 != i88) {
                                        int size8 = arrayList5.size();
                                        for (int i89 = 0; i89 < size8; i89++) {
                                            ((ht0) arrayList5.get(i89)).o = iF2;
                                        }
                                    }
                                    i88 = iF2;
                                }
                            }
                            ht0 ht0Var7 = (ht0) zeVar2.e();
                            int i90 = ht0Var7 != null ? ht0Var7.a : 0;
                            ht0 ht0Var8 = (ht0) zeVar2.g();
                            int i91 = ht0Var8 != null ? ht0Var8.a : 0;
                            bt0Var5.b.getClass();
                            c21 c21Var2 = ul0.a;
                            if (sw0Var == null || arrayList5.isEmpty() || (i12 = c21Var2.b) == 0) {
                                zeVar = zeVar2;
                                ht0Var = ht0Var2;
                                i11 = i48;
                                list = list2;
                            } else {
                                if (i91 - i90 < 0 || i12 == 0) {
                                    zeVar = zeVar2;
                                    c21Var = c21Var2;
                                } else {
                                    am0 am0VarL = za1.L(0, i12);
                                    int i92 = am0VarL.f;
                                    int i93 = am0VarL.g;
                                    zeVar = zeVar2;
                                    if (i92 <= i93) {
                                        iC = -1;
                                        while (c21Var2.c(i92) <= i90) {
                                            iC = c21Var2.c(i92);
                                            if (i92 != i93) {
                                                i92++;
                                            } else {
                                                i15 = -1;
                                            }
                                        }
                                        i15 = -1;
                                    } else {
                                        i15 = -1;
                                        iC = -1;
                                    }
                                    if (iC == i15) {
                                        c21Var = ul0.a;
                                    } else {
                                        c21Var = new c21(1);
                                        c21Var.a(iC);
                                    }
                                }
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList(arrayList5.size());
                                int size9 = arrayList5.size();
                                int i94 = 0;
                                while (i94 < size9) {
                                    ht0 ht0Var9 = ht0Var2;
                                    Object obj7 = arrayList5.get(i94);
                                    int i95 = size9;
                                    int i96 = ((ht0) obj7).a;
                                    int i97 = i94;
                                    int[] iArr3 = c21Var2.a;
                                    int i98 = c21Var2.b;
                                    c21 c21Var3 = c21Var2;
                                    int i99 = 0;
                                    while (i99 < i98) {
                                        int i100 = i99;
                                        if (iArr3[i100] == i96) {
                                            arrayList7.add(obj7);
                                        }
                                        i99 = i100 + 1;
                                        break;
                                    }
                                    i94 = i97 + 1;
                                    size9 = i95;
                                    ht0Var2 = ht0Var9;
                                    c21Var2 = c21Var3;
                                }
                                ht0Var = ht0Var2;
                                int[] iArr4 = c21Var.a;
                                int i101 = c21Var.b;
                                int i102 = 0;
                                while (i102 < i101) {
                                    int i103 = iArr4[i102];
                                    int size10 = arrayList5.size();
                                    int i104 = i101;
                                    int i105 = 0;
                                    int i106 = 0;
                                    while (true) {
                                        if (i105 < size10) {
                                            Object obj8 = arrayList5.get(i105);
                                            int i107 = i105 + 1;
                                            if (((ht0) obj8).a == i103) {
                                                i13 = i106;
                                            } else {
                                                i106++;
                                                i105 = i107;
                                            }
                                        } else {
                                            i13 = -1;
                                        }
                                    }
                                    ht0 ht0VarA4 = i13 == -1 ? et0Var.a(i103, j) : (ht0) arrayList5.remove(i13);
                                    long j3 = j;
                                    ht0 ht0Var10 = ht0VarA4;
                                    int i108 = ht0Var10.l;
                                    int iA4 = i13 == -1 ? Integer.MIN_VALUE : (int) (ht0Var10.a(0) & 4294967295L);
                                    int size11 = arrayList7.size();
                                    int i109 = 0;
                                    while (true) {
                                        if (i109 < size11) {
                                            obj3 = arrayList7.get(i109);
                                            int i110 = i109;
                                            if (((ht0) obj3).a == i103) {
                                                i109 = i110 + 1;
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    ht0 ht0Var11 = (ht0) obj3;
                                    int iA5 = ht0Var11 != null ? (int) (ht0Var11.a(0) & 4294967295L) : Integer.MIN_VALUE;
                                    if (iA4 == Integer.MIN_VALUE) {
                                        iMax = i48;
                                        i14 = iMax;
                                    } else {
                                        i14 = i48;
                                        iMax = Math.max(i14, iA4);
                                    }
                                    if (iA5 != Integer.MIN_VALUE) {
                                        iMax = Math.min(iMax, iA5 - i108);
                                    }
                                    ht0Var10.n = true;
                                    ht0Var10.c(iMax, iG5, i88);
                                    arrayList6.add(ht0Var10);
                                    i102++;
                                    arrayList7 = arrayList7;
                                    iArr4 = iArr4;
                                    i48 = i14;
                                    i101 = i104;
                                    j = j3;
                                }
                                i11 = i48;
                                list = arrayList6;
                            }
                            if (z9) {
                                ht0 ht0Var12 = (ht0) oo.h0(arrayList5);
                                if (ht0Var12 != null) {
                                    numValueOf = Integer.valueOf(ht0Var12.a);
                                } else {
                                    numValueOf = null;
                                }
                            } else {
                                ht0 ht0Var13 = (ht0) zeVar.e();
                                if (ht0Var13 != null) {
                                    numValueOf = Integer.valueOf(ht0Var13.a);
                                } else {
                                    numValueOf = null;
                                }
                            }
                            if (z9) {
                                ht0 ht0Var14 = (ht0) oo.n0(arrayList5);
                                if (ht0Var14 != null) {
                                    numValueOf2 = Integer.valueOf(ht0Var14.a);
                                } else {
                                    numValueOf2 = null;
                                }
                            } else {
                                ht0 ht0Var15 = (ht0) zeVar.g();
                                if (ht0Var15 != null) {
                                    numValueOf2 = Integer.valueOf(ht0Var15.a);
                                } else {
                                    numValueOf2 = null;
                                }
                            }
                            boolean z10 = i65 < i57 || i76 > i58;
                            k12Var = k12Var2;
                            dz0 dz0VarD0 = k12Var.d0(eu.g(iG5 + i17, j2), eu.f(i88 + iP4, j2), u50Var3, new ia(d31Var2, arrayList5, list, zS));
                            int iIntValue7 = numValueOf != null ? numValueOf.intValue() : 0;
                            int iIntValue8 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                            if (!arrayList5.isEmpty()) {
                                ArrayList arrayList8 = new ArrayList(list);
                                int size12 = arrayList5.size();
                                for (int i111 = 0; i111 < size12; i111++) {
                                    ht0 ht0Var16 = (ht0) arrayList5.get(i111);
                                    int i112 = ht0Var16.a;
                                    if (iIntValue7 <= i112 && i112 <= iIntValue8) {
                                        arrayList8.add(ht0Var16);
                                    }
                                }
                                so.Y(arrayList8, qk.o);
                                list2 = arrayList8;
                            }
                            gt0Var = new gt0(ht0Var, i10, z10, f2, dz0VarD0, f, z6, rwVar, js0Var, et0Var.d, list2, i11, i44, i57, ua1Var, i18, iP5);
                        }
                        gt0 gt0Var2 = gt0Var;
                        mt0Var.f(gt0Var2, k12Var.s(), false);
                        return gt0Var2;
                    } catch (Throwable th) {
                        ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                        throw th;
                    }
                }
                nk0.b("null verticalArrangement when isVertical == true");
                dk.d();
                return null;
            case 10:
                uq uqVar = (uq) obj5;
                pt0 pt0Var = (pt0) obj4;
                he0 he0Var5 = (he0) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (he0Var5.O(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uqVar.d(pt0Var, he0Var5, 0);
                } else {
                    he0Var5.R();
                }
                return nc2Var;
            case 11:
                bg2 bg2Var = (bg2) obj5;
                mg mgVar = (mg) obj4;
                he0 he0Var6 = (he0) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                int i113 = MainActivity.E;
                if (he0Var6.O(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    vy0.b(bg2Var, ((String) mgVar.d) != null, he0Var6, 8);
                } else {
                    he0Var6.R();
                }
                return nc2Var;
            case 12:
                ((Integer) obj2).getClass();
                p5.h((yp1) obj5, (uq) obj4, (he0) obj, ib1.v(49));
                return nc2Var;
            case 13:
                w31 w31Var2 = (w31) obj5;
                uq uqVar2 = (uq) obj4;
                he0 he0Var7 = (he0) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (he0Var7.O(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    wi2.d(new sc[]{mw0.a.a(w31Var2), iw0.a.a(w31Var2), lw0.a.a(w31Var2)}, uqVar2, he0Var7, 8);
                } else {
                    he0Var7.R();
                }
                return nc2Var;
            case 14:
                w31 w31Var3 = (w31) obj5;
                xa xaVar = (xa) obj4;
                he0 he0Var8 = (he0) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (he0Var8.O(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    k41 k41Var = w31Var3.g;
                    k41Var.getClass();
                    ((kr) k41Var).k.o(xaVar, w31Var3, he0Var8, 0);
                } else {
                    he0Var8.R();
                }
                return nc2Var;
            case ab1.f /* 15 */:
                zc0 zc0Var = (zc0) obj5;
                zc0 zc0Var2 = (zc0) obj4;
                he0 he0Var9 = (he0) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (he0Var9.O(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    mc.b(null, null, tm0.R(-1604765194, new av(zc0Var, zc0Var2, b2), he0Var9), 0.0f, null, null, he0Var9, 3078);
                } else {
                    he0Var9.R();
                }
                return nc2Var;
            case 16:
                ((Integer) obj2).getClass();
                nc1.a((EstadoUi) obj5, (od0) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
            case 17:
                ((Integer) obj2).getClass();
                qa1.a((p01) obj5, (uq) obj4, (he0) obj, ib1.v(49));
                return nc2Var;
            case 18:
                ((Integer) obj2).getClass();
                ((v01) obj5).o((Drawable) obj4, (he0) obj, ib1.v(49));
                return nc2Var;
            case 19:
                return e(obj, obj2);
            default:
                ((Integer) obj2).getClass();
                t62.a((k72) obj5, (uq) obj4, (he0) obj, ib1.v(1));
                return nc2Var;
        }
    }

    public /* synthetic */ jm(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }
}
