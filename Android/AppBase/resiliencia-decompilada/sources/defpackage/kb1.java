package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kb1 implements cz0 {
    public final kd0 a;
    public final boolean b;
    public final j52 c;
    public final g52 d;
    public final ac1 e;
    public final float f;

    public kb1(kd0 kd0Var, boolean z, j52 j52Var, g52 g52Var, ac1 ac1Var, float f) {
        this.a = kd0Var;
        this.b = z;
        this.c = j52Var;
        this.d = g52Var;
        this.e = ac1Var;
        this.f = f;
    }

    public static final int i(int i, kb1 kb1Var, int i2, int i3, pf1 pf1Var, pf1 pf1Var2) {
        if (kb1Var.b) {
            i3 = Math.round(((i2 - pf1Var2.g) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (pf1Var != null ? pf1Var.g : 0) / 2);
    }

    public final int a(yz yzVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int[] iArr = {i7, i3, i4, p5.L(f, i6, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        ac1 ac1Var = this.e;
        float fY = yzVar.y(ac1Var.d());
        return eu.f(Math.max(i, Math.max(i2, vy0.P(p5.K(fY, Math.max(fY, i6 / 2.0f), f) + i5 + yzVar.y(ac1Var.c())))) + i8, j);
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
        return e(nm0Var, list, i, new re((byte) 17));
    }

    public final int c(yz yzVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, p5.L(f, i6, 0))) + i + i2;
        ac1 ac1Var = this.e;
        mq0 mq0Var = mq0.f;
        return eu.g(Math.max(iMax, vy0.P((i6 + yzVar.y(ac1Var.b(mq0Var) + ac1Var.a(mq0Var))) * f)), j);
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        return f(nm0Var, list, i, new re((byte) 16));
    }

    public final int e(nm0 nm0Var, List list, int i, od0 od0Var) {
        Object obj;
        int iM;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        kb1 kb1Var = this;
        float fA = kb1Var.d.a();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (sm.d(np0.u((xy0) obj), "Leading")) {
                break;
            }
            i2++;
        }
        xy0 xy0Var = (xy0) obj;
        if (xy0Var != null) {
            iM = np0.M(i, xy0Var.a0(Integer.MAX_VALUE));
            iIntValue = ((Number) od0Var.g(xy0Var, Integer.valueOf(i))).intValue();
        } else {
            iM = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (sm.d(np0.u((xy0) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        xy0 xy0Var2 = (xy0) obj2;
        if (xy0Var2 != null) {
            iM = np0.M(iM, xy0Var2.a0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) od0Var.g(xy0Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (sm.d(np0.u((xy0) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (xy0) obj3;
        int iIntValue5 = obj8 != null ? ((Number) od0Var.g(obj8, Integer.valueOf(p5.L(fA, iM, i)))).intValue() : 0;
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (sm.d(np0.u((xy0) obj4), "Prefix")) {
                break;
            }
            i5++;
        }
        xy0 xy0Var3 = (xy0) obj4;
        if (xy0Var3 != null) {
            iIntValue3 = ((Number) od0Var.g(xy0Var3, Integer.valueOf(iM))).intValue();
            iM = np0.M(iM, xy0Var3.a0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i6);
            if (sm.d(np0.u((xy0) obj5), "Suffix")) {
                break;
            }
            i6++;
        }
        xy0 xy0Var4 = (xy0) obj5;
        if (xy0Var4 != null) {
            iIntValue4 = ((Number) od0Var.g(xy0Var4, Integer.valueOf(iM))).intValue();
            iM = np0.M(iM, xy0Var4.a0(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (sm.d(np0.u((xy0) obj9), "TextField")) {
                int iIntValue6 = ((Number) od0Var.g(obj9, Integer.valueOf(iM))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (sm.d(np0.u((xy0) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (xy0) obj6;
                int iIntValue7 = obj10 != null ? ((Number) od0Var.g(obj10, Integer.valueOf(iM))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (sm.d(np0.u((xy0) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (xy0) obj7;
                return kb1Var.a(nm0Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) od0Var.g(obj11, Integer.valueOf(i))).intValue() : 0, eu.b(0, 0, 15), fA);
            }
            i7++;
            iIntValue4 = iIntValue4;
            kb1Var = this;
            iIntValue3 = iIntValue3;
        }
        cw0.b("Collection contains no element matching the predicate.");
        dk.d();
        return 0;
    }

    public final int f(nm0 nm0Var, List list, int i, od0 od0Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (sm.d(np0.u((xy0) obj7), "TextField")) {
                int iIntValue = ((Number) od0Var.g(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (sm.d(np0.u((xy0) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                xy0 xy0Var = (xy0) obj2;
                int iIntValue2 = xy0Var != null ? ((Number) od0Var.g(xy0Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (sm.d(np0.u((xy0) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                xy0 xy0Var2 = (xy0) obj3;
                int iIntValue3 = xy0Var2 != null ? ((Number) od0Var.g(xy0Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (sm.d(np0.u((xy0) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                xy0 xy0Var3 = (xy0) obj4;
                int iIntValue4 = xy0Var3 != null ? ((Number) od0Var.g(xy0Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (sm.d(np0.u((xy0) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                xy0 xy0Var4 = (xy0) obj5;
                int iIntValue5 = xy0Var4 != null ? ((Number) od0Var.g(xy0Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (sm.d(np0.u((xy0) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                xy0 xy0Var5 = (xy0) obj6;
                int iIntValue6 = xy0Var5 != null ? ((Number) od0Var.g(xy0Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (sm.d(np0.u((xy0) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                xy0 xy0Var6 = (xy0) obj;
                return c(nm0Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, xy0Var6 != null ? ((Number) od0Var.g(xy0Var6, Integer.valueOf(i))).intValue() : 0, eu.b(0, 0, 15), this.d.a());
            }
        }
        cw0.b("Collection contains no element matching the predicate.");
        dk.d();
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v17 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.cz0
    public final defpackage.dz0 g(defpackage.ez0 r44, java.util.List r45, long r46) {
        /*
            Method dump skipped, instruction units count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb1.g(ez0, java.util.List, long):dz0");
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
        return e(nm0Var, list, i, new re((byte) 15));
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
        return f(nm0Var, list, i, new re((byte) 18));
    }
}
