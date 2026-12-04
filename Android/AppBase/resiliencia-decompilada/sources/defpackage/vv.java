package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vv implements cz0 {
    public final /* synthetic */ bu0 a;
    public final /* synthetic */ kd0 b;
    public final /* synthetic */ i62 c;
    public final /* synthetic */ z71 d;
    public final /* synthetic */ yz e;
    public final /* synthetic */ int f;

    public vv(bu0 bu0Var, kd0 kd0Var, i62 i62Var, z71 z71Var, yz yzVar, int i) {
        this.a = bu0Var;
        this.b = kd0Var;
        this.c = i62Var;
        this.d = z71Var;
        this.e = yzVar;
        this.f = i;
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        bu0 bu0Var = this.a;
        bu0Var.a.a(nm0Var.getLayoutDirection());
        mg mgVar = bu0Var.a.j;
        if (mgVar != null) {
            return ab1.d(mgVar.c());
        }
        dk.t("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x024d A[LOOP:0: B:88:0x024b->B:89:0x024d, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [lq0] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        w62 w62Var;
        mq0 mq0Var;
        int i;
        dz0 dz0Var;
        int i2;
        w62 w62Var2;
        vv vvVar;
        int i3;
        int iD;
        ic1[] ic1VarArr;
        LinkedHashMap linkedHashMap;
        int i4;
        int i5;
        ?? r14;
        bu0 bu0Var = this.a;
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            x62 x62VarD = bu0Var.d();
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            w62 w62Var3 = x62VarD != null ? x62VarD.a : null;
            t42 t42Var = bu0Var.a;
            mq0 layoutDirection = ez0Var.getLayoutDirection();
            ?? r3 = t42Var.f;
            boolean z = t42Var.e;
            int i6 = t42Var.c;
            if (w62Var3 != null) {
                p11 p11Var = w62Var3.b;
                v62 v62Var = w62Var3.a;
                xb xbVar = t42Var.a;
                k72 k72Var = t42Var.b;
                List list2 = t42Var.i;
                dz0Var = null;
                yz yzVar = t42Var.g;
                aa0 aa0Var = t42Var.h;
                w62Var = w62Var3;
                if (!p11Var.a.b()) {
                    xb xbVar2 = v62Var.a;
                    long j2 = v62Var.j;
                    if (sm.d(xbVar2, xbVar) && v62Var.b.c(k72Var) && sm.d(v62Var.c, list2) && v62Var.d == i6 && v62Var.e == z && v62Var.f == r3 && sm.d(v62Var.g, yzVar)) {
                        mq0Var = layoutDirection;
                        if (v62Var.h == mq0Var && sm.d(v62Var.i, aa0Var) && du.j(j) == du.j(j2)) {
                            if ((z || r3 == 2) && !(du.h(j) == du.h(j2) && du.g(j) == du.g(j2))) {
                                j = j;
                                i = 2;
                                w62Var = w62Var;
                            } else {
                                i2 = 2;
                                w62Var = w62Var;
                                w62Var2 = new w62(new v62(v62Var.a, t42Var.b, v62Var.c, v62Var.d, v62Var.e, v62Var.f, v62Var.g, v62Var.h, v62Var.i, j), p11Var, eu.d(j, (((long) ab1.d(p11Var.e)) & 4294967295L) | (((long) ab1.d(p11Var.d)) << 32)));
                            }
                        }
                    } else {
                        j = j;
                        mq0Var = layoutDirection;
                        i = 2;
                    }
                    long j3 = w62Var2.c;
                    Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
                    Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    if (sm.d(w62Var, w62Var2)) {
                        vvVar = this;
                        i3 = 0;
                    } else {
                        if (x62VarD != null) {
                            r14 = x62VarD.c;
                        } else {
                            r14 = dz0Var;
                        }
                        bu0Var.i.setValue(new x62(w62Var2, r14));
                        i3 = 0;
                        bu0Var.p = false;
                        vvVar = this;
                        vvVar.b.k(w62Var2);
                        np0.B(bu0Var, vvVar.c, vvVar.d);
                    }
                    if (vvVar.f == 1) {
                        iD = ab1.d(w62Var2.b.b(i3));
                    } else {
                        iD = i3;
                    }
                    bu0Var.g.setValue(new h20(vvVar.e.m0(iD)));
                    ic1VarArr = new ic1[]{new ic1(t3.a, Integer.valueOf(Math.round(w62Var2.d))), new ic1(t3.b, Integer.valueOf(Math.round(w62Var2.e)))};
                    linkedHashMap = new LinkedHashMap(qy0.J(i2));
                    i5 = i2;
                    for (i4 = i3; i4 < i5; i4++) {
                        ic1 ic1Var = ic1VarArr[i4];
                        linkedHashMap.put(ic1Var.f, ic1Var.g);
                    }
                    return ez0Var.d0(iIntValue, iIntValue2, linkedHashMap, new q2((byte) 12));
                }
                mq0Var = layoutDirection;
                i = 2;
            } else {
                j = j;
                w62Var = w62Var3;
                mq0Var = layoutDirection;
                i = 2;
                dz0Var = null;
            }
            t42Var.a(mq0Var);
            int iJ = du.j(j);
            int iH = ((z || r3 == i) && du.d(j)) ? du.h(j) : Integer.MAX_VALUE;
            int i7 = (z || r3 != i) ? i6 : 1;
            if (iJ != iH) {
                mg mgVar = t42Var.j;
                if (mgVar == null) {
                    dk.t("layoutIntrinsics must be called first");
                    return dz0Var;
                }
                iH = za1.m(ab1.d(mgVar.c()), iJ, iH);
            }
            mg mgVar2 = t42Var.j;
            if (mgVar2 == null) {
                dk.t("layoutIntrinsics must be called first");
                return dz0Var;
            }
            p11 p11Var2 = new p11(mgVar2, yi.r(0, iH, 0, du.g(j)), i7, t42Var.f ? 1 : 0);
            i2 = i;
            w62Var2 = new w62(new v62(t42Var.a, t42Var.b, t42Var.i, t42Var.c, t42Var.e, t42Var.f ? 1 : 0, t42Var.g, mq0Var, t42Var.h, j), p11Var2, eu.d(j, (((long) ab1.d(p11Var2.d)) << 32) | (((long) ab1.d(p11Var2.e)) & 4294967295L)));
            long j4 = w62Var2.c;
            Integer numValueOf3 = Integer.valueOf((int) (j4 >> 32));
            Integer numValueOf4 = Integer.valueOf((int) (j4 & 4294967295L));
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            if (sm.d(w62Var, w62Var2)) {
                if (x62VarD != null) {
                    r14 = x62VarD.c;
                } else {
                    r14 = dz0Var;
                }
                bu0Var.i.setValue(new x62(w62Var2, r14));
                i3 = 0;
                bu0Var.p = false;
                vvVar = this;
                vvVar.b.k(w62Var2);
                np0.B(bu0Var, vvVar.c, vvVar.d);
            } else {
                vvVar = this;
                i3 = 0;
            }
            if (vvVar.f == 1) {
                iD = ab1.d(w62Var2.b.b(i3));
            } else {
                iD = i3;
            }
            bu0Var.g.setValue(new h20(vvVar.e.m0(iD)));
            ic1VarArr = new ic1[]{new ic1(t3.a, Integer.valueOf(Math.round(w62Var2.d))), new ic1(t3.b, Integer.valueOf(Math.round(w62Var2.e)))};
            linkedHashMap = new LinkedHashMap(qy0.J(i2));
            i5 = i2;
            while (i4 < i5) {
                ic1 ic1Var2 = ic1VarArr[i4];
                linkedHashMap.put(ic1Var2.f, ic1Var2.g);
            }
            return ez0Var.d0(iIntValue3, iIntValue4, linkedHashMap, new q2((byte) 12));
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }
}
